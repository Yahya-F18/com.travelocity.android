package kb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pw3;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import s30.TripsValidatedInput;
import za2.AbstractC86999s;
import za2.C87000t;

/* compiled from: TripsValidatedInputVM.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/pw3;", "Lkb2/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/pw3;)Lkb2/f1;", "Ls30/cp;", "Lkb2/i2;", "b", "(Ls30/cp;)Lkb2/i2;", "Lkb2/e2;", "d", "(Lkb2/i2;)Lkb2/e2;", "Lkb2/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkb2/i2;)Lkb2/j1;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.j2 */
/* loaded from: classes19.dex */
public final class C39081j2 {

    /* compiled from: TripsValidatedInputVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.j2$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f151540a;

        static {
            int[] iArr = new int[pw3.values().length];
            try {
                iArr[pw3.f197996h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pw3.f197995g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pw3.f197997i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f151540a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC39064f1 m116716a(pw3 pw3Var) {
        int i14 = pw3Var == null ? -1 : a.f151540a[pw3Var.ordinal()];
        if (i14 == -1) {
            return EnumC39064f1.f151471f;
        }
        if (i14 == 1) {
            return EnumC39064f1.f151470e;
        }
        if (i14 == 2) {
            return EnumC39064f1.f151469d;
        }
        if (i14 == 3) {
            return EnumC39064f1.f151471f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: b */
    public static final TripsValidatedInputVM m116717b(@NotNull TripsValidatedInput tripsValidatedInput) {
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(tripsValidatedInput, "<this>");
        String egdsElementId = tripsValidatedInput.getEgdsElementId();
        String instructions = tripsValidatedInput.getInstructions();
        String label = tripsValidatedInput.getLabel();
        TripsValidatedInput.LeftIcon leftIcon = tripsValidatedInput.getLeftIcon();
        ArrayList arrayList = null;
        C62959d c62959dM195969j = (leftIcon == null || (icon2 = leftIcon.getIcon()) == null) ? null : C62963h.m195969j(icon2, null, null, 3, null);
        String placeholder = tripsValidatedInput.getPlaceholder();
        Boolean required = tripsValidatedInput.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        TripsValidatedInput.RightIcon rightIcon = tripsValidatedInput.getRightIcon();
        C62959d c62959dM195969j2 = (rightIcon == null || (icon = rightIcon.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
        EnumC39064f1 enumC39064f1M116716a = m116716a(tripsValidatedInput.getInputType());
        List<TripsValidatedInput.Validation> listM210812j = tripsValidatedInput.m210812j();
        if (listM210812j != null) {
            arrayList = new ArrayList();
            Iterator<T> it = listM210812j.iterator();
            while (it.hasNext()) {
                AbstractC86999s abstractC86999sM273014a = C87000t.m273014a(((TripsValidatedInput.Validation) it.next()).getEgdsInputValidation());
                if (abstractC86999sM273014a != null) {
                    arrayList.add(abstractC86999sM273014a);
                }
            }
        }
        return new TripsValidatedInputVM(egdsElementId, instructions, label, c62959dM195969j, placeholder, zBooleanValue, c62959dM195969j2, enumC39064f1M116716a, arrayList, tripsValidatedInput.getValue());
    }

    @NotNull
    /* renamed from: c */
    public static final TripsMultiLineInputVM m116718c(@NotNull TripsValidatedInputVM tripsValidatedInputVM) {
        Intrinsics.checkNotNullParameter(tripsValidatedInputVM, "<this>");
        return new TripsMultiLineInputVM(tripsValidatedInputVM.getEgdsElementId(), tripsValidatedInputVM.getLabel(), tripsValidatedInputVM.getPlaceholder(), tripsValidatedInputVM.getRequired(), tripsValidatedInputVM.m116702i(), tripsValidatedInputVM.getValue());
    }

    @NotNull
    /* renamed from: d */
    public static final TripsTextInputVM m116719d(@NotNull TripsValidatedInputVM tripsValidatedInputVM) {
        Intrinsics.checkNotNullParameter(tripsValidatedInputVM, "<this>");
        return new TripsTextInputVM(tripsValidatedInputVM.getEgdsElementId(), tripsValidatedInputVM.getInstructions(), tripsValidatedInputVM.getLabel(), tripsValidatedInputVM.getLeftIcon(), tripsValidatedInputVM.getPlaceholder(), tripsValidatedInputVM.getRequired(), tripsValidatedInputVM.getRightIcon(), tripsValidatedInputVM.m116702i(), tripsValidatedInputVM.getValue());
    }
}
