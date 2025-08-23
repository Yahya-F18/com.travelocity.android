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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.checkout.C18375R;
import com.expediagroup.egds.components.core.composables.EnumC18466w;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db3.C21573d;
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
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: InputHelpersCheckout.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\f\u0010\r\u001aB\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a[\u0010 \u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u0003H\u0001¢\u0006\u0004\b \u0010!\u001a]\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\"2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u0003H\u0001¢\u0006\u0004\b$\u0010%\u001aS\u0010*\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010'\u001a\u00020\u000e2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u000eH\u0001¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\u0017H\u0003¢\u0006\u0004\b,\u0010-\u001a#\u00101\u001a\u00020\u0017*\u00020.2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102\u001a\u000f\u00103\u001a\u00020\u0000H\u0001¢\u0006\u0004\b3\u0010\u0002\u001a\u000f\u00104\u001a\u00020\u0000H\u0001¢\u0006\u0004\b4\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, m122960d2 = {"Lx1/v0;", "l", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "", "focused", "error", "readOnly", "valid", "Landroidx/compose/foundation/j;", "k", "(ZZZZLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/j;", "Ll2/h;", "g", "(ZZLandroidx/compose/runtime/a;I)F", "", "placeHolder", "Landroidx/compose/ui/Modifier;", "modifier", "", "maxLines", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "withValidationStyle", "", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;IIZLandroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "value", "required", "fakeInput", "placeholder", "isValidInput", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;ZZLjava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lkotlin/Pair;", "Lx1/d;", "i", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZLandroidx/compose/runtime/a;II)Lkotlin/Pair;", "textValue", "instructions", "errorMessage", "validationText", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;II)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)V", "Lv1/w;", "Landroid/content/Context;", "context", "j", "(Lv1/w;ZLandroid/content/Context;)V", PhoneLaunchActivity.TAG, "e", "checkout_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v93.d */
/* loaded from: classes7.dex */
public final class C77497d {

    /* compiled from: InputHelpersCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.d$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Pair<C81400d, String> f315888d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Pair<C81400d, String> pair) {
            super(1);
            this.f315888d = pair;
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
            C77035t.m241632d0(semantics, this.f315888d.m122971f());
        }
    }

    /* compiled from: InputHelpersCheckout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.d$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315889d;

        /* renamed from: e */
        public final /* synthetic */ String f315890e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315891f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f315892g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315893h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315894i;

        /* renamed from: j */
        public final /* synthetic */ String f315895j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315896k;

        /* renamed from: l */
        public final /* synthetic */ int f315897l;

        /* renamed from: m */
        public final /* synthetic */ int f315898m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, boolean z14, Modifier modifier, boolean z15, boolean z16, String str3, boolean z17, int i14, int i15) {
            super(2);
            this.f315889d = str;
            this.f315890e = str2;
            this.f315891f = z14;
            this.f315892g = modifier;
            this.f315893h = z15;
            this.f315894i = z16;
            this.f315895j = str3;
            this.f315896k = z17;
            this.f315897l = i14;
            this.f315898m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77497d.m243184a(this.f315889d, this.f315890e, this.f315891f, this.f315892g, this.f315893h, this.f315894i, this.f315895j, this.f315896k, interfaceC3048a, C53512x1.m167679a(this.f315897l | 1), this.f315898m);
        }
    }

    /* compiled from: InputHelpersCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.d$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315899d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f315899d = str;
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
            C77035t.m241632d0(semantics, this.f315899d);
        }
    }

    /* compiled from: InputHelpersCheckout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.d$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315900d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f315901e;

        /* renamed from: f */
        public final /* synthetic */ int f315902f;

        /* renamed from: g */
        public final /* synthetic */ int f315903g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315904h;

        /* renamed from: i */
        public final /* synthetic */ int f315905i;

        /* renamed from: j */
        public final /* synthetic */ int f315906j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Modifier modifier, int i14, int i15, boolean z14, int i16, int i17) {
            super(2);
            this.f315900d = str;
            this.f315901e = modifier;
            this.f315902f = i14;
            this.f315903g = i15;
            this.f315904h = z14;
            this.f315905i = i16;
            this.f315906j = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77497d.m243185b(this.f315900d, this.f315901e, this.f315902f, this.f315903g, this.f315904h, interfaceC3048a, C53512x1.m167679a(this.f315905i | 1), this.f315906j);
        }
    }

    /* compiled from: InputHelpersCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.d$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f315907d = new e();

        public e() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: InputHelpersCheckout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.d$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315908d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14) {
            super(2);
            this.f315908d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77497d.m243186c(interfaceC3048a, C53512x1.m167679a(this.f315908d | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243184a(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, boolean r40, androidx.compose.p019ui.Modifier r41, boolean r42, boolean r43, java.lang.String r44, boolean r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77497d.m243184a(java.lang.String, java.lang.String, boolean, androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243185b(@org.jetbrains.annotations.NotNull java.lang.String r27, androidx.compose.p019ui.Modifier r28, int r29, int r30, boolean r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77497d.m243185b(java.lang.String, androidx.compose.ui.Modifier, int, int, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m243186c(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(679978308);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(679978308, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.RequiredStarIndicator (InputHelpersCheckout.kt:203)");
            }
            float fM223050a = C71327f.m223050a(C18375R.dimen.input__required_indicator__spacing_between, interfaceC3048aMo12172C, 0);
            TextStyle textStyle = new TextStyle(C77496c.f315887a.m243179g(interfaceC3048aMo12172C, 6), 0L, EnumC18466w.INSTANCE.m46478a(C71327f.m223052c(C18375R.integer.input__required_indicator__font_weight, interfaceC3048aMo12172C, 0)), (C7423y) null, (C7424z) null, C21573d.m63398a(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, C33519j.INSTANCE.m99528d(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16744410, (DefaultConstructorMarker) null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7557A(companion, fM223050a), interfaceC3048aMo12172C, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b("*", C77028m.m241495c(C3519q2.m15206a(companion, "EGDSRequiredAsterisk"), e.f315907d), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3048a2, 6, 0, 65532);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(i14));
        }
    }

    @NotNull
    /* renamed from: e */
    public static final TextStyle m243188e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1582333530);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1582333530, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.defaultLabelStyle (InputHelpersCheckout.kt:238)");
        }
        TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228480W(interfaceC3048a, C72522f.f292893b), C77496c.f315887a.m243177e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }

    @NotNull
    /* renamed from: f */
    public static final TextStyle m243189f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-472170272);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-472170272, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.floatedLabelStyle (InputHelpersCheckout.kt:233)");
        }
        TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228478U(interfaceC3048a, C72522f.f292893b), C77496c.f315887a.m243177e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }

    /* renamed from: g */
    public static final float m243190g(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48386j2;
        interfaceC3048a.mo12271u(2016450558);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2016450558, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputBorderWidth (InputHelpersCheckout.kt:73)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1196071112);
            fM48386j2 = C18518c.f60317a.m48402l2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(1196072712);
            fM48386j2 = C18518c.f60317a.m48394k2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1196074282);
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
    /* renamed from: h */
    public static final String m243191h(@NotNull String label, String str, @NotNull String textValue, String str2, String str3, boolean z14, String str4, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        interfaceC3048a.mo12271u(-956393754);
        String str5 = (i15 & 8) != 0 ? "" : str2;
        String str6 = (i15 & 16) != 0 ? null : str3;
        boolean z15 = (i15 & 32) != 0 ? false : z14;
        String str7 = (i15 & 64) != 0 ? "" : str4;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-956393754, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputContentDescription (InputHelpersCheckout.kt:186)");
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
    /* renamed from: i */
    public static final Pair<C81400d, String> m243192i(@NotNull String label, @NotNull String value, boolean z14, boolean z15, boolean z16, String str, boolean z17, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        TextStyle textStyleM243189f;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        interfaceC3048a.mo12271u(-829424956);
        if ((i15 & 8) != 0) {
            z15 = false;
        }
        if ((i15 & 16) != 0) {
            z16 = false;
        }
        if ((i15 & 32) != 0) {
            str = null;
        }
        if ((i15 & 64) != 0) {
            z17 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-829424956, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.labelText (InputHelpersCheckout.kt:155)");
        }
        boolean z18 = z14 && !z16;
        if (value.length() <= 0 && ((str == null || StringsKt.m130339n0(str)) && !z18)) {
            interfaceC3048a.mo12271u(141278833);
            textStyleM243189f = m243188e(interfaceC3048a, 0);
        } else {
            interfaceC3048a.mo12271u(141278033);
            textStyleM243189f = m243189f(interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        C81400d.a aVar = new C81400d.a(label);
        aVar.m257444c(textStyleM243189f.getSpanStyle(), 0, label.length());
        C81400d c81400dM257458q = aVar.m257458q();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(c81400dM257458q.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String());
        interfaceC3048a.mo12271u(141287774);
        if (z17) {
            sb4.append(", " + C71330i.m223057b(C18375R.string.valid, interfaceC3048a, 0));
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(141292183);
        if (z15) {
            sb4.append(", " + C71330i.m223057b(C18375R.string.required_content_description, interfaceC3048a, 0));
        }
        interfaceC3048a.mo12262r();
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Pair<C81400d, String> pair = new Pair<>(c81400dM257458q, string);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: j */
    public static final void m243193j(@NotNull InterfaceC77038w interfaceC77038w, boolean z14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (z14) {
            C77035t.m241647l(interfaceC77038w);
            String string = C37921a.m113651c(context, C18375R.string.read_only_textinput_role).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C77035t.m241664t0(interfaceC77038w, string);
        }
    }

    @NotNull
    /* renamed from: k */
    public static final BorderStroke m243194k(boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(932654083);
        boolean z18 = (i15 & 4) != 0 ? false : z16;
        boolean z19 = (i15 & 8) != 0 ? false : z17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(932654083, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.textFieldBorderStroke (InputHelpersCheckout.kt:54)");
        }
        BorderStroke borderStrokeM7183a = z18 ? C1962k.m7183a(C42759h.m134762p(0), Color.INSTANCE.m13137g()) : C1962k.m7183a(m243190g(z14, z15, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT), C77496c.f315887a.m243182j(z14, z15, z19, interfaceC3048a, (i14 & 14) | 3072 | (i14 & 112) | ((i14 >> 3) & 896), 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    @NotNull
    /* renamed from: l */
    public static final TextStyle m243195l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-912623273);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-912623273, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.valueTextStyle (InputHelpersCheckout.kt:43)");
        }
        TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228482Y(interfaceC3048a, C72522f.f292893b), C77496c.f315887a.m243181i(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, C33519j.INSTANCE.m99530f(), 0, 0L, null, null, null, 0, 0, null, 16744446, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257796c;
    }
}
