package kp1;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2844z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import ge.EgdsToast;
import hp1.EnumC32697b;
import hp1.SmartFormTrackingData;
import hz2.C33416e;
import ip1.C35294b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import jp1.C37734h;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kp1.C41465y0;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p052c3.C7442c;
import p268gk.SmartFormOpenSheetAction;
import p268gk.SmartFormSaveButton;
import p268gk.SmartFormToastAction;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p607t1.C71330i;
import p658v0.C76975c;
import pp1.C60778d;
import za3.C87008h;

/* compiled from: SmartFormSheet.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001aÙ\u0001\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u00022$\u0010\b\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aÏ\u0001\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u00022$\u0010\b\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a¥\u0001\u0010&\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u001e\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u00020#2$\u0010\b\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0003¢\u0006\u0004\b&\u0010'\u001a\u001d\u0010*\u001a\u00020\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0004H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001d0,H\u0001¢\u0006\u0004\b-\u0010.\u001a\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d0,H\u0001¢\u0006\u0004\b/\u0010.\u001a3\u00103\u001a\u00020\u0011*\u00020\u00112\u0006\u00100\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001dH\u0000¢\u0006\u0004\b3\u00104¨\u00065²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\f\u00102\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\u000e\u00101\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lgk/j0;", "data", "", "", "", "inputValueMap", "Lkotlin/Function1;", "", "onSaveButtonClick", "Lkotlin/Function2;", "", "Lhp1/b;", "onDismissClick", "Lkotlin/Function0;", "onUserInteraction", "Lhp1/g;", "trackFormEvent", "Landroidx/compose/ui/Modifier;", "modifier", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/material/z0;", "drawerState", "onShowToast", "isPositiveValidationEnabled", "isMultiRoomBookingEnabled", "s", "(Lgk/j0;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/material/z0;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;III)V", "Ll2/h;", "keyboardHeight", "y", "(Lgk/j0;FLjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/runtime/a;II)V", "Lip1/b;", "smartFormSectionElementFactory", "Law3/s0;", "inputValueFlow", "closeSheet", "J", "(Landroidx/compose/ui/Modifier;Lgk/j0;Lip1/b;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lkp1/q;", "fields", "N", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Ln0/d3;", "R", "(Landroidx/compose/runtime/a;I)Ln0/d3;", "U", "isSmallScreenDevice", "sheetContentHeight", "navigationBarHeight", "X", "(Landroidx/compose/ui/Modifier;ZFFF)Landroidx/compose/ui/Modifier;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp1.y0 */
/* loaded from: classes18.dex */
public final class C41465y0 {

    /* compiled from: SmartFormSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.y0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SmartFormOpenSheetAction f164783d;

        /* renamed from: e */
        public final /* synthetic */ Map<String, List<String>> f164784e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Map<String, ? extends List<String>>, Unit> f164785f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f164786g;

        /* renamed from: h */
        public final /* synthetic */ Function1<SmartFormTrackingData, Unit> f164787h;

        /* renamed from: i */
        public final /* synthetic */ String f164788i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f164789j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f164790k;

        /* renamed from: l */
        public final /* synthetic */ Function2<Boolean, EnumC32697b, Unit> f164791l;

        /* renamed from: m */
        public final /* synthetic */ boolean f164792m;

        /* renamed from: n */
        public final /* synthetic */ boolean f164793n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3<C42759h> f164794o;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SmartFormOpenSheetAction smartFormOpenSheetAction, Map<String, ? extends List<String>> map, Function1<? super Map<String, ? extends List<String>>, Unit> function1, Function0<Unit> function0, Function1<? super SmartFormTrackingData, Unit> function12, String str, xx1 xx1Var, Function1<? super String, Unit> function13, Function2<? super Boolean, ? super EnumC32697b, Unit> function2, boolean z14, boolean z15, InterfaceC53426d3<C42759h> interfaceC53426d3) {
            this.f164783d = smartFormOpenSheetAction;
            this.f164784e = map;
            this.f164785f = function1;
            this.f164786g = function0;
            this.f164787h = function12;
            this.f164788i = str;
            this.f164789j = xx1Var;
            this.f164790k = function13;
            this.f164791l = function2;
            this.f164792m = z14;
            this.f164793n = z15;
            this.f164794o = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m130699a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-704724329, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormSheet.<anonymous> (SmartFormSheet.kt:100)");
            }
            C41465y0.m130697y(this.f164783d, C41465y0.m130692t(this.f164794o), this.f164784e, this.f164785f, this.f164786g, this.f164787h, this.f164788i, this.f164789j, this.f164790k, this.f164791l, this.f164792m, this.f164793n, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130699a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp1.y0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f164795d;

        /* renamed from: e */
        public final /* synthetic */ SmartFormOpenSheetAction f164796e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Boolean, EnumC32697b, Unit> f164797f;

        /* renamed from: g */
        public final /* synthetic */ C2844z0 f164798g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, List<String>> f164799h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Map<String, ? extends List<String>>, Unit> f164800i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f164801j;

        /* renamed from: k */
        public final /* synthetic */ Function1<SmartFormTrackingData, Unit> f164802k;

        /* renamed from: l */
        public final /* synthetic */ String f164803l;

        /* renamed from: m */
        public final /* synthetic */ xx1 f164804m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f164805n;

        /* renamed from: o */
        public final /* synthetic */ boolean f164806o;

        /* renamed from: p */
        public final /* synthetic */ boolean f164807p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3<C42759h> f164808q;

        /* compiled from: SmartFormSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kp1.y0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SmartFormOpenSheetAction f164809d;

            /* renamed from: e */
            public final /* synthetic */ Map<String, List<String>> f164810e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Map<String, ? extends List<String>>, Unit> f164811f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f164812g;

            /* renamed from: h */
            public final /* synthetic */ Function1<SmartFormTrackingData, Unit> f164813h;

            /* renamed from: i */
            public final /* synthetic */ String f164814i;

            /* renamed from: j */
            public final /* synthetic */ xx1 f164815j;

            /* renamed from: k */
            public final /* synthetic */ Function1<String, Unit> f164816k;

            /* renamed from: l */
            public final /* synthetic */ Function2<Boolean, EnumC32697b, Unit> f164817l;

            /* renamed from: m */
            public final /* synthetic */ boolean f164818m;

            /* renamed from: n */
            public final /* synthetic */ boolean f164819n;

            /* renamed from: o */
            public final /* synthetic */ InterfaceC53426d3<C42759h> f164820o;

            /* JADX WARN: Multi-variable type inference failed */
            public a(SmartFormOpenSheetAction smartFormOpenSheetAction, Map<String, ? extends List<String>> map, Function1<? super Map<String, ? extends List<String>>, Unit> function1, Function0<Unit> function0, Function1<? super SmartFormTrackingData, Unit> function12, String str, xx1 xx1Var, Function1<? super String, Unit> function13, Function2<? super Boolean, ? super EnumC32697b, Unit> function2, boolean z14, boolean z15, InterfaceC53426d3<C42759h> interfaceC53426d3) {
                this.f164809d = smartFormOpenSheetAction;
                this.f164810e = map;
                this.f164811f = function1;
                this.f164812g = function0;
                this.f164813h = function12;
                this.f164814i = str;
                this.f164815j = xx1Var;
                this.f164816k = function13;
                this.f164817l = function2;
                this.f164818m = z14;
                this.f164819n = z15;
                this.f164820o = interfaceC53426d3;
            }

            /* renamed from: a */
            public final void m130703a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(247957890, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormSheet.<anonymous>.<anonymous> (SmartFormSheet.kt:154)");
                }
                C41465y0.m130697y(this.f164809d, C41465y0.m130692t(this.f164820o), this.f164810e, this.f164811f, this.f164812g, this.f164813h, this.f164814i, this.f164815j, this.f164816k, this.f164817l, this.f164818m, this.f164819n, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m130703a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, SmartFormOpenSheetAction smartFormOpenSheetAction, Function2<? super Boolean, ? super EnumC32697b, Unit> function2, C2844z0 c2844z0, Map<String, ? extends List<String>> map, Function1<? super Map<String, ? extends List<String>>, Unit> function1, Function0<Unit> function0, Function1<? super SmartFormTrackingData, Unit> function12, String str, xx1 xx1Var, Function1<? super String, Unit> function13, boolean z14, boolean z15, InterfaceC53426d3<C42759h> interfaceC53426d3) {
            this.f164795d = modifier;
            this.f164796e = smartFormOpenSheetAction;
            this.f164797f = function2;
            this.f164798g = c2844z0;
            this.f164799h = map;
            this.f164800i = function1;
            this.f164801j = function0;
            this.f164802k = function12;
            this.f164803l = str;
            this.f164804m = xx1Var;
            this.f164805n = function13;
            this.f164806o = z14;
            this.f164807p = z15;
            this.f164808q = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final Unit m130701h(Function2 function2) {
            function2.invoke(Boolean.FALSE, EnumC32697b.f122940e);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m130702g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2098924966, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormSheet.<anonymous> (SmartFormSheet.kt:143)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f164795d, "SmartFormSideSheet");
            String heading = this.f164796e.getSheet().getSmartFormSheet().getHeading();
            String closeText = this.f164796e.getSheet().getSmartFormSheet().getSheet().getSmartFormEgdsSheetFragment().getCloseText();
            interfaceC3048a.mo12271u(-466607521);
            if (closeText == null) {
                closeText = C71330i.m223057b(C9031R.string.sheet_close_button_content_desc, interfaceC3048a, 0);
            }
            String str = closeText;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-466644197);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f164797f);
            final Function2<Boolean, EnumC32697b, Unit> function2 = this.f164797f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp1.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41465y0.b.m130701h(function2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87008h.m273071a(new AbstractC7990d.e(heading, (Function0) objMo12199O, str, null, null, null, false, C76975c.m241308e(247957890, true, new a(this.f164796e, this.f164799h, this.f164800i, this.f164801j, this.f164802k, this.f164803l, this.f164804m, this.f164805n, this.f164797f, this.f164806o, this.f164807p, this.f164808q), interfaceC3048a, 54), Constants.SWIPE_MIN_DISTANCE, null), modifierM15206a, this.f164798g, false, true, EnumC42771t.Rtl, null, interfaceC3048a, 221184 | AbstractC7990d.e.f41035o, 72);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m130702g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"kp1/y0$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp1.y0$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ View f164821a;

        /* renamed from: b */
        public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f164822b;

        public c(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            this.f164821a = view;
            this.f164822b = onGlobalLayoutListener;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f164821a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f164822b);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"kp1/y0$d", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp1.y0$d */
    public static final class d implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ ViewTreeObserver f164823a;

        /* renamed from: b */
        public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f164824b;

        public d(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            this.f164823a = viewTreeObserver;
            this.f164824b = onGlobalLayoutListener;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f164823a.removeOnGlobalLayoutListener(this.f164824b);
        }
    }

    /* renamed from: A */
    public static final Unit m130649A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m130650B(String str, ValidationError validationError, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m130651C(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m130652D(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final float m130653E(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* renamed from: F */
    public static final float m130654F(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: G */
    public static final void m130655G(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: H */
    public static final Unit m130656H(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C42759h.m134761m(m130654F(interfaceC53449i1), C42759h.m134762p(0)) <= 0) {
            m130655G(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(it.mo14052b())));
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m130657I(SmartFormOpenSheetAction smartFormOpenSheetAction, float f14, Map map, Function1 function1, Function0 function0, Function1 function12, String str, xx1 xx1Var, Function1 function13, Function2 function2, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130697y(smartFormOpenSheetAction, f14, map, function1, function0, function12, str, xx1Var, function13, function2, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010a  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m130658J(androidx.compose.p019ui.Modifier r26, final p268gk.SmartFormOpenSheetAction r27, final ip1.C35294b r28, final aw3.InterfaceC5625s0<? extends java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>> r29, final kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>, kotlin.Unit> r30, final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super hp1.EnumC32697b, kotlin.Unit> r31, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, final boolean r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp1.C41465y0.m130658J(androidx.compose.ui.Modifier, gk.j0, ip1.b, aw3.s0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m130659K(InterfaceC5625s0 interfaceC5625s0, Function1 function1, SmartFormOpenSheetAction smartFormOpenSheetAction, Function2 function2, List list, Function1 function12) {
        SmartFormSaveButton.Action action;
        SmartFormToastAction smartFormToastAction;
        SmartFormToastAction.Toast toast;
        EgdsToast egdsToast;
        String text;
        if (!m130661M(list)) {
            Map map = (Map) interfaceC5625s0.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.m130352t1((String) it.next()).toString());
                }
                linkedHashMap.put(key, arrayList);
            }
            function1.invoke(linkedHashMap);
            List<SmartFormSaveButton.Action> listM90376a = smartFormOpenSheetAction.getSheet().getSmartFormSheet().getSaveButton().getSmartFormSaveButton().m90376a();
            if (listM90376a != null && (action = (SmartFormSaveButton.Action) CollectionsKt.firstOrNull(listM90376a)) != null && (smartFormToastAction = action.getSmartFormToastAction()) != null && (toast = smartFormToastAction.getToast()) != null && (egdsToast = toast.getEgdsToast()) != null && (text = egdsToast.getText()) != null) {
                function12.invoke(text);
            }
            function2.invoke(Boolean.FALSE, EnumC32697b.f122941f);
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m130660L(Modifier modifier, SmartFormOpenSheetAction smartFormOpenSheetAction, C35294b c35294b, InterfaceC5625s0 interfaceC5625s0, Function1 function1, Function2 function2, Function1 function12, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130658J(modifier, smartFormOpenSheetAction, c35294b, interfaceC5625s0, function1, function2, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final boolean m130661M(List<C41448q> list) {
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z14 = false;
            while (it.hasNext()) {
                if (!((C41448q) it.next()).validate().isEmpty() || z14) {
                    z14 = true;
                }
            }
            return z14;
        }
    }

    /* renamed from: N */
    public static final void m130662N(final List<C41448q> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1756316510);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1756316510, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormSheetFields (SmartFormSheet.kt:352)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-781175738);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C41448q) it.next()).mo105511a(Modifier.INSTANCE, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41465y0.m130663O(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m130663O(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130662N(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: R */
    public static final InterfaceC53426d3<C42759h> m130666R(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1677377621);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1677377621, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.keyboardHeightAsState (SmartFormSheet.kt:363)");
        }
        interfaceC3048a.mo12271u(-596957611);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        interfaceC3048a.mo12271u(-596952819);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(view) | interfaceC3048a.mo12268t(interfaceC42755d);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: kp1.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C41465y0.m130667S(view, interfaceC53449i1, interfaceC42755d, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(view, (Function1) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: S */
    public static final InterfaceC53418c0 m130667S(final View view, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC42755d interfaceC42755d, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: kp1.m0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C41465y0.m130668T(view, interfaceC53449i1, interfaceC42755d);
            }
        };
        view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new c(view, onGlobalLayoutListener);
    }

    /* renamed from: T */
    public static final void m130668T(View view, InterfaceC53449i1 interfaceC53449i1, InterfaceC42755d interfaceC42755d) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        interfaceC53449i1.setValue(C42759h.m134760k(interfaceC42755d.mo6764w(view.getRootView().getHeight() - rect.bottom)));
    }

    @NotNull
    /* renamed from: U */
    public static final InterfaceC53426d3<C42759h> m130669U(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(970146123);
        if (C3049b.m12463J()) {
            C3049b.m12472S(970146123, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.navigationBarHeightState (SmartFormSheet.kt:387)");
        }
        interfaceC3048a.mo12271u(542149193);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        interfaceC3048a.mo12271u(542155891);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(view) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(viewTreeObserver);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: kp1.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C41465y0.m130670V(viewTreeObserver, view, interfaceC42755d, interfaceC53449i1, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(viewTreeObserver, (Function1) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: V */
    public static final InterfaceC53418c0 m130670V(ViewTreeObserver viewTreeObserver, final View view, final InterfaceC42755d interfaceC42755d, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: kp1.n0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C41465y0.m130671W(view, interfaceC42755d, interfaceC53449i1);
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new d(viewTreeObserver, onGlobalLayoutListener);
    }

    /* renamed from: W */
    public static final void m130671W(View view, InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1) {
        C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
        C7442c c7442cM145178f = c46032e2M144965F != null ? c46032e2M144965F.m145178f(C46032e2.l.m145240g()) : null;
        if (c7442cM145178f != null) {
            interfaceC53449i1.setValue(C42759h.m134760k(interfaceC42755d.mo6764w(c7442cM145178f.f38455d)));
        }
    }

    @NotNull
    /* renamed from: X */
    public static final Modifier m130672X(@NotNull Modifier sheetContentModifier, boolean z14, float f14, float f15, float f16) {
        Intrinsics.checkNotNullParameter(sheetContentModifier, "$this$sheetContentModifier");
        if (!z14) {
            return sheetContentModifier;
        }
        float f17 = 0;
        return (C42759h.m134761m(f14, C42759h.m134762p(f17)) <= 0 || C42759h.m134761m(f15, C42759h.m134762p(f17)) <= 0) ? C2043r1.m7569d(sheetContentModifier, 0.0f, 1, null) : C2043r1.m7574i(sheetContentModifier, C42759h.m134762p(C42759h.m134762p(f15 - f14) + f16));
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m130691s(@org.jetbrains.annotations.NotNull final p268gk.SmartFormOpenSheetAction r29, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super hp1.EnumC32697b, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super hp1.SmartFormTrackingData, kotlin.Unit> r34, androidx.compose.p019ui.Modifier r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, @org.jetbrains.annotations.NotNull final md0.xx1 r37, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2844z0 r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r39, final boolean r40, final boolean r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp1.C41465y0.m130691s(gk.j0, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.lang.String, md0.xx1, androidx.compose.material.z0, kotlin.jvm.functions.Function1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final float m130692t(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* renamed from: u */
    public static final Unit m130693u(Function2 function2) {
        function2.invoke(Boolean.FALSE, EnumC32697b.f122940e);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m130694v(Function2 function2) {
        function2.invoke(Boolean.FALSE, EnumC32697b.f122943h);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m130695w(Function2 function2) {
        function2.invoke(Boolean.FALSE, EnumC32697b.f122943h);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m130696x(SmartFormOpenSheetAction smartFormOpenSheetAction, Map map, Function1 function1, Function2 function2, Function0 function0, Function1 function12, Modifier modifier, String str, xx1 xx1Var, C2844z0 c2844z0, Function1 function13, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m130691s(smartFormOpenSheetAction, map, function1, function2, function0, function12, modifier, str, xx1Var, c2844z0, function13, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m130697y(final SmartFormOpenSheetAction smartFormOpenSheetAction, final float f14, final Map<String, ? extends List<String>> map, final Function1<? super Map<String, ? extends List<String>>, Unit> function1, final Function0<Unit> function0, final Function1<? super SmartFormTrackingData, Unit> function12, final String str, final xx1 xx1Var, final Function1<? super String, Unit> function13, final Function2<? super Boolean, ? super EnumC32697b, Unit> function2, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super Map<String, ? extends List<String>>, Unit> function14;
        Function0<Unit> function02;
        Function1<? super SmartFormTrackingData, Unit> function15;
        String str2;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1208330417);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(smartFormOpenSheetAction) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(map) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function14 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 2048 : 1024;
        } else {
            function14 = function1;
        }
        if ((i14 & 24576) == 0) {
            function02 = function0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function02 = function0;
        }
        if ((196608 & i14) == 0) {
            function15 = function12;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function15) ? 131072 : 65536;
        } else {
            function15 = function12;
        }
        if ((1572864 & i14) == 0) {
            str2 = str;
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            str2 = str;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        int i18 = i17;
        if ((i16 & 306783379) == 306783378 && (i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1208330417, i16, i18, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormSheetContainer (SmartFormSheet.kt:197)");
            }
            interfaceC3048aMo12172C.mo12271u(905744254);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C5629u0.m25784a(map);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC5597e0 interfaceC5597e0 = (InterfaceC5597e0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(905748426);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function2() { // from class: kp1.t0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C41465y0.m130698z(interfaceC5597e0, (String) obj, (List) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function2 function22 = (Function2) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(905758297);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C35294b(new C37734h(function22, new Function0() { // from class: kp1.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41465y0.m130649A();
                    }
                }, new C60778d(), function02, function15, C33416e.f126056a.m99026i(), xx1Var, str2, new Function3() { // from class: kp1.v0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C41465y0.m130650B((String) obj, (ValidationError) obj2, ((Boolean) obj3).booleanValue());
                    }
                }, new Function1() { // from class: kp1.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41465y0.m130651C((String) obj);
                    }
                }), z14, new Function1() { // from class: kp1.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41465y0.m130652D((String) obj);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            C35294b c35294b = (C35294b) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC5625s0 interfaceC5625s0M25678b = C5608k.m25678b(interfaceC5597e0);
            InterfaceC53426d3<C42759h> interfaceC53426d3M130669U = m130669U(interfaceC3048aMo12172C, 0);
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
            boolean z16 = enumC43634cM137068a == EnumC43634c.f174739e || enumC43634cM137068a == EnumC43634c.f174738d;
            interfaceC3048aMo12172C.mo12271u(905796051);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM130672X = m130672X(Modifier.INSTANCE, z16, f14, m130654F(interfaceC53449i1), m130653E(interfaceC53426d3M130669U));
            interfaceC3048aMo12172C.mo12271u(905805666);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: kp1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41465y0.m130656H(interfaceC42755d, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM130672X, (Function1) objMo12199O5);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14150a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m130658J(null, smartFormOpenSheetAction, c35294b, interfaceC5625s0M25678b, function14, function2, function13, z15, interfaceC3048a2, ((i16 << 3) & 57456) | ((i16 >> 12) & 458752) | ((i16 >> 6) & 3670016) | (29360128 & (i18 << 18)), 1);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41465y0.m130657I(smartFormOpenSheetAction, f14, map, function1, function0, function12, str, xx1Var, function13, function2, z14, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m130698z(InterfaceC5597e0 interfaceC5597e0, String inputId, List values) {
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        Intrinsics.checkNotNullParameter(values, "values");
        Map mapM123589B = C41077t.m123589B((Map) interfaceC5597e0.getValue());
        mapM123589B.put(inputId, values);
        interfaceC5597e0.mo25601h(mapM123589B);
        return Unit.f159932a;
    }
}
