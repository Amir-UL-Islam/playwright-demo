package amir.demo.playwright;

import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pdf")
public class PdfController {

    private final PdfGenerationService pdfService;

    public PdfController(PdfGenerationService pdfService) {
        this.pdfService = pdfService;
    }

    @GetMapping("/prescription")
    public ResponseEntity<Resource> generatePrescriptionPdf() {
        // Mock model for demo
        Map<String, Object> model = new HashMap<>();
        model.put("language", "ENGLISH");
        model.put("enableForAmaderClinic", true);
        model.put("prescription", new MockPrescription());
        return pdfService.generatePdfToFile(model, "prescription" + System.currentTimeMillis() + ".pdf");

    }
}
