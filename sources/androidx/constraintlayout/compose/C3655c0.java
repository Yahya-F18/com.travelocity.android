package androidx.constraintlayout.compose;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintSetParser.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011¨\u0006\u001f"}, m122960d2 = {"Landroidx/constraintlayout/compose/c0;", "Landroidx/constraintlayout/compose/d0;", "", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "step", "", "prefix", "postfix", "<init>", "(FFFLjava/lang/String;Ljava/lang/String;)V", "value", "()F", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/ArrayList;", "F", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "current", "", "e", "Z", "stop", PhoneLaunchActivity.TAG, "initial", "g", "max", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.c0 */
/* loaded from: classes.dex */
public final class C3655c0 implements InterfaceC3657d0 {

    /* renamed from: a, reason: from kotlin metadata */
    public float step;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String prefix;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String postfix;

    /* renamed from: d, reason: from kotlin metadata */
    public float current;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean stop;

    /* renamed from: f, reason: from kotlin metadata */
    public float initial;

    /* renamed from: g, reason: from kotlin metadata */
    public float max;

    public C3655c0(float f14, float f15, float f16, @NotNull String prefix, @NotNull String postfix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        this.step = f16;
        this.prefix = prefix;
        this.postfix = postfix;
        this.current = f14;
        this.initial = f14;
        this.max = f15;
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<String> m15626a() {
        ArrayList<String> arrayList = new ArrayList<>();
        float f14 = this.initial;
        int i14 = (int) f14;
        int i15 = (int) f14;
        int i16 = (int) this.max;
        if (i15 <= i16) {
            while (true) {
                int i17 = i15 + 1;
                arrayList.add(this.prefix + i14 + this.postfix);
                i14 += (int) this.step;
                if (i15 == i16) {
                    break;
                }
                i15 = i17;
            }
        }
        return arrayList;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3657d0
    /* renamed from: value */
    public float getValue() {
        float f14 = this.current;
        if (f14 >= this.max) {
            this.stop = true;
        }
        if (!this.stop) {
            this.current = f14 + this.step;
        }
        return this.current;
    }
}
