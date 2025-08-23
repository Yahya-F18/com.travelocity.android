package p615t9;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import p469o9.C57172c;
import p469o9.C57178i;
import p509p9.C59711d;
import p509p9.EnumC59712e;
import p509p9.InterfaceC59719l;
import p532q9.InterfaceC62111b;

/* compiled from: Requests.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\r\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u0010\u001a\u00020\u000e*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lo9/i;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "", "resId", "default", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo9/i;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Lo9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo9/c;", "b", "()Lo9/c;", "DEFAULT_REQUEST_OPTIONS", "", "(Lo9/i;)Z", "allowInexactSize", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: t9.k */
/* loaded from: classes12.dex */
public final class C71913k {

    /* renamed from: a */
    @NotNull
    public static final C57172c f288316a = new C57172c(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 32767, null);

    /* compiled from: Requests.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t9.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f288317a;

        static {
            int[] iArr = new int[EnumC59712e.values().length];
            try {
                iArr[EnumC59712e.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC59712e.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC59712e.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f288317a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m224452a(@NotNull C57178i c57178i) {
        int i14 = a.f288317a[c57178i.getPrecision().ordinal()];
        if (i14 == 1) {
            return false;
        }
        if (i14 == 2) {
            return true;
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (c57178i.getDefined().getSizeResolver() == null && (c57178i.getSizeResolver() instanceof C59711d)) {
            return true;
        }
        return (c57178i.getTarget() instanceof InterfaceC62111b) && (c57178i.getSizeResolver() instanceof InterfaceC59719l) && (((InterfaceC62111b) c57178i.getTarget()).getView() instanceof ImageView) && ((InterfaceC62111b) c57178i.getTarget()).getView() == ((InterfaceC59719l) c57178i.getSizeResolver()).getView();
    }

    @NotNull
    /* renamed from: b */
    public static final C57172c m224453b() {
        return f288316a;
    }

    /* renamed from: c */
    public static final Drawable m224454c(@NotNull C57178i c57178i, Drawable drawable, Integer num, Drawable drawable2) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        return C71906d.m224434a(c57178i.getContext(), num.intValue());
    }
}
