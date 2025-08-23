package o33;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.InterfaceC7548m;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Signal;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideImpressionAnalytics;

/* compiled from: EGIconToggle.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJJ\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0013\u0010+\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\u001d¨\u0006,"}, m122960d2 = {"Lo33/a;", "Lc53/m;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "enabledIcon", "disabledIcon", "Lo33/b;", "status", "Lza2/c;", "impressionAnalytics", "Lc53/x;", "signal", "<init>", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lo33/b;Lza2/c;Lc53/x;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lo33/b;Lza2/c;Lc53/x;)Lo33/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getEnabledIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "e", "getDisabledIcon", PhoneLaunchActivity.TAG, "Lo33/b;", "()Lo33/b;", "g", "Lza2/c;", "()Lza2/c;", "h", "Lc53/x;", "getSignal", "()Lc53/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, IconElement.JSON_PROPERTY_ICON, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o33.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGIconToggle implements InterfaceC7548m {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DrawableResource.ResIdHolder enabledIcon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DrawableResource.ResIdHolder disabledIcon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC56955b status;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionAnalytics impressionAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Signal signal;

    /* compiled from: EGIconToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o33.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f225610a;

        static {
            int[] iArr = new int[EnumC56955b.values().length];
            try {
                iArr[EnumC56955b.f225612e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC56955b.f225613f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f225610a = iArr;
        }
    }

    public EGIconToggle(DrawableResource.ResIdHolder resIdHolder, DrawableResource.ResIdHolder resIdHolder2, @NotNull EnumC56955b status, ClientSideImpressionAnalytics clientSideImpressionAnalytics, Signal signal) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.enabledIcon = resIdHolder;
        this.disabledIcon = resIdHolder2;
        this.status = status;
        this.impressionAnalytics = clientSideImpressionAnalytics;
        this.signal = signal;
    }

    /* renamed from: b */
    public static /* synthetic */ EGIconToggle m177581b(EGIconToggle eGIconToggle, DrawableResource.ResIdHolder resIdHolder, DrawableResource.ResIdHolder resIdHolder2, EnumC56955b enumC56955b, ClientSideImpressionAnalytics clientSideImpressionAnalytics, Signal signal, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            resIdHolder = eGIconToggle.enabledIcon;
        }
        if ((i14 & 2) != 0) {
            resIdHolder2 = eGIconToggle.disabledIcon;
        }
        if ((i14 & 4) != 0) {
            enumC56955b = eGIconToggle.status;
        }
        if ((i14 & 8) != 0) {
            clientSideImpressionAnalytics = eGIconToggle.impressionAnalytics;
        }
        if ((i14 & 16) != 0) {
            signal = eGIconToggle.signal;
        }
        Signal signal2 = signal;
        EnumC56955b enumC56955b2 = enumC56955b;
        return eGIconToggle.m177582a(resIdHolder, resIdHolder2, enumC56955b2, clientSideImpressionAnalytics, signal2);
    }

    @NotNull
    /* renamed from: a */
    public final EGIconToggle m177582a(DrawableResource.ResIdHolder enabledIcon, DrawableResource.ResIdHolder disabledIcon, @NotNull EnumC56955b status, ClientSideImpressionAnalytics impressionAnalytics, Signal signal) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new EGIconToggle(enabledIcon, disabledIcon, status, impressionAnalytics, signal);
    }

    /* renamed from: c */
    public final DrawableResource.ResIdHolder m177583c() {
        int i14 = a.f225610a[this.status.ordinal()];
        if (i14 == 1) {
            return this.enabledIcon;
        }
        if (i14 == 2) {
            return this.disabledIcon;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC56955b getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGIconToggle)) {
            return false;
        }
        EGIconToggle eGIconToggle = (EGIconToggle) other;
        return Intrinsics.m123810e(this.enabledIcon, eGIconToggle.enabledIcon) && Intrinsics.m123810e(this.disabledIcon, eGIconToggle.disabledIcon) && this.status == eGIconToggle.status && Intrinsics.m123810e(this.impressionAnalytics, eGIconToggle.impressionAnalytics) && Intrinsics.m123810e(this.signal, eGIconToggle.signal);
    }

    @Override // kotlin.InterfaceC7548m
    public Signal getSignal() {
        return this.signal;
    }

    public int hashCode() {
        DrawableResource.ResIdHolder resIdHolder = this.enabledIcon;
        int iHashCode = (resIdHolder == null ? 0 : resIdHolder.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder2 = this.disabledIcon;
        int iHashCode2 = (((iHashCode + (resIdHolder2 == null ? 0 : resIdHolder2.hashCode())) * 31) + this.status.hashCode()) * 31;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideImpressionAnalytics == null ? 0 : clientSideImpressionAnalytics.hashCode())) * 31;
        Signal signal = this.signal;
        return iHashCode3 + (signal != null ? signal.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGIconToggle(enabledIcon=" + this.enabledIcon + ", disabledIcon=" + this.disabledIcon + ", status=" + this.status + ", impressionAnalytics=" + this.impressionAnalytics + ", signal=" + this.signal + ")";
    }
}
