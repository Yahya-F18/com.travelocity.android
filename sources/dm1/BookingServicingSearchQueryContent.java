package dm1;

import androidx.compose.runtime.InterfaceC3048a;
import cm1.EnumC8388a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingSearchQuery.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u001e\b\u0002\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R-\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldm1/d;", "", "Lkotlin/Function2;", "Lcm1/a;", "Ldm1/c;", "", "listingsSection", "<init>", "(Lkotlin/jvm/functions/Function4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dm1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingSearchQueryContent {

    /* renamed from: b */
    public static final int f77505b = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function4<EnumC8388a, BookingServicingFsrViewAdtData, InterfaceC3048a, Integer, Unit> listingsSection;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingSearchQueryContent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final Function4<EnumC8388a, BookingServicingFsrViewAdtData, InterfaceC3048a, Integer, Unit> m65577a() {
        return this.listingsSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BookingServicingSearchQueryContent) && Intrinsics.m123810e(this.listingsSection, ((BookingServicingSearchQueryContent) other).listingsSection);
    }

    public int hashCode() {
        Function4<EnumC8388a, BookingServicingFsrViewAdtData, InterfaceC3048a, Integer, Unit> function4 = this.listingsSection;
        if (function4 == null) {
            return 0;
        }
        return function4.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingSearchQueryContent(listingsSection=" + this.listingsSection + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingSearchQueryContent(Function4<? super EnumC8388a, ? super BookingServicingFsrViewAdtData, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
        this.listingsSection = function4;
    }

    public /* synthetic */ BookingServicingSearchQueryContent(Function4 function4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function4);
    }
}
