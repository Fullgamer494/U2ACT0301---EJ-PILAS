package model;

import java.util.Stack;

public class BrowserHistory {

    private final Stack<String> backHistory;
    private final Stack<String> forwardHistory;

    public BrowserHistory(String homepage) {
        this.backHistory = new Stack<>();
        this.forwardHistory = new Stack<>();
        if (homepage != null && !homepage.trim().isEmpty()) {
            this.backHistory.push(homepage);
        }
    }

    public void visit(String url) {
        if (url != null && !url.trim().isEmpty()) {
            this.backHistory.push(url);
            this.forwardHistory.clear();
        }
    }

    public String back() {
        if (this.backHistory.size() > 1) {
            this.forwardHistory.push(this.backHistory.pop());
        }
        return getCurrentUrl();
    }

    public String forward() {
        if (!this.forwardHistory.isEmpty()) {
            this.backHistory.push(this.forwardHistory.pop());
        }
        return getCurrentUrl();
    }

    public String getCurrentUrl() {
        return this.backHistory.isEmpty() ? "" : this.backHistory.peek();
    }

    public String getBackHistoryStatus() {
        return this.backHistory.toString();
    }

    public String getForwardHistoryStatus() {
        return this.forwardHistory.toString();
    }
}