package js2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iz2.InterfaceC35840b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vr2.SponsoredContentAdData;

/* compiled from: SponsoredContentInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Ljs2/g;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Ljs2/g$a;", "Ljs2/g$b;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: js2.g */
/* loaded from: classes2.dex */
public abstract class AbstractC37959g {

    /* renamed from: a */
    public static final int f146015a = 0;

    /* compiled from: SponsoredContentInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljs2/g$a;", "Ljs2/g;", "Liz2/b;", "action", "<init>", "(Liz2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Liz2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/b;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js2.g$a, reason: from toString */
    public static final /* data */ class LinkActionInteraction extends AbstractC37959g {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC35840b action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkActionInteraction(@NotNull InterfaceC35840b action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC35840b getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LinkActionInteraction) && Intrinsics.m123810e(this.action, ((LinkActionInteraction) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkActionInteraction(action=" + this.action + ")";
        }
    }

    /* compiled from: SponsoredContentInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljs2/g$b;", "Ljs2/g;", "Lvr2/a;", "adData", "<init>", "(Lvr2/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lvr2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvr2/a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js2.g$b, reason: from toString */
    public static final /* data */ class OnClick extends AbstractC37959g {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SponsoredContentAdData adData;

        /* JADX WARN: Multi-variable type inference failed */
        public OnClick() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final SponsoredContentAdData getAdData() {
            return this.adData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnClick) && Intrinsics.m123810e(this.adData, ((OnClick) other).adData);
        }

        public int hashCode() {
            SponsoredContentAdData sponsoredContentAdData = this.adData;
            if (sponsoredContentAdData == null) {
                return 0;
            }
            return sponsoredContentAdData.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnClick(adData=" + this.adData + ")";
        }

        public OnClick(SponsoredContentAdData sponsoredContentAdData) {
            super(null);
            this.adData = sponsoredContentAdData;
        }

        public /* synthetic */ OnClick(SponsoredContentAdData sponsoredContentAdData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : sponsoredContentAdData);
        }
    }

    public /* synthetic */ AbstractC37959g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC37959g() {
    }
}
