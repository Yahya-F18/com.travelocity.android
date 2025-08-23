package sw1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsButton;
import ke.UiBanner;
import kotlin.C53512x1;
import kotlin.C88682o;
import kotlin.C88693r1;
import kotlin.C88697t;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sw1.AbstractC70070z;
import tm.UniversalProfileDeletePhoneNumberButton;
import tz2.InterfaceC74575g;
import xb3.EnumC82438h;
import za3.C87004d;

/* compiled from: DeleteMobileNumberBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001ac\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aq\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010 \u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0003¢\u0006\u0004\b \u0010!\u001a\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010'\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b'\u0010&\u001a;\u0010+\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lsw1/z$a;", "state", "Lsw1/a;", "handler", "Landroidx/compose/material/f2;", "modalBottomSheetState", "", "s", "(Lsw1/z$a;Lsw1/a;Landroidx/compose/material/f2;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Ltm/h6$a;", "onDeleteClicked", "onCancelClicked", "Lkotlin/Function0;", "onRetryClicked", "onCloseClicked", "r", "(Lsw1/z$a;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "title", "description", "Lke/h3;", "uiBanner", "Ltm/h6;", "deleteButton", "cancelButton", "", "isInteractionBlocked", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "z", "(Ljava/lang/String;Ljava/lang/String;Lke/h3;Ltm/h6;Ltm/h6;ZLandroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "C", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "G", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "E", "profileButton", "isEnabled", "onClick", "o", "(Ltm/h6;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw1.p */
/* loaded from: classes18.dex */
public final class C70060p {

    /* compiled from: DeleteMobileNumberBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC70070z.DeleteMobileNumberBottomSheetState f280492d;

        /* renamed from: e */
        public final /* synthetic */ String f280493e;

        /* renamed from: f */
        public final /* synthetic */ String f280494f;

        /* renamed from: g */
        public final /* synthetic */ UiBanner f280495g;

        /* renamed from: h */
        public final /* synthetic */ UniversalProfileDeletePhoneNumberButton f280496h;

        /* renamed from: i */
        public final /* synthetic */ UniversalProfileDeletePhoneNumberButton f280497i;

        /* renamed from: j */
        public final /* synthetic */ boolean f280498j;

        /* renamed from: k */
        public final /* synthetic */ Function1<UniversalProfileDeletePhoneNumberButton.Action, Unit> f280499k;

        /* renamed from: l */
        public final /* synthetic */ Function1<UniversalProfileDeletePhoneNumberButton.Action, Unit> f280500l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f280501m;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC70070z.DeleteMobileNumberBottomSheetState deleteMobileNumberBottomSheetState, String str, String str2, UiBanner uiBanner, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton2, boolean z14, Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function1, Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function12, Function0<Unit> function0) {
            this.f280492d = deleteMobileNumberBottomSheetState;
            this.f280493e = str;
            this.f280494f = str2;
            this.f280495g = uiBanner;
            this.f280496h = universalProfileDeletePhoneNumberButton;
            this.f280497i = universalProfileDeletePhoneNumberButton2;
            this.f280498j = z14;
            this.f280499k = function1;
            this.f280500l = function12;
            this.f280501m = function0;
        }

        /* renamed from: a */
        public final void m218608a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1059760635, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheet.<anonymous> (DeleteMobileNumberBottomSheet.kt:91)");
            }
            if (this.f280492d.getShouldShowErrorContent()) {
                interfaceC3048a.mo12271u(573092039);
                C70060p.m218570C(this.f280501m, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(572253706);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C70060p.m218607z(this.f280493e, this.f280494f, this.f280495g, this.f280496h, this.f280497i, this.f280498j, C1998d1.m7341d(c18518c.m48340d4(interfaceC3048a, i15), c18518c.m48461s5(interfaceC3048a, i15), c18518c.m48356f4(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15)), this.f280499k, this.f280500l, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218608a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DeleteMobileNumberBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.p$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UiBanner f280502d;

        public b(UiBanner uiBanner) {
            this.f280502d = uiBanner;
        }

        /* renamed from: a */
        public final void m218609a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-74102531, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (DeleteMobileNumberBottomSheet.kt:139)");
            }
            C88682o.m278623b(this.f280502d, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 7, null), "DELETE_PHONE_NUMBER_SHEET_ERROR_BANNER"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m218609a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DeleteMobileNumberBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.p$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f280503d;

        public c(String str) {
            this.f280503d = str;
        }

        /* renamed from: a */
        public final void m218610a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1466716770, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (DeleteMobileNumberBottomSheet.kt:148)");
            }
            C70060p.m218574G(this.f280503d, C3519q2.m15206a(Modifier.INSTANCE, "DELETE_PHONE_NUMBER_SHEET_TITLE"), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m218610a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DeleteMobileNumberBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.p$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f280504d;

        public d(String str) {
            this.f280504d = str;
        }

        /* renamed from: a */
        public final void m218611a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(867387353, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (DeleteMobileNumberBottomSheet.kt:154)");
            }
            C70060p.m218572E(this.f280504d, C3519q2.m15206a(Modifier.INSTANCE, "DELETE_PHONE_NUMBER_SHEET_DESCRIPTION"), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m218611a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DeleteMobileNumberBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.p$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f280505d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileDeletePhoneNumberButton f280506e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UniversalProfileDeletePhoneNumberButton.Action, Unit> f280507f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function1) {
            this.f280505d = z14;
            this.f280506e = universalProfileDeletePhoneNumberButton;
            this.f280507f = function1;
        }

        /* renamed from: a */
        public final void m218612a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1685282714, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (DeleteMobileNumberBottomSheet.kt:160)");
            }
            C70060p.m218596o(this.f280506e, !this.f280505d, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "DELETE_PHONE_NUMBER_SHEET_DELETE_BUTTON"), this.f280507f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m218612a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DeleteMobileNumberBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.p$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f280508d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileDeletePhoneNumberButton f280509e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UniversalProfileDeletePhoneNumberButton.Action, Unit> f280510f;

        /* JADX WARN: Multi-variable type inference failed */
        public f(boolean z14, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function1) {
            this.f280508d = z14;
            this.f280509e = universalProfileDeletePhoneNumberButton;
            this.f280510f = function1;
        }

        /* renamed from: a */
        public final void m218613a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1791789221, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (DeleteMobileNumberBottomSheet.kt:170)");
            }
            C70060p.m218596o(this.f280509e, !this.f280508d, C3519q2.m15206a(Modifier.INSTANCE, "DELETE_PHONE_NUMBER_SHEET_CANCEL_BUTTON"), this.f280510f, interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m218613a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m218568A(UiBanner uiBanner, String str, String str2, boolean z14, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, Function1 function1, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton2, Function1 function12, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (uiBanner != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-74102531, true, new b(uiBanner)), 3, null);
        }
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1466716770, true, new c(str)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(867387353, true, new d(str2)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1685282714, true, new e(z14, universalProfileDeletePhoneNumberButton, function1)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1791789221, true, new f(z14, universalProfileDeletePhoneNumberButton2, function12)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m218569B(String str, String str2, UiBanner uiBanner, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton2, boolean z14, InterfaceC2006f1 interfaceC2006f1, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218607z(str, str2, uiBanner, universalProfileDeletePhoneNumberButton, universalProfileDeletePhoneNumberButton2, z14, interfaceC2006f1, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m218570C(Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(43630427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(43630427, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetErrorContent (DeleteMobileNumberBottomSheet.kt:183)");
            }
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48508y4 = c18518c.m48508y4(interfaceC3048aMo12172C, i16);
            float fM48508y42 = c18518c.m48508y4(interfaceC3048aMo12172C, i16);
            function02 = function0;
            C88693r1.m278633e(function02, eVar, C1998d1.m7351n(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), fM48508y4, c18518c.m48112A5(interfaceC3048aMo12172C, i16), fM48508y42), interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.e.f208129f << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218571D(function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m218571D(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218570C(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m218572E(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1050727422);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1050727422, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.Description (DeleteMobileNumberBottomSheet.kt:218)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), C2043r1.m7573h(modifier, 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218573F(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m218573F(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218572E(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m218574G(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1241323384);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1241323384, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.Heading (DeleteMobileNumberBottomSheet.kt:204)");
            }
            AbstractC52073a.f fVar = new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null);
            interfaceC3048aMo12172C.mo12271u(-657123347);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sw1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C70060p.m218575H((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, fVar, C2043r1.m7573h(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.f.f208130f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218576I(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m218575H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m218576I(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218574G(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m218596o(final UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, boolean z14, final Modifier modifier, final Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1552330938);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileDeletePhoneNumberButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1552330938, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.Button (DeleteMobileNumberBottomSheet.kt:232)");
            }
            EgdsButton egdsButton = universalProfileDeletePhoneNumberButton.getButton().getEgdsButton();
            final UniversalProfileDeletePhoneNumberButton.Action action = universalProfileDeletePhoneNumberButton.getAction();
            String primary = egdsButton.getPrimary();
            String str = egdsButton.get__typename();
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-429431641);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(action) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sw1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70060p.m218597p(function1, action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            z15 = z14;
            C88697t.m278652d(primary, str, modifierM7573h, enumC82438h, z15, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i15 << 9) & 57344) | 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final boolean z16 = z15;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218598q(universalProfileDeletePhoneNumberButton, z16, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m218597p(Function1 function1, UniversalProfileDeletePhoneNumberButton.Action action) {
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m218598q(UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, boolean z14, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218596o(universalProfileDeletePhoneNumberButton, z14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m218599r(@NotNull final AbstractC70070z.DeleteMobileNumberBottomSheetState state, @NotNull final C2738f2 modalBottomSheetState, @NotNull final Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> onDeleteClicked, @NotNull final Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> onCancelClicked, @NotNull final Function0<Unit> onRetryClicked, @NotNull final Function0<Unit> onCloseClicked, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(onDeleteClicked, "onDeleteClicked");
        Intrinsics.checkNotNullParameter(onCancelClicked, "onCancelClicked");
        Intrinsics.checkNotNullParameter(onRetryClicked, "onRetryClicked");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(771714533);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDeleteClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCancelClicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRetryClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseClicked) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(771714533, i16, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheet (DeleteMobileNumberBottomSheet.kt:72)");
            }
            String title = state.getSheet().getTitle();
            String description = state.getSheet().getDescription();
            UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton = state.getSheet().getCancelButton().getUniversalProfileDeletePhoneNumberButton();
            UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton2 = state.getSheet().getDeleteButton().getUniversalProfileDeletePhoneNumberButton();
            String closeText = state.getSheet().getEgdsSheet().getEgdsSheetFragment().getCloseText();
            interfaceC3048aMo12172C.mo12271u(-1545707422);
            if (closeText == null) {
                closeText = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            UiBanner uiBanner = state.getUiBanner();
            boolean isInteractionBlocked = state.getIsInteractionBlocked();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87004d.m273024e(new AbstractC7990d.b(onCloseClicked, closeText, false, C76975c.m241308e(1059760635, true, new a(state, title, description, uiBanner, universalProfileDeletePhoneNumberButton2, universalProfileDeletePhoneNumberButton, isInteractionBlocked, onCancelClicked, onDeleteClicked, onRetryClicked), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(Modifier.INSTANCE, "DELETE_PHONE_NUMBER_SHEET"), modalBottomSheetState, false, false, false, null, interfaceC3048a2, AbstractC7990d.b.f41029f | 24624 | (C2738f2.f14586e << 6) | ((i16 << 3) & 896), 104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218606y(state, modalBottomSheetState, onDeleteClicked, onCancelClicked, onRetryClicked, onCloseClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final void m218600s(@NotNull AbstractC70070z.DeleteMobileNumberBottomSheetState state, @NotNull final InterfaceC70043a handler, @NotNull C2738f2 modalBottomSheetState, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final AbstractC70070z.DeleteMobileNumberBottomSheetState deleteMobileNumberBottomSheetState;
        final C2738f2 c2738f2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(652764149);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            deleteMobileNumberBottomSheetState = state;
            c2738f2 = modalBottomSheetState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(652764149, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheet (DeleteMobileNumberBottomSheet.kt:39)");
            }
            final ContextInput contextInput = ((InterfaceC74575g) interfaceC3048aMo12172C.mo12231e(C66903q.m209712K())).contextInput();
            interfaceC3048aMo12172C.mo12271u(-1545742691);
            int i16 = i15 & 112;
            boolean z14 = true;
            boolean zMo12203Q = (i16 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler))) | interfaceC3048aMo12172C.mo12203Q(contextInput);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sw1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C70060p.m218601t(handler, contextInput, (UniversalProfileDeletePhoneNumberButton.Action) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1545734355);
            boolean z15 = i16 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sw1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C70060p.m218602u(handler, (UniversalProfileDeletePhoneNumberButton.Action) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1545736788);
            boolean z16 = i16 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler));
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: sw1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70060p.m218603v(handler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1545731924);
            if (i16 != 32 && ((i15 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(handler))) {
                z14 = false;
            }
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: sw1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70060p.m218604w(handler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            deleteMobileNumberBottomSheetState = state;
            c2738f2 = modalBottomSheetState;
            m218599r(deleteMobileNumberBottomSheetState, c2738f2, function1, function12, function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | (i15 & 14) | (C2738f2.f14586e << 3));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218605x(deleteMobileNumberBottomSheetState, handler, c2738f2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m218601t(InterfaceC70043a interfaceC70043a, ContextInput contextInput, UniversalProfileDeletePhoneNumberButton.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        interfaceC70043a.mo207416j2(action, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m218602u(InterfaceC70043a interfaceC70043a, UniversalProfileDeletePhoneNumberButton.Action it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC70043a.mo207414a3();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m218603v(InterfaceC70043a interfaceC70043a) {
        interfaceC70043a.mo207417n2();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m218604w(InterfaceC70043a interfaceC70043a) {
        interfaceC70043a.mo207418o1();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m218605x(AbstractC70070z.DeleteMobileNumberBottomSheetState deleteMobileNumberBottomSheetState, InterfaceC70043a interfaceC70043a, C2738f2 c2738f2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m218600s(deleteMobileNumberBottomSheetState, interfaceC70043a, c2738f2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m218606y(AbstractC70070z.DeleteMobileNumberBottomSheetState deleteMobileNumberBottomSheetState, C2738f2 c2738f2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m218599r(deleteMobileNumberBottomSheetState, c2738f2, function1, function12, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m218607z(final String str, final String str2, final UiBanner uiBanner, final UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton, final UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton2, final boolean z14, final InterfaceC2006f1 interfaceC2006f1, final Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function1, final Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        boolean z15;
        InterfaceC2006f1 interfaceC2006f12;
        Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function13;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1687995186);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str3 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uiBanner) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(universalProfileDeletePhoneNumberButton) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(universalProfileDeletePhoneNumberButton2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 131072 : 65536;
        } else {
            z15 = z14;
        }
        if ((1572864 & i14) == 0) {
            interfaceC2006f12 = interfaceC2006f1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            interfaceC2006f12 = interfaceC2006f1;
        }
        if ((12582912 & i14) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 8388608 : 4194304;
        } else {
            function13 = function1;
        }
        if ((i14 & 100663296) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 67108864 : 33554432;
        }
        if ((i15 & 38347923) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1687995186, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetContent (DeleteMobileNumberBottomSheet.kt:129)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "DELETE_PHONE_NUMBER_SHEET_CONTENT");
            interfaceC3048aMo12172C.mo12271u(-607048337);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(uiBanner) | ((i15 & 14) == 4) | ((i15 & 112) == 32) | ((458752 & i15) == 131072) | interfaceC3048aMo12172C.mo12203Q(universalProfileDeletePhoneNumberButton) | ((234881024 & i15) == 67108864) | interfaceC3048aMo12172C.mo12203Q(universalProfileDeletePhoneNumberButton2) | ((29360128 & i15) == 8388608);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final boolean z16 = z15;
                i16 = i15;
                final String str4 = str3;
                final Function1<? super UniversalProfileDeletePhoneNumberButton.Action, Unit> function14 = function13;
                Function1 function15 = new Function1() { // from class: sw1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C70060p.m218568A(uiBanner, str, str4, z16, universalProfileDeletePhoneNumberButton, function12, universalProfileDeletePhoneNumberButton2, function14, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function15);
                objMo12199O = function15;
            } else {
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f12, false, fVarM7434o, null, null, false, (Function1) objMo12199O, interfaceC3048a2, ((i16 >> 12) & 896) | 6, 234);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70060p.m218569B(str, str2, uiBanner, universalProfileDeletePhoneNumberButton, universalProfileDeletePhoneNumberButton2, z14, interfaceC2006f1, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
