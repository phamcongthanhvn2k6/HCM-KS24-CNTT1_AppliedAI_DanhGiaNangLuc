package vn.rikkei.helpdesk.ai;

import java.util.List;

public record TriageResponse(
        String category,
        String priority,
        List<SuggestedArticle> articles,
        String replyDraft,
        boolean needsReview,
        String model) {

    public record SuggestedArticle(Long id, String title) {
    }
}
