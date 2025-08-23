package com.expedia.bookings.engagement.google.telemetry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GoogleEngageComponent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageComponent;", "", "<init>", "(Ljava/lang/String;I)V", "GoogleEngageFeaturedWorker", "GoogleEngageFeaturedPeriodicWorker", "GoogleEngageSignInWorker", "GoogleEngageRecommendationWorker", "ImageInformationRetriever", "GoogleEngageRepository", "DeepLinkHandler", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageComponent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GoogleEngageComponent[] $VALUES;
    public static final GoogleEngageComponent GoogleEngageFeaturedWorker = new GoogleEngageComponent("GoogleEngageFeaturedWorker", 0);
    public static final GoogleEngageComponent GoogleEngageFeaturedPeriodicWorker = new GoogleEngageComponent("GoogleEngageFeaturedPeriodicWorker", 1);
    public static final GoogleEngageComponent GoogleEngageSignInWorker = new GoogleEngageComponent("GoogleEngageSignInWorker", 2);
    public static final GoogleEngageComponent GoogleEngageRecommendationWorker = new GoogleEngageComponent("GoogleEngageRecommendationWorker", 3);
    public static final GoogleEngageComponent ImageInformationRetriever = new GoogleEngageComponent("ImageInformationRetriever", 4);
    public static final GoogleEngageComponent GoogleEngageRepository = new GoogleEngageComponent("GoogleEngageRepository", 5);
    public static final GoogleEngageComponent DeepLinkHandler = new GoogleEngageComponent("DeepLinkHandler", 6);

    private static final /* synthetic */ GoogleEngageComponent[] $values() {
        return new GoogleEngageComponent[]{GoogleEngageFeaturedWorker, GoogleEngageFeaturedPeriodicWorker, GoogleEngageSignInWorker, GoogleEngageRecommendationWorker, ImageInformationRetriever, GoogleEngageRepository, DeepLinkHandler};
    }

    static {
        GoogleEngageComponent[] googleEngageComponentArr$values = $values();
        $VALUES = googleEngageComponentArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(googleEngageComponentArr$values);
    }

    private GoogleEngageComponent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<GoogleEngageComponent> getEntries() {
        return $ENTRIES;
    }

    public static GoogleEngageComponent valueOf(String str) {
        return (GoogleEngageComponent) Enum.valueOf(GoogleEngageComponent.class, str);
    }

    public static GoogleEngageComponent[] values() {
        return (GoogleEngageComponent[]) $VALUES.clone();
    }
}
