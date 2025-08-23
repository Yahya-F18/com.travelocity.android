package p740xh;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.kq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSubscriptions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lxh/e;", "Lma/m0;", "", "Lxh/e$a;", "actionPayloads", "", "signalUrn", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xh.e, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CheckoutSubscriptions implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ActionPayload> actionPayloads;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String signalUrn;

    /* compiled from: CheckoutSubscriptions.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxh/e$a;", "", "Lmd0/kq4;", "name", "<init>", "(Lmd0/kq4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/kq4;", "()Lmd0/kq4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh.e$a, reason: from toString */
    public static final /* data */ class ActionPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final kq4 name;

        public ActionPayload(@NotNull kq4 name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final kq4 getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionPayload) && this.name == ((ActionPayload) other).name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionPayload(name=" + this.name + ")";
        }
    }

    public CheckoutSubscriptions(@NotNull List<ActionPayload> actionPayloads, @NotNull String signalUrn) {
        Intrinsics.checkNotNullParameter(actionPayloads, "actionPayloads");
        Intrinsics.checkNotNullParameter(signalUrn, "signalUrn");
        this.actionPayloads = actionPayloads;
        this.signalUrn = signalUrn;
    }

    @NotNull
    /* renamed from: a */
    public final List<ActionPayload> m261797a() {
        return this.actionPayloads;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSignalUrn() {
        return this.signalUrn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutSubscriptions)) {
            return false;
        }
        CheckoutSubscriptions checkoutSubscriptions = (CheckoutSubscriptions) other;
        return Intrinsics.m123810e(this.actionPayloads, checkoutSubscriptions.actionPayloads) && Intrinsics.m123810e(this.signalUrn, checkoutSubscriptions.signalUrn);
    }

    public int hashCode() {
        return (this.actionPayloads.hashCode() * 31) + this.signalUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutSubscriptions(actionPayloads=" + this.actionPayloads + ", signalUrn=" + this.signalUrn + ")";
    }
}
