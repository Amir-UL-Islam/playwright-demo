package amir.demo.playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.Margin;
import com.microsoft.playwright.options.WaitUntilState;
import org.apache.commons.io.FilenameUtils;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Date;
import java.util.Arrays;
import java.util.Map;

@Service
public class PdfGenerationService {
    private final TemplateEngine templateEngine;

    public PdfGenerationService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generatePdf(Map<String, Object> model) {
        // Render Thymeleaf templates into strings
        String headerHtml = templateEngine.process("header", new Context(null, model));
        String bodyHtml = templateEngine.process("body", new Context(null, model));
        String footerHtml = templateEngine.process("footer", new Context(null, model));

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();

            // Load body HTML
            page.setContent(bodyHtml, new Page.SetContentOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));

            // PDF options
            Page.PdfOptions options = new Page.PdfOptions()
                    .setDisplayHeaderFooter(true)
                    .setHeaderTemplate(headerHtml)
                    .setFooterTemplate(footerHtml)
                    .setPrintBackground(true)
                    .setFormat("A4")
                    .setMargin(new Margin().setTop("1cm").setBottom("1cm").setLeft("1cm").setRight("1cm"));

            byte[] pdfBytes = page.pdf(options);
            browser.close();
            return pdfBytes;
        }
    }

    public ResponseEntity<Resource> generatePdfToFile(Map<String, Object> model, String outputFilePath) {
        byte[] pdfData = generatePdf(model);
        try {
            Path path = Files.write(Path.of(outputFilePath), pdfData);
            return buildDownloadResponse(path.toFile(), new Date(System.currentTimeMillis()).toString());
        } catch (Exception e) {
            throw new RuntimeException("Failed to save PDF", e);
        }
    }

    public static ResponseEntity<Resource> buildDownloadResponse(File file, String fileName) throws FileNotFoundException {
        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName + "." + FilenameUtils.getExtension(file.getName()));
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.parseMediaType("application/octet-stream"))
                .body(resource);
    }

    public Resource generatePdfResource(Map<String, Object> model) {

        String headerHtml = templateEngine.process("header", new Context(null, model));
        String bodyHtml = templateEngine.process("body", new Context(null, model));
        String footerHtml = templateEngine.process("footer", new Context(null, model));

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(true)
                            .setArgs(Arrays.asList(new String[]{"--no-sandbox", "--disable-dev-shm-usage"}))
            );

            Page page = browser.newPage();

            // ✅ Load full content safely
            page.setContent(bodyHtml, new Page.SetContentOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));
            page.waitForLoadState(LoadState.NETWORKIDLE);

            // ✅ Print background and set safe margins
            Page.PdfOptions pdfOptions = new Page.PdfOptions()
                    .setFormat("A4")
                    .setPrintBackground(true)
                    .setDisplayHeaderFooter(true)
                    .setHeaderTemplate("<div style='font-size:10px;text-align:center;'>" + headerHtml + "</div>")
                    .setFooterTemplate("<div style='font-size:10px;text-align:center;'>" + footerHtml + "</div>");

            // ✅ Wait before printing (ensure full render)
            page.waitForTimeout(500);

            byte[] pdfBytes = page.pdf(pdfOptions);
            browser.close();

            return new ByteArrayResource(pdfBytes);

        } catch (PlaywrightException e) {
            e.printStackTrace();
            throw new RuntimeException("Playwright failed to generate PDF: " + e.getMessage(), e);
        }
    }
}
