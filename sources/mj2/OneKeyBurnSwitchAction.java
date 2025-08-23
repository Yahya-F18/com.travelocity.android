package mj2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B,\u0012#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R2\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmj2/c;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isChecked", "", "onToggle", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function1;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OneKeyBurnSwitchAction {

    /* renamed from: b */
    public static final int f209540b = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Boolean, Unit> onToggle;

    /* JADX WARN: Multi-variable type inference failed */
    public OneKeyBurnSwitchAction() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static final Unit m164571b(boolean z14) {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public final Function1<Boolean, Unit> m164572c() {
        return this.onToggle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OneKeyBurnSwitchAction) && Intrinsics.m123810e(this.onToggle, ((OneKeyBurnSwitchAction) other).onToggle);
    }

    public int hashCode() {
        return this.onToggle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OneKeyBurnSwitchAction(onToggle=" + this.onToggle + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OneKeyBurnSwitchAction(@NotNull Function1<? super Boolean, Unit> onToggle) {
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        this.onToggle = onToggle;
    }

    public /* synthetic */ OneKeyBurnSwitchAction(Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function1() { // from class: mj2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OneKeyBurnSwitchAction.m164571b(((Boolean) obj).booleanValue());
            }
        } : function1);
    }
}
