package com.expedia.bookings.shaketoreport.view;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShakeToReportViewData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 J\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 J\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R#\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 0\u001f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R#\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 0\u001f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R#\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 0\u001f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewData;", "", "<init>", "()V", "headerText", "", "getHeaderText", "()Ljava/lang/String;", "headerSubText", "getHeaderSubText", "instructionsText", "getInstructionsText", "loBTitle", "getLoBTitle", "pathTitle", "getPathTitle", "issueDescriptionLabel", "getIssueDescriptionLabel", "issueDescriptionText", "getIssueDescriptionText", "issueDescriptionTextAreaLabel", "getIssueDescriptionTextAreaLabel", "severityLabel", "getSeverityLabel", "emailLabel", "getEmailLabel", "submitButtonText", "getSubmitButtonText", "topicText", "getTopicText", "loBOptions", "", "Lkotlin/Pair;", "getLoBOptions", "()Ljava/util/List;", "pathOptions", "getPathOptions", "severityOptions", "getSeverityOptions", "defaultSeverityOption", "defaultPathOption", "defaultLoBOption", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShakeToReportViewData {
    public static final int $stable = 8;

    @NotNull
    private final String headerText = "EG DogfoodDirect";

    @NotNull
    private final String headerSubText = "beta 0.1";

    @NotNull
    private final String instructionsText = "Submit a Dogfood Jira directly from the app. Please provide all the information requested below and press submit to engage app support teams.";

    @NotNull
    private final String loBTitle = "Affected Line of Business:";

    @NotNull
    private final String pathTitle = "Affected Path";

    @NotNull
    private final String issueDescriptionLabel = "Issue Description";

    @NotNull
    private final String issueDescriptionText = "Please describe your issue in full, including an itinerary number/booking email where appropriate.";

    @NotNull
    private final String issueDescriptionTextAreaLabel = "Describe your issue.";

    @NotNull
    private final String severityLabel = "Severity";

    @NotNull
    private final String emailLabel = "Your ExpediaGroup Email";

    @NotNull
    private final String submitButtonText = "Submit Feedback";

    @NotNull
    private final String topicText = "Dogfood Topic";

    @NotNull
    private final List<Pair<String, String>> loBOptions = C41063f.m123530q(TuplesKt.m122991a("Lodging", "Lodging"), TuplesKt.m122991a("Flights", "Flights"), TuplesKt.m122991a("Cars", "Cars"), TuplesKt.m122991a("Packages and Trip Attach", "Packages and Trip Attach"), TuplesKt.m122991a("Vacation Rentals", "Vacation Rentals"), TuplesKt.m122991a("Activities", "Activities"), TuplesKt.m122991a("Ground Transportation", "Ground Transportation"), TuplesKt.m122991a("Cruise", "Cruise"), TuplesKt.m122991a("Insurance", "Insurance"), TuplesKt.m122991a("Trips", "Trips"), TuplesKt.m122991a("Packages", "Packages"), TuplesKt.m122991a("Marketing", "Marketing"), TuplesKt.m122991a("None", "None"));

    @NotNull
    private final List<Pair<String, String>> pathOptions = C41063f.m123530q(TuplesKt.m122991a("Home Page", "Home Screen"), TuplesKt.m122991a("Landing Page", "Landing Screen"), TuplesKt.m122991a("Checkout (Payment/ Confirmation)", "Checkout"), TuplesKt.m122991a("Trips (Trip list, Trip overview, Trip itinerary)", "Trips"), TuplesKt.m122991a("Search page (SRP) - Shopping Experience", "Search Experience"), TuplesKt.m122991a("Product detail page (PDP) - shopping experience", "Product Detail Screen"), TuplesKt.m122991a("Unified Details Page (UDP) - Packages", "Package Detail Screen"), TuplesKt.m122991a("Edit My Trip (Change/Cancel/ReShop)", "Edit Trip"), TuplesKt.m122991a("Communication (Trip notifications, Emails, Inbox)", "Push Notifications & Communications"), TuplesKt.m122991a("Booking Issue (Post booking)", "Booking Issue (Post Booking)"), TuplesKt.m122991a("Booking Issue (In trip)", "Booking Issue (In Trip)"), TuplesKt.m122991a("Booking Issue (Post trip)", "Booking Issue (Post Trip)"), TuplesKt.m122991a("Unknown", "🤷 I don't know."));

    @NotNull
    private final List<Pair<String, String>> severityOptions = C41063f.m123530q(TuplesKt.m122991a("Minor", "Minor"), TuplesKt.m122991a("Medium", "Medium"), TuplesKt.m122991a("Critical", "Critical"));

    @NotNull
    public final Pair<String, String> defaultLoBOption() {
        return (Pair) CollectionsKt.m123304G0(this.loBOptions);
    }

    @NotNull
    public final Pair<String, String> defaultPathOption() {
        return (Pair) CollectionsKt.m123304G0(this.pathOptions);
    }

    @NotNull
    public final Pair<String, String> defaultSeverityOption() {
        return this.severityOptions.get(1);
    }

    @NotNull
    public final String getEmailLabel() {
        return this.emailLabel;
    }

    @NotNull
    public final String getHeaderSubText() {
        return this.headerSubText;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final String getInstructionsText() {
        return this.instructionsText;
    }

    @NotNull
    public final String getIssueDescriptionLabel() {
        return this.issueDescriptionLabel;
    }

    @NotNull
    public final String getIssueDescriptionText() {
        return this.issueDescriptionText;
    }

    @NotNull
    public final String getIssueDescriptionTextAreaLabel() {
        return this.issueDescriptionTextAreaLabel;
    }

    @NotNull
    public final List<Pair<String, String>> getLoBOptions() {
        return this.loBOptions;
    }

    @NotNull
    public final String getLoBTitle() {
        return this.loBTitle;
    }

    @NotNull
    public final List<Pair<String, String>> getPathOptions() {
        return this.pathOptions;
    }

    @NotNull
    public final String getPathTitle() {
        return this.pathTitle;
    }

    @NotNull
    public final String getSeverityLabel() {
        return this.severityLabel;
    }

    @NotNull
    public final List<Pair<String, String>> getSeverityOptions() {
        return this.severityOptions;
    }

    @NotNull
    public final String getSubmitButtonText() {
        return this.submitButtonText;
    }

    @NotNull
    public final String getTopicText() {
        return this.topicText;
    }
}
