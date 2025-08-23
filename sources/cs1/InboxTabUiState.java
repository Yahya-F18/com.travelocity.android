package cs1;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: InboxTabUiState.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ<\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010%\u001a\b\u0012\u0004\u0012\u00020\r0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lcs1/v;", "", "Lcs1/u;", "type", "Las1/c;", "clickAnalytics", "impressionAnalytics", "", "shouldDisplayUnseenBadge", "<init>", "(Lcs1/u;Las1/c;Las1/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcs1/u;Las1/c;Las1/c;Z)Lcs1/v;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcs1/u;", "g", "()Lcs1/u;", "b", "Las1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las1/c;", "d", "Z", "e", "()Z", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function2;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function2;", "title", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cs1.v, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class InboxTabUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC20611u type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean shouldDisplayUnseenBadge;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, String> title;

    /* compiled from: InboxTabUiState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, String> {

        /* compiled from: InboxTabUiState.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cs1.v$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89615a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f71122a;

            static {
                int[] iArr = new int[EnumC20611u.values().length];
                try {
                    iArr[EnumC20611u.f71112d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC20611u.f71113e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f71122a = iArr;
            }
        }

        public a() {
        }

        /* renamed from: a */
        public final String m60441a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String strM223057b;
            interfaceC3048a.mo12271u(-1484857777);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1484857777, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxTabUiState.title.<anonymous> (InboxTabUiState.kt:17)");
            }
            int i15 = C89615a.f71122a[InboxTabUiState.this.getType().ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(1392598131);
                strM223057b = C71330i.m223057b(C9130R.string.tab_title_notifications, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 2) {
                    interfaceC3048a.mo12271u(1392596487);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1392600910);
                strM223057b = C71330i.m223057b(C9130R.string.tab_title_messages, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m60441a(interfaceC3048a, num.intValue());
        }
    }

    public InboxTabUiState(@NotNull EnumC20611u type, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, boolean z14) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.clickAnalytics = analyticsUiState;
        this.impressionAnalytics = analyticsUiState2;
        this.shouldDisplayUnseenBadge = z14;
        this.title = new a();
    }

    /* renamed from: b */
    public static /* synthetic */ InboxTabUiState m60434b(InboxTabUiState inboxTabUiState, EnumC20611u enumC20611u, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC20611u = inboxTabUiState.type;
        }
        if ((i14 & 2) != 0) {
            analyticsUiState = inboxTabUiState.clickAnalytics;
        }
        if ((i14 & 4) != 0) {
            analyticsUiState2 = inboxTabUiState.impressionAnalytics;
        }
        if ((i14 & 8) != 0) {
            z14 = inboxTabUiState.shouldDisplayUnseenBadge;
        }
        return inboxTabUiState.m60435a(enumC20611u, analyticsUiState, analyticsUiState2, z14);
    }

    @NotNull
    /* renamed from: a */
    public final InboxTabUiState m60435a(@NotNull EnumC20611u type, AnalyticsUiState clickAnalytics, AnalyticsUiState impressionAnalytics, boolean shouldDisplayUnseenBadge) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InboxTabUiState(type, clickAnalytics, impressionAnalytics, shouldDisplayUnseenBadge);
    }

    /* renamed from: c, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShouldDisplayUnseenBadge() {
        return this.shouldDisplayUnseenBadge;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InboxTabUiState)) {
            return false;
        }
        InboxTabUiState inboxTabUiState = (InboxTabUiState) other;
        return this.type == inboxTabUiState.type && Intrinsics.m123810e(this.clickAnalytics, inboxTabUiState.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, inboxTabUiState.impressionAnalytics) && this.shouldDisplayUnseenBadge == inboxTabUiState.shouldDisplayUnseenBadge;
    }

    @NotNull
    /* renamed from: f */
    public final Function2<InterfaceC3048a, Integer, String> m60439f() {
        return this.title;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC20611u getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        int iHashCode2 = (iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.impressionAnalytics;
        return ((iHashCode2 + (analyticsUiState2 != null ? analyticsUiState2.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldDisplayUnseenBadge);
    }

    @NotNull
    public String toString() {
        return "InboxTabUiState(type=" + this.type + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ", shouldDisplayUnseenBadge=" + this.shouldDisplayUnseenBadge + ")";
    }
}
