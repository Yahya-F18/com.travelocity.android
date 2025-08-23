package h52;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e52.C24064h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailsAndFaresSection.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BL\u0012%\u0010\b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R6\u0010\b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lh52/c;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "link", "", "cardOnClick", "Le52/h;", "actionHandler", "Lkotlin/Function0;", "cardContent", "<init>", "(Lkotlin/jvm/functions/Function1;Le52/h;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function1;", "b", "Le52/h;", "()Le52/h;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DnfFlightsMessagingCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function1<String, Unit> cardOnClick;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C24064h actionHandler;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Function2<InterfaceC3048a, Integer, Unit> cardContent;

    /* JADX WARN: Multi-variable type inference failed */
    public DnfFlightsMessagingCardData(Function1<? super String, Unit> function1, C24064h c24064h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this.cardOnClick = function1;
        this.actionHandler = c24064h;
        this.cardContent = function2;
    }

    /* renamed from: a, reason: from getter */
    public final C24064h getActionHandler() {
        return this.actionHandler;
    }

    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m93466b() {
        return this.cardContent;
    }

    /* renamed from: c */
    public final Function1<String, Unit> m93467c() {
        return this.cardOnClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnfFlightsMessagingCardData)) {
            return false;
        }
        DnfFlightsMessagingCardData dnfFlightsMessagingCardData = (DnfFlightsMessagingCardData) other;
        return Intrinsics.m123810e(this.cardOnClick, dnfFlightsMessagingCardData.cardOnClick) && Intrinsics.m123810e(this.actionHandler, dnfFlightsMessagingCardData.actionHandler) && Intrinsics.m123810e(this.cardContent, dnfFlightsMessagingCardData.cardContent);
    }

    public int hashCode() {
        Function1<String, Unit> function1 = this.cardOnClick;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        C24064h c24064h = this.actionHandler;
        int iHashCode2 = (iHashCode + (c24064h == null ? 0 : c24064h.hashCode())) * 31;
        Function2<InterfaceC3048a, Integer, Unit> function2 = this.cardContent;
        return iHashCode2 + (function2 != null ? function2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DnfFlightsMessagingCardData(cardOnClick=" + this.cardOnClick + ", actionHandler=" + this.actionHandler + ", cardContent=" + this.cardContent + ")";
    }

    public /* synthetic */ DnfFlightsMessagingCardData(Function1 function1, C24064h c24064h, Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i14 & 2) != 0 ? null : c24064h, (i14 & 4) != 0 ? null : function2);
    }
}
