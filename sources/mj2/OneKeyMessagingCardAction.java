package mj2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012%\b\u0002\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R4\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R2\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lmj2/q;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "resource", "", "onButtonClick", "onLinkClick", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "b", PhoneLaunchActivity.TAG, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj2.q, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OneKeyMessagingCardAction {

    /* renamed from: c */
    public static final int f209596c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> onButtonClick;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> onLinkClick;

    /* JADX WARN: Multi-variable type inference failed */
    public OneKeyMessagingCardAction() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static final Unit m164603c(String str) {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m164604d(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e */
    public final Function1<String, Unit> m164605e() {
        return this.onButtonClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyMessagingCardAction)) {
            return false;
        }
        OneKeyMessagingCardAction oneKeyMessagingCardAction = (OneKeyMessagingCardAction) other;
        return Intrinsics.m123810e(this.onButtonClick, oneKeyMessagingCardAction.onButtonClick) && Intrinsics.m123810e(this.onLinkClick, oneKeyMessagingCardAction.onLinkClick);
    }

    @NotNull
    /* renamed from: f */
    public final Function1<String, Unit> m164606f() {
        return this.onLinkClick;
    }

    public int hashCode() {
        return (this.onButtonClick.hashCode() * 31) + this.onLinkClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "OneKeyMessagingCardAction(onButtonClick=" + this.onButtonClick + ", onLinkClick=" + this.onLinkClick + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OneKeyMessagingCardAction(@NotNull Function1<? super String, Unit> onButtonClick, @NotNull Function1<? super String, Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        this.onButtonClick = onButtonClick;
        this.onLinkClick = onLinkClick;
    }

    public /* synthetic */ OneKeyMessagingCardAction(Function1 function1, Function1 function12, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function1() { // from class: mj2.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OneKeyMessagingCardAction.m164603c((String) obj);
            }
        } : function1, (i14 & 2) != 0 ? new Function1() { // from class: mj2.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OneKeyMessagingCardAction.m164604d((String) obj);
            }
        } : function12);
    }
}
