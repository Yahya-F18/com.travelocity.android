package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.EnumC18466w;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db3.C21573d;
import hb3.C31808e;
import java.util.ArrayList;
import java.util.List;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.TextStyle;

/* compiled from: InputHelpers.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aQ\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001aS\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r0\u001f2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b!\u0010\"\u001aS\u0010'\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\r2\b\b\u0002\u0010$\u001a\u00020\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\rH\u0001¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010)\u001a\u00020\u0015H\u0003¢\u0006\u0004\b)\u0010*\u001a!\u0010+\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b+\u0010,\u001a#\u00100\u001a\u00020\u0015*\u00020-2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001a\u000f\u00102\u001a\u00020\u0000H\u0001¢\u0006\u0004\b2\u0010\u0002\u001a\u000f\u00103\u001a\u00020\u0000H\u0001¢\u0006\u0004\b3\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"Lx1/v0;", "m", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "", "focused", "error", "readOnly", "Landroidx/compose/foundation/j;", "l", "(ZZZLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/j;", "Ll2/h;", "h", "(ZZLandroidx/compose/runtime/a;I)F", "", "placeHolder", "Landroidx/compose/ui/Modifier;", "modifier", "", "maxLines", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "value", "required", "fakeInput", "placeholder", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;ZZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "Lkotlin/Pair;", "Lx1/d;", "j", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Landroidx/compose/runtime/a;II)Lkotlin/Pair;", "textValue", "instructions", "errorMessage", "validationText", "i", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;II)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)V", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lv1/w;", "Landroid/content/Context;", "context", "k", "(Lv1/w;ZLandroid/content/Context;)V", "g", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.f */
/* loaded from: classes7.dex */
public final class C75359f {

    /* compiled from: InputHelpers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.f$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f305076d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f305077d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14) {
            super(2);
            this.f305077d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75359f.m236353a(interfaceC3048a, C53512x1.m167679a(this.f305077d | 1));
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.f$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305078d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f305079e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Modifier modifier) {
            super(2);
            this.f305078d = str;
            this.f305079e = modifier;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1692360437, i14, -1, "com.expediagroup.egds.components.core.composables.input.InputErrorMessage.<anonymous> (InputHelpers.kt:214)");
            }
            TextStyle textStyleM228477T = C72522f.f292892a.m228477T(interfaceC3048a, C72522f.f292893b);
            C2711a4.m10603b(this.f305078d, this.f305079e, C75358e.f305075a.m236340c(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM228477T, interfaceC3048a, 0, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305080d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f305081e;

        /* renamed from: f */
        public final /* synthetic */ int f305082f;

        /* renamed from: g */
        public final /* synthetic */ int f305083g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f305080d = str;
            this.f305081e = modifier;
            this.f305082f = i14;
            this.f305083g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75359f.m236354b(this.f305080d, this.f305081e, interfaceC3048a, C53512x1.m167679a(this.f305082f | 1), this.f305083g);
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.f$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Pair<C81400d, String> f305084d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Pair<C81400d, String> pair) {
            super(1);
            this.f305084d = pair;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSInputLabel");
            C77035t.m241632d0(semantics, this.f305084d.m122971f());
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.f$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305085d;

        /* renamed from: e */
        public final /* synthetic */ String f305086e;

        /* renamed from: f */
        public final /* synthetic */ boolean f305087f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f305088g;

        /* renamed from: h */
        public final /* synthetic */ boolean f305089h;

        /* renamed from: i */
        public final /* synthetic */ boolean f305090i;

        /* renamed from: j */
        public final /* synthetic */ String f305091j;

        /* renamed from: k */
        public final /* synthetic */ int f305092k;

        /* renamed from: l */
        public final /* synthetic */ int f305093l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, boolean z14, Modifier modifier, boolean z15, boolean z16, String str3, int i14, int i15) {
            super(2);
            this.f305085d = str;
            this.f305086e = str2;
            this.f305087f = z14;
            this.f305088g = modifier;
            this.f305089h = z15;
            this.f305090i = z16;
            this.f305091j = str3;
            this.f305092k = i14;
            this.f305093l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75359f.m236355c(this.f305085d, this.f305086e, this.f305087f, this.f305088g, this.f305089h, this.f305090i, this.f305091j, interfaceC3048a, C53512x1.m167679a(this.f305092k | 1), this.f305093l);
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.f$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305094d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(1);
            this.f305094d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSInputPlaceholder");
            C77035t.m241632d0(semantics, this.f305094d);
        }
    }

    /* compiled from: InputHelpers.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.f$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305095d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f305096e;

        /* renamed from: f */
        public final /* synthetic */ int f305097f;

        /* renamed from: g */
        public final /* synthetic */ int f305098g;

        /* renamed from: h */
        public final /* synthetic */ int f305099h;

        /* renamed from: i */
        public final /* synthetic */ int f305100i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, Modifier modifier, int i14, int i15, int i16, int i17) {
            super(2);
            this.f305095d = str;
            this.f305096e = modifier;
            this.f305097f = i14;
            this.f305098g = i15;
            this.f305099h = i16;
            this.f305100i = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75359f.m236356d(this.f305095d, this.f305096e, this.f305097f, this.f305098g, interfaceC3048a, C53512x1.m167679a(this.f305099h | 1), this.f305100i);
        }
    }

    /* renamed from: a */
    public static final void m236353a(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2094446749);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2094446749, i14, -1, "com.expediagroup.egds.components.core.composables.input.AddRequiredStar (InputHelpers.kt:188)");
            }
            float fM223050a = C71327f.m223050a(C18376R.dimen.input__required_indicator__spacing_between, interfaceC3048aMo12172C, 0);
            TextStyle textStyle = new TextStyle(C75358e.f305075a.m236344g(interfaceC3048aMo12172C, 6), 0L, EnumC18466w.INSTANCE.m46478a(C71327f.m223052c(C18376R.integer.input__required_indicator__font_weight, interfaceC3048aMo12172C, 0)), (C7423y) null, (C7424z) null, C21573d.m63398a(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, C33519j.INSTANCE.m99528d(), 0, 0L, (TextIndent) null, C7835a.m32276b(), (LineHeightStyle) null, 0, 0, (C33528s) null, 16220122, (DefaultConstructorMarker) null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7557A(companion, fM223050a), interfaceC3048aMo12172C, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b("*", C77028m.m241498f(C3519q2.m15206a(companion, "EGDSRequiredAsterisk"), false, a.f305076d, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3048a2, 6, 0, 65532);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(i14));
        }
    }

    /* renamed from: b */
    public static final void m236354b(@NotNull String errorMessage, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2093140386);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(errorMessage) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2093140386, i16, -1, "com.expediagroup.egds.components.core.composables.input.InputErrorMessage (InputHelpers.kt:212)");
            }
            C31808e.m94417a(Modifier.INSTANCE, C76975c.m241308e(-1692360437, true, new c(errorMessage, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(errorMessage, modifier, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236355c(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, boolean r38, androidx.compose.p019ui.Modifier r39, boolean r40, boolean r41, java.lang.String r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75359f.m236355c(java.lang.String, java.lang.String, boolean, androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236356d(@org.jetbrains.annotations.NotNull java.lang.String r26, androidx.compose.p019ui.Modifier r27, int r28, int r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75359f.m236356d(java.lang.String, androidx.compose.ui.Modifier, int, int, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: f */
    public static final TextStyle m236358f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1442297005);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1442297005, i14, -1, "com.expediagroup.egds.components.core.composables.input.defaultLabelStyle (InputHelpers.kt:239)");
        }
        TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228480W(interfaceC3048a, C72522f.f292893b), C75358e.f305075a.m236342e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16252926, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }

    @NotNull
    /* renamed from: g */
    public static final TextStyle m236359g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1237479027);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1237479027, i14, -1, "com.expediagroup.egds.components.core.composables.input.floatedLabelStyle (InputHelpers.kt:233)");
        }
        TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228478U(interfaceC3048a, C72522f.f292893b), C75358e.f305075a.m236342e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16252926, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }

    /* renamed from: h */
    public static final float m236360h(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48386j2;
        interfaceC3048a.mo12271u(-1418320469);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1418320469, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputBorderWidth (InputHelpers.kt:70)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-993078801);
            fM48386j2 = C18518c.f60317a.m48402l2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-993077201);
            fM48386j2 = C18518c.f60317a.m48394k2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-993075631);
            fM48386j2 = C18518c.f60317a.m48386j2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48386j2;
    }

    @NotNull
    /* renamed from: i */
    public static final String m236361i(@NotNull String label, String str, @NotNull String textValue, String str2, String str3, boolean z14, String str4, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        interfaceC3048a.mo12271u(660422803);
        String str5 = (i15 & 8) != 0 ? "" : str2;
        String str6 = (i15 & 16) != 0 ? null : str3;
        boolean z15 = (i15 & 32) != 0 ? false : z14;
        String str7 = (i15 & 64) != 0 ? "" : str4;
        if (C3049b.m12463J()) {
            C3049b.m12472S(660422803, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputContentDescription (InputHelpers.kt:170)");
        }
        List listM123532s = C41063f.m123532s(label, str, str5, z15 ? C77024i.m241443m(C77024i.INSTANCE.m241445a()) : "", textValue, str6, str7);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123532s) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String strE0 = CollectionsKt.m123302E0(arrayList, " ", null, null, 0, null, null, 62, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strE0;
    }

    @NotNull
    /* renamed from: j */
    public static final Pair<C81400d, String> m236362j(@NotNull String label, @NotNull String value, boolean z14, boolean z15, boolean z16, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        TextStyle textStyleM236359g;
        String str2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        interfaceC3048a.mo12271u(410060309);
        if ((i15 & 8) != 0) {
            z15 = false;
        }
        if ((i15 & 16) != 0) {
            z16 = false;
        }
        if ((i15 & 32) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(410060309, i14, -1, "com.expediagroup.egds.components.core.composables.input.labelText (InputHelpers.kt:144)");
        }
        boolean z17 = z14 && !z16;
        if (value.length() <= 0 && ((str == null || StringsKt.m130339n0(str)) && !z17)) {
            interfaceC3048a.mo12271u(1767880554);
            textStyleM236359g = m236358f(interfaceC3048a, 0);
        } else {
            interfaceC3048a.mo12271u(1767879754);
            textStyleM236359g = m236359g(interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        C81400d.a aVar = new C81400d.a(label);
        aVar.m257444c(textStyleM236359g.getSpanStyle(), 0, label.length());
        C81400d c81400dM257458q = aVar.m257458q();
        if (z15) {
            String strM223057b = C71330i.m223057b(C18376R.string.required_content_description, interfaceC3048a, 0);
            str2 = c81400dM257458q.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String() + " " + strM223057b;
        } else {
            str2 = c81400dM257458q.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
        }
        Pair<C81400d, String> pair = new Pair<>(c81400dM257458q, str2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: k */
    public static final void m236363k(@NotNull InterfaceC77038w interfaceC77038w, boolean z14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (z14) {
            C77035t.m241647l(interfaceC77038w);
            String string = C37921a.m113651c(context, C18376R.string.read_only_textinput_role).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C77035t.m241664t0(interfaceC77038w, string);
        }
    }

    @NotNull
    /* renamed from: l */
    public static final BorderStroke m236364l(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        BorderStroke borderStrokeM7183a;
        interfaceC3048a.mo12271u(1318925012);
        if ((i15 & 4) != 0) {
            z16 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1318925012, i14, -1, "com.expediagroup.egds.components.core.composables.input.textFieldBorderStroke (InputHelpers.kt:58)");
        }
        if (z16) {
            borderStrokeM7183a = C1962k.m7183a(C42759h.m134762p(0), Color.INSTANCE.m13137g());
        } else {
            borderStrokeM7183a = C1962k.m7183a(m236360h(z14, z15, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT), C75358e.f305075a.m236347j(z14, z15, interfaceC3048a, (i14 & 14) | 384 | (i14 & 112)));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    @NotNull
    /* renamed from: m */
    public static final TextStyle m236365m(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1953268868);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1953268868, i14, -1, "com.expediagroup.egds.components.core.composables.input.valueTextStyle (InputHelpers.kt:47)");
        }
        TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228482Y(interfaceC3048a, C72522f.f292893b), C75358e.f305075a.m236346i(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, C33519j.INSTANCE.m99530f(), 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16220158, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }
}
