package vf2;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.lodging.C9324R;
import ec3.InterfaceC24583d;
import hf2.AbstractC32026e;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.DateRangeInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductIdentifierInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tf2.C72516a;
import tz2.InterfaceC74590v;
import uf2.AbstractC75595a;

/* compiled from: DateSelector.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0014*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd0/jx2;", "productIdentifierInput", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Luf2/a;", "", "onAction", PhoneLaunchActivity.TAG, "(Lmd0/jx2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lhf2/e;", "propertyRateDateSelectorAction", "Lkotlin/Function0;", "onSheetDismissed", "m", "(Lhf2/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Lmd0/w23;", "propertySearchCriteriaInput", "", "l", "(Landroid/content/Context;Lmd0/w23;)Ljava/lang/String;", "Lmd0/fc0;", "n", "(Lmd0/fc0;)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vf2.f */
/* loaded from: classes19.dex */
public final class C77754f {
    /* JADX WARN: Removed duplicated region for block: B:101:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243871f(@org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r35, androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super uf2.AbstractC75595a, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vf2.C77754f.m243871f(md0.jx2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m243872g(InterfaceC74590v interfaceC74590v, Function1 function1, final InterfaceC53449i1 interfaceC53449i1, AbstractC32026e action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C68042r.m213549l(interfaceC74590v, C72516a.f291101a.m226652b());
        m243878m(action, function1, new Function0() { // from class: vf2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77754f.m243873h(interfaceC53449i1);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m243873h(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m243874i(ProductIdentifierInput productIdentifierInput, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243871f(productIdentifierInput, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m243875j(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m243876k(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        C68042r.m213549l(interfaceC74590v, C72516a.f291101a.m226651a());
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: l */
    public static final String m243877l(@NotNull Context context, PropertySearchCriteriaInput propertySearchCriteriaInput) throws Resources.NotFoundException {
        PrimaryPropertyCriteriaInput primary;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        Intrinsics.checkNotNullParameter(context, "context");
        PropertyDateRangeInput propertyDateRangeInputM146515a = (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (abstractC46506w0M153515c = primary.m153515c()) == null) ? null : abstractC46506w0M153515c.m146515a();
        if (propertyDateRangeInputM146515a == null) {
            String string = context.getResources().getString(C9324R.string.date_selector_placeholder);
            Intrinsics.m123812g(string);
            return string;
        }
        String strM243879n = m243879n(propertyDateRangeInputM146515a.getCheckInDate());
        String strM243879n2 = m243879n(propertyDateRangeInputM146515a.getCheckOutDate());
        if (strM243879n == null || strM243879n2 == null) {
            String string2 = context.getResources().getString(C9324R.string.date_selector_placeholder);
            Intrinsics.m123812g(string2);
            return string2;
        }
        String string3 = context.getResources().getString(C9324R.string.date_selector_date_range_format, strM243879n, strM243879n2);
        Intrinsics.m123812g(string3);
        return string3;
    }

    /* renamed from: m */
    public static final void m243878m(@NotNull AbstractC32026e propertyRateDateSelectorAction, @NotNull Function1<? super AbstractC75595a, Unit> onAction, @NotNull Function0<Unit> onSheetDismissed) {
        Intrinsics.checkNotNullParameter(propertyRateDateSelectorAction, "propertyRateDateSelectorAction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onSheetDismissed, "onSheetDismissed");
        if (!(propertyRateDateSelectorAction instanceof AbstractC32026e.OnDatesSubmitted)) {
            if (propertyRateDateSelectorAction instanceof AbstractC32026e.d) {
                onSheetDismissed.invoke();
                return;
            }
            return;
        }
        InterfaceC24583d selectionState = ((AbstractC32026e.OnDatesSubmitted) propertyRateDateSelectorAction).getSelectionState();
        LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(selectionState.getSelection().m72622b());
        DateInput dateInput = localDate != null ? new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear()) : null;
        LocalDate localDate2 = (LocalDate) CollectionsKt.m123306I0(selectionState.getSelection().m72622b());
        DateInput dateInput2 = localDate2 != null ? new DateInput(localDate2.getDayOfMonth(), localDate2.getMonthValue(), localDate2.getYear()) : null;
        if (dateInput == null || dateInput2 == null || Intrinsics.m123810e(dateInput, dateInput2)) {
            return;
        }
        onAction.invoke(new AbstractC75595a.DateSelected(new DateRangeInput(dateInput2, dateInput)));
    }

    /* renamed from: n */
    public static final String m243879n(DateInput dateInput) {
        LocalDate localDateOf = LocalDate.of(dateInput.getYear(), dateInput.getMonth(), dateInput.getDay());
        if (localDateOf != null) {
            return localDateOf.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMM d")));
        }
        return null;
    }
}
