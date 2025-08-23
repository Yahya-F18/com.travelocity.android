package a23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import x03.EnumC81339p;

/* compiled from: EGDSCheckBoxStateMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lx03/p;", "Lw1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx03/p;)Lw1/a;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: a23.a */
/* loaded from: classes3.dex */
public final class C0147a {

    /* compiled from: EGDSCheckBoxStateMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: a23.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f671a;

        static {
            int[] iArr = new int[EnumC81339p.values().length];
            try {
                iArr[EnumC81339p.f335981g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81339p.f335983i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f671a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC78664a m378a(EnumC81339p enumC81339p) {
        int i14 = enumC81339p == null ? -1 : a.f671a[enumC81339p.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC78664a.Indeterminate : EnumC78664a.Off : EnumC78664a.On;
    }
}
