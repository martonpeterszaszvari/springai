package com.springai;

import java.util.List;

public record SpringAnswer(
        String answer,
        String codeExample,
        List<String> documentationLinks
) {}
