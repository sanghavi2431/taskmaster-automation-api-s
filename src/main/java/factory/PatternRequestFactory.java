package factory;

import requestModel.PatternRequest;

public final class PatternRequestFactory {

    private PatternRequestFactory() {}

    public static PatternRequest create(String pattern) {

        PatternRequest request = new PatternRequest();
        request.setPattern(pattern);

        return request;
    }
}