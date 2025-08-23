package com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages;

import as1.AnalyticsUiState;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.InterfaceC9132a;
import java.util.List;
import jg1.CommunicationCenterConversationsListQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.Banner;
import lg1.EmptyState;
import md0.ss0;
import org.jetbrains.annotations.NotNull;
import tr1.C74045c;
import vr1.C78266c;
import vr1.C78270g;

/* compiled from: MessagesUiState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$a;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$b;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$c;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$d;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.c */
/* loaded from: classes18.dex */
public interface InterfaceC9134c {

    /* compiled from: MessagesUiState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$a;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "Llg1/h;", "banner", "<init>", "(Llg1/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llg1/h;", "()Llg1/h;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.c$a */
    public static final class a implements InterfaceC9134c {

        /* renamed from: a, reason: from kotlin metadata */
        public final Banner banner;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final Banner getBanner() {
            return this.banner;
        }

        public a(Banner banner) {
            this.banner = banner;
        }

        public /* synthetic */ a(Banner banner, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : banner);
        }
    }

    /* compiled from: MessagesUiState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$b;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.c$b */
    public static final /* data */ class b implements InterfaceC9134c {

        /* renamed from: a */
        @NotNull
        public static final b f44975a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 299369321;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    /* compiled from: MessagesUiState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$d;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "items", "Las1/c;", "impressionAnalytics", "", "itemIdClicked", "", "counter", "", "firstMessageDisplayed", "<init>", "(Ljava/util/List;Las1/c;Ljava/lang/String;IZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "Las1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las1/c;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "I", "()I", "Z", "()Z", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.c$d */
    public static final class d implements InterfaceC9134c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<MessageUiState> items;

        /* renamed from: b, reason: from kotlin metadata */
        public final AnalyticsUiState impressionAnalytics;

        /* renamed from: c, reason: from kotlin metadata */
        public final String itemIdClicked;

        /* renamed from: d, reason: from kotlin metadata */
        public final int counter;

        /* renamed from: e, reason: from kotlin metadata */
        public final boolean firstMessageDisplayed;

        public d(@NotNull List<MessageUiState> items, AnalyticsUiState analyticsUiState, String str, int i14, boolean z14) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.impressionAnalytics = analyticsUiState;
            this.itemIdClicked = str;
            this.counter = i14;
            this.firstMessageDisplayed = z14;
        }

        /* renamed from: a, reason: from getter */
        public final int getCounter() {
            return this.counter;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getFirstMessageDisplayed() {
            return this.firstMessageDisplayed;
        }

        /* renamed from: c, reason: from getter */
        public final AnalyticsUiState getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final String getItemIdClicked() {
            return this.itemIdClicked;
        }

        @NotNull
        /* renamed from: e */
        public final List<MessageUiState> m36018e() {
            return this.items;
        }

        public /* synthetic */ d(List list, AnalyticsUiState analyticsUiState, String str, int i14, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, analyticsUiState, (i15 & 4) != 0 ? null : str, (i15 & 8) != 0 ? 0 : i14, (i15 & 16) != 0 ? false : z14);
        }
    }

    /* compiled from: MessagesUiState.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0010B\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0011\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u0018\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c$c;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "", "imageUrl", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Las1/c;", "buttonClickAnalytics", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/a;", "type", "impressionAnalytics", "", "counter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Las1/c;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/a;Las1/c;I)V", "Llg1/s3;", "data", "(Llg1/s3;I)V", "Ljg1/b$a;", "(Ljg1/b$a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las1/c;", "()Las1/c;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/a;", PhoneLaunchActivity.TAG, "()Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/a;", "e", "I", "()I", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.c$c */
    public static final class c implements InterfaceC9134c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String imageUrl;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String buttonText;

        /* renamed from: c, reason: from kotlin metadata */
        public final AnalyticsUiState buttonClickAnalytics;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC9132a type;

        /* renamed from: e, reason: from kotlin metadata */
        public final AnalyticsUiState impressionAnalytics;

        /* renamed from: f, reason: from kotlin metadata */
        public final int counter;

        /* compiled from: MessagesUiState.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.c$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f44982a;

            static {
                int[] iArr = new int[ss0.values().length];
                try {
                    iArr[ss0.f201016i.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ss0.f201014g.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ss0.f201015h.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f44982a = iArr;
            }
        }

        public c(@NotNull String imageUrl, @NotNull String buttonText, AnalyticsUiState analyticsUiState, @NotNull InterfaceC9132a type, AnalyticsUiState analyticsUiState2, int i14) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(type, "type");
            this.imageUrl = imageUrl;
            this.buttonText = buttonText;
            this.buttonClickAnalytics = analyticsUiState;
            this.type = type;
            this.impressionAnalytics = analyticsUiState2;
            this.counter = i14;
        }

        /* renamed from: a, reason: from getter */
        public final AnalyticsUiState getButtonClickAnalytics() {
            return this.buttonClickAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

        /* renamed from: c, reason: from getter */
        public final int getCounter() {
            return this.counter;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* renamed from: e, reason: from getter */
        public final AnalyticsUiState getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final InterfaceC9132a getType() {
            return this.type;
        }

        public c(@NotNull EmptyState data, int i14) {
            InterfaceC9132a bVar;
            Intrinsics.checkNotNullParameter(data, "data");
            String strM245842g = C78266c.m245842g(data);
            if (strM245842g != null) {
                String strM245838c = C78266c.m245838c(data);
                ss0 emptyStateType = data.getEmptyStateType();
                int i15 = emptyStateType == null ? -1 : a.f44982a[emptyStateType.ordinal()];
                if (i15 == 1) {
                    bVar = new InterfaceC9132a.b(C78266c.m245852q(data), C78266c.m245837b(data));
                } else if (i15 == 2) {
                    String strM245852q = C78266c.m245852q(data);
                    String strM245837b = C78266c.m245837b(data);
                    if (strM245837b.length() != 0) {
                        bVar = new InterfaceC9132a.a.C89376a(strM245852q, strM245837b);
                    } else {
                        throw new IllegalArgumentException("Body is empty and should not be for Enable Push in Messages");
                    }
                } else if (i15 == 3) {
                    String strM245852q2 = C78266c.m245852q(data);
                    String strM245837b2 = C78266c.m245837b(data);
                    if (strM245837b2.length() != 0) {
                        bVar = new InterfaceC9132a.a(strM245852q2, strM245837b2);
                    } else {
                        throw new IllegalArgumentException("Body is empty and should not be for Explore Trips");
                    }
                } else {
                    throw new IllegalArgumentException();
                }
                ClientSideAnalytics clientSideAnalyticsM233501a = C74045c.m233501a(data);
                AnalyticsUiState analyticsUiState = clientSideAnalyticsM233501a != null ? new AnalyticsUiState(clientSideAnalyticsM233501a, false, 2, (DefaultConstructorMarker) null) : null;
                ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233504d = C74045c.m233504d(data);
                this(strM245842g, strM245838c, analyticsUiState, bVar, clientSideImpressionEventAnalyticsM233504d != null ? new AnalyticsUiState(clientSideImpressionEventAnalyticsM233504d, false, 2, (DefaultConstructorMarker) null) : null, i14);
                return;
            }
            throw new IllegalArgumentException();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull CommunicationCenterConversationsListQuery.CommunicationCenter data, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            EmptyState emptyStateM245903p = C78270g.m245903p(data.getCommunicationCenterConversations());
            Intrinsics.m123812g(emptyStateM245903p);
            this(emptyStateM245903p, i14);
        }
    }
}
