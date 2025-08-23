package kotlin;

import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3113f;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import f23.InterfaceC26302c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o03.EgdsNumberInputField;
import o03.EmailInput;
import o03.PasswordInput;
import o03.TextInput;
import o03.Validations;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import sb3.EnumC68191p;
import v13.InputModel;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TextInput.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a2\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a2\u0010\u000e\u001a\u00020\u0007*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a2\u0010\u0011\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a¦\u0001\u0010#\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010,\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, m122960d2 = {"Lo03/j0;", "Lf23/c;", "viewModel", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Ld2/r;", "imeAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/j0;Lf23/c;Landroidx/compose/foundation/text/v;ILandroidx/compose/runtime/a;II)V", "Lo03/x9;", "e", "(Lo03/x9;Lf23/c;Landroidx/compose/foundation/text/v;ILandroidx/compose/runtime/a;II)V", "Lo03/o0;", "b", "(Lo03/o0;Lf23/c;Landroidx/compose/foundation/text/v;ILandroidx/compose/runtime/a;II)V", "Lo03/v7;", "d", "(Lo03/v7;Lf23/c;Landroidx/compose/foundation/text/v;ILandroidx/compose/runtime/a;II)V", "", "elementID", "", "Lo03/ab;", "validations", "value", PillElement.JSON_PROPERTY_LABEL, "Lsb3/p;", "textInputType", "placeholder", "instructions", "Lkotlin/Function1;", "onChange", "", "disabled", "readOnly", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf23/c;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lsb3/p;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/foundation/text/v;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/Modifier;", "i", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "h", "(Ljava/lang/String;Lf23/c;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "g", "(Lsb3/p;Z)Z", "j", "(Lf23/c;Z)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.s */
/* loaded from: classes3.dex */
public final class C45967s {

    /* compiled from: TextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "newValue", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.s$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184735d;

        /* renamed from: e */
        public final /* synthetic */ String f184736e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f184737f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC26302c interfaceC26302c, String str, Function1<? super String, Unit> function1) {
            super(1);
            this.f184735d = interfaceC26302c;
            this.f184736e = str;
            this.f184737f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.f184735d.mo78150R2(this.f184736e, StringsKt.m130352t1(newValue).toString());
            Function1<String, Unit> function1 = this.f184737f;
            if (function1 != null) {
                function1.invoke(StringsKt.m130352t1(newValue).toString());
            }
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.s$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184738d;

        /* renamed from: e */
        public final /* synthetic */ String f184739e;

        /* renamed from: f */
        public final /* synthetic */ List<Validations> f184740f;

        /* renamed from: g */
        public final /* synthetic */ String f184741g;

        /* renamed from: h */
        public final /* synthetic */ String f184742h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68191p f184743i;

        /* renamed from: j */
        public final /* synthetic */ String f184744j;

        /* renamed from: k */
        public final /* synthetic */ String f184745k;

        /* renamed from: l */
        public final /* synthetic */ int f184746l;

        /* renamed from: m */
        public final /* synthetic */ C2644v f184747m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f184748n;

        /* renamed from: o */
        public final /* synthetic */ boolean f184749o;

        /* renamed from: p */
        public final /* synthetic */ boolean f184750p;

        /* renamed from: q */
        public final /* synthetic */ int f184751q;

        /* renamed from: r */
        public final /* synthetic */ int f184752r;

        /* renamed from: s */
        public final /* synthetic */ int f184753s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC26302c interfaceC26302c, String str, List<Validations> list, String str2, String str3, EnumC68191p enumC68191p, String str4, String str5, int i14, C2644v c2644v, Function1<? super String, Unit> function1, boolean z14, boolean z15, int i15, int i16, int i17) {
            super(2);
            this.f184738d = interfaceC26302c;
            this.f184739e = str;
            this.f184740f = list;
            this.f184741g = str2;
            this.f184742h = str3;
            this.f184743i = enumC68191p;
            this.f184744j = str4;
            this.f184745k = str5;
            this.f184746l = i14;
            this.f184747m = c2644v;
            this.f184748n = function1;
            this.f184749o = z14;
            this.f184750p = z15;
            this.f184751q = i15;
            this.f184752r = i16;
            this.f184753s = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45967s.m144809a(this.f184738d, this.f184739e, this.f184740f, this.f184741g, this.f184742h, this.f184743i, this.f184744j, this.f184745k, this.f184746l, this.f184747m, this.f184748n, this.f184749o, this.f184750p, interfaceC3048a, C53512x1.m167679a(this.f184751q | 1), C53512x1.m167679a(this.f184752r), this.f184753s);
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.s$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EmailInput f184754d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184755e;

        /* renamed from: f */
        public final /* synthetic */ C2644v f184756f;

        /* renamed from: g */
        public final /* synthetic */ int f184757g;

        /* renamed from: h */
        public final /* synthetic */ int f184758h;

        /* renamed from: i */
        public final /* synthetic */ int f184759i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(EmailInput emailInput, InterfaceC26302c interfaceC26302c, C2644v c2644v, int i14, int i15, int i16) {
            super(2);
            this.f184754d = emailInput;
            this.f184755e = interfaceC26302c;
            this.f184756f = c2644v;
            this.f184757g = i14;
            this.f184758h = i15;
            this.f184759i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45967s.m144810b(this.f184754d, this.f184755e, this.f184756f, this.f184757g, interfaceC3048a, C53512x1.m167679a(this.f184758h | 1), this.f184759i);
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.s$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsNumberInputField f184760d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184761e;

        /* renamed from: f */
        public final /* synthetic */ C2644v f184762f;

        /* renamed from: g */
        public final /* synthetic */ int f184763g;

        /* renamed from: h */
        public final /* synthetic */ int f184764h;

        /* renamed from: i */
        public final /* synthetic */ int f184765i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EgdsNumberInputField egdsNumberInputField, InterfaceC26302c interfaceC26302c, C2644v c2644v, int i14, int i15, int i16) {
            super(2);
            this.f184760d = egdsNumberInputField;
            this.f184761e = interfaceC26302c;
            this.f184762f = c2644v;
            this.f184763g = i14;
            this.f184764h = i15;
            this.f184765i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45967s.m144811c(this.f184760d, this.f184761e, this.f184762f, this.f184763g, interfaceC3048a, C53512x1.m167679a(this.f184764h | 1), this.f184765i);
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.s$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PasswordInput f184766d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184767e;

        /* renamed from: f */
        public final /* synthetic */ C2644v f184768f;

        /* renamed from: g */
        public final /* synthetic */ int f184769g;

        /* renamed from: h */
        public final /* synthetic */ int f184770h;

        /* renamed from: i */
        public final /* synthetic */ int f184771i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PasswordInput passwordInput, InterfaceC26302c interfaceC26302c, C2644v c2644v, int i14, int i15, int i16) {
            super(2);
            this.f184766d = passwordInput;
            this.f184767e = interfaceC26302c;
            this.f184768f = c2644v;
            this.f184769g = i14;
            this.f184770h = i15;
            this.f184771i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45967s.m144812d(this.f184766d, this.f184767e, this.f184768f, this.f184769g, interfaceC3048a, C53512x1.m167679a(this.f184770h | 1), this.f184771i);
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.s$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextInput f184772d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184773e;

        /* renamed from: f */
        public final /* synthetic */ C2644v f184774f;

        /* renamed from: g */
        public final /* synthetic */ int f184775g;

        /* renamed from: h */
        public final /* synthetic */ int f184776h;

        /* renamed from: i */
        public final /* synthetic */ int f184777i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(TextInput textInput, InterfaceC26302c interfaceC26302c, C2644v c2644v, int i14, int i15, int i16) {
            super(2);
            this.f184772d = textInput;
            this.f184773e = interfaceC26302c;
            this.f184774f = c2644v;
            this.f184775g = i14;
            this.f184776h = i15;
            this.f184777i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45967s.m144813e(this.f184772d, this.f184773e, this.f184774f, this.f184775g, interfaceC3048a, C53512x1.m167679a(this.f184776h | 1), this.f184777i);
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.s$g */
    public static final class g extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184778d;

        /* renamed from: e */
        public final /* synthetic */ String f184779e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC26302c interfaceC26302c, String str) {
            super(1);
            this.f184778d = interfaceC26302c;
            this.f184779e = str;
        }

        /* renamed from: a */
        public final void m144819a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                this.f184778d.mo78199t0(this.f184779e);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m144819a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.s$h */
    public static final class h extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f184780d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f184781e;

        /* compiled from: TextInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.eg.universal_login.ui.common.component.creation.TextInputKt$onRelocationEvent$1$1", m123675f = "TextInput.kt", m123676l = {162, 162}, m123677m = "invokeSuspend")
        /* renamed from: m13.s$h$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f184782d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f184783e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2306b interfaceC2306b, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f184783e = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f184783e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, null, r6, 1, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f184782d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r7)
                    goto L38
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.m122984b(r7)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r7)
                    r6.f184782d = r3
                    r4 = 300(0x12c, double:1.48E-321)
                    java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                    if (r7 != r0) goto L2c
                    goto L37
                L2c:
                    androidx.compose.foundation.relocation.b r7 = r6.f184783e
                    r6.f184782d = r2
                    r1 = 0
                    java.lang.Object r6 = androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, r1, r6, r3, r1)
                    if (r6 != r0) goto L38
                L37:
                    return r0
                L38:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C45967s.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b) {
            super(1);
            this.f184780d = interfaceC84103o0;
            this.f184781e = interfaceC2306b;
        }

        /* renamed from: a */
        public final void m144820a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C84086k.m264625d(this.f184780d, null, null, new a(this.f184781e, null), 3, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m144820a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m144809a(InterfaceC26302c interfaceC26302c, String str, List<Validations> list, String str2, String str3, EnumC68191p enumC68191p, String str4, String str5, int i14, C2644v c2644v, Function1<? super String, Unit> function1, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        String str6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1073623658);
        EnumC68191p enumC68191p2 = (i17 & 32) != 0 ? EnumC68191p.f272817e : enumC68191p;
        String str7 = (i17 & 64) != 0 ? null : str4;
        String str8 = (i17 & 128) != 0 ? null : str5;
        int iM62152a = (i17 & 256) != 0 ? C21173r.INSTANCE.m62152a() : i14;
        C2644v c2644vM10427a = (i17 & 512) != 0 ? C2644v.INSTANCE.m10427a() : c2644v;
        Function1<? super String, Unit> function12 = (i17 & 1024) != 0 ? null : function1;
        boolean z16 = (i17 & 2048) != 0 ? false : z14;
        boolean z17 = (i17 & 4096) != 0 ? false : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1073623658, i15, i16, "com.eg.universal_login.ui.common.component.creation.EGDSTextInputUL (TextInput.kt:122)");
        }
        interfaceC26302c.mo78174c2(str, str2, list);
        InputModel inputModelMo78157W = interfaceC26302c.mo78157W(str);
        String value = inputModelMo78157W != null ? inputModelMo78157W.getValue() : null;
        String str9 = value == null ? "" : value;
        interfaceC3048aMo12172C.mo12197N(1629507838);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str9);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            InputModel inputModelMo78157W2 = interfaceC26302c.mo78157W(str);
            String value2 = inputModelMo78157W2 != null ? inputModelMo78157W2.getValue() : null;
            if (value2 == null) {
                value2 = "";
            }
            str6 = null;
            objMo12199O = C53513x2.m167685f(value2, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        } else {
            str6 = null;
        }
        interfaceC3048aMo12172C.mo12221Z();
        String str10 = (String) ((InterfaceC53449i1) objMo12199O).getValue();
        boolean z18 = m144815g(enumC68191p2, z17) || m144818j(interfaceC26302c, z16);
        InputModel inputModelMo78157W3 = interfaceC26302c.mo78157W(str);
        String strM241883e = inputModelMo78157W3 != null ? inputModelMo78157W3.m241883e() : str6;
        int i18 = i15 >> 3;
        int i19 = i15 >> 18;
        EnumC68191p enumC68191p3 = enumC68191p2;
        boolean z19 = z17;
        C75356c.m236281d(str3, m144816h(str, interfaceC26302c, interfaceC3048aMo12172C, (i18 & 14) | ((i15 << 3) & 112)), enumC68191p3, str10, str7, strM241883e == null ? "" : strM241883e, str8, null, null, z18, false, z19, iM62152a, c2644vM10427a, null, null, null, new a(interfaceC26302c, str, function12), interfaceC3048aMo12172C, ((i15 >> 9) & 896) | ((i15 >> 12) & 14) | ((i15 >> 6) & 57344) | (i18 & 3670016), ((i16 >> 3) & 112) | (i19 & 896) | (i19 & 7168), 116096);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(interfaceC26302c, str, list, str2, str3, enumC68191p3, str7, str8, iM62152a, c2644vM10427a, function12, z16, z19, i15, i16, i17));
        }
    }

    /* renamed from: b */
    public static final void m144810b(@NotNull EmailInput ToEGDSEmailInput, @NotNull InterfaceC26302c viewModel, C2644v c2644v, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ToEGDSEmailInput, "$this$ToEGDSEmailInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(324804555);
        C2644v c2644vM10427a = (i16 & 2) != 0 ? C2644v.INSTANCE.m10427a() : c2644v;
        int iM62152a = (i16 & 4) != 0 ? C21173r.INSTANCE.m62152a() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(324804555, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSEmailInput (TextInput.kt:70)");
        }
        EnumC68191p enumC68191p = EnumC68191p.f272826n;
        String egdsElementId = ToEGDSEmailInput.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String str = egdsElementId;
        String value = ToEGDSEmailInput.getValue();
        String stringLabel = ToEGDSEmailInput.getStringLabel();
        String placeholder = ToEGDSEmailInput.getPlaceholder();
        String instructions = ToEGDSEmailInput.getInstructions();
        List<EmailInput.Validation> listM176700g = ToEGDSEmailInput.m176700g();
        if (listM176700g != null) {
            List<EmailInput.Validation> list = listM176700g;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EmailInput.Validation) it.next()).getValidations());
            }
        } else {
            arrayList = null;
        }
        m144809a(viewModel, str, arrayList, value, stringLabel, enumC68191p, placeholder, instructions, iM62152a, c2644vM10427a, null, ToEGDSEmailInput.getReadOnly(), ToEGDSEmailInput.getReadOnly(), interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 197120 | ((i15 << 15) & 234881024) | ((i15 << 21) & 1879048192), 0, 1024);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(ToEGDSEmailInput, viewModel, c2644vM10427a, iM62152a, i15, i16));
        }
    }

    /* renamed from: c */
    public static final void m144811c(@NotNull EgdsNumberInputField ToEGDSNumberInput, @NotNull InterfaceC26302c viewModel, C2644v c2644v, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ToEGDSNumberInput, "$this$ToEGDSNumberInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1849489608);
        C2644v c2644vM10427a = (i16 & 2) != 0 ? C2644v.INSTANCE.m10427a() : c2644v;
        int iM62152a = (i16 & 4) != 0 ? C21173r.INSTANCE.m62152a() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1849489608, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSNumberInput (TextInput.kt:30)");
        }
        EnumC68191p enumC68191p = EnumC68191p.f272823k;
        String egdsElementId = ToEGDSNumberInput.getEgdsElementId();
        String str = egdsElementId == null ? "" : egdsElementId;
        String value = ToEGDSNumberInput.getValue();
        String stringLabelNullable = ToEGDSNumberInput.getStringLabelNullable();
        String str2 = stringLabelNullable == null ? "" : stringLabelNullable;
        String placeholder = ToEGDSNumberInput.getPlaceholder();
        String instructions = ToEGDSNumberInput.getInstructions();
        List<EgdsNumberInputField.Validation> listM176523j = ToEGDSNumberInput.m176523j();
        if (listM176523j != null) {
            List<EgdsNumberInputField.Validation> list = listM176523j;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EgdsNumberInputField.Validation) it.next()).getValidations());
            }
        } else {
            arrayList = null;
        }
        m144809a(viewModel, str, arrayList, value, str2, enumC68191p, placeholder, instructions, iM62152a, c2644vM10427a, null, false, false, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 197120 | ((i15 << 15) & 234881024) | ((i15 << 21) & 1879048192), 0, 7168);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(ToEGDSNumberInput, viewModel, c2644vM10427a, iM62152a, i15, i16));
        }
    }

    /* renamed from: d */
    public static final void m144812d(@NotNull PasswordInput ToEGDSPasswordInput, @NotNull InterfaceC26302c viewModel, C2644v c2644v, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ToEGDSPasswordInput, "$this$ToEGDSPasswordInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1013514527);
        C2644v c2644vM10427a = (i16 & 2) != 0 ? C2644v.INSTANCE.m10427a() : c2644v;
        int iM62152a = (i16 & 4) != 0 ? C21173r.INSTANCE.m62152a() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1013514527, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSPasswordInput (TextInput.kt:92)");
        }
        EnumC68191p enumC68191p = EnumC68191p.f272820h;
        String egdsElementId = ToEGDSPasswordInput.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String str = egdsElementId;
        String value = ToEGDSPasswordInput.getValue();
        String stringLabel = ToEGDSPasswordInput.getStringLabel();
        String placeholder = ToEGDSPasswordInput.getPlaceholder();
        String instructions = ToEGDSPasswordInput.getInstructions();
        List<PasswordInput.Validation> listM177003g = ToEGDSPasswordInput.m177003g();
        if (listM177003g != null) {
            List<PasswordInput.Validation> list = listM177003g;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PasswordInput.Validation) it.next()).getValidations());
            }
        } else {
            arrayList = null;
        }
        m144809a(viewModel, str, arrayList, value, stringLabel, enumC68191p, placeholder, instructions, iM62152a, c2644vM10427a, null, false, false, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 197120 | ((i15 << 15) & 234881024) | ((i15 << 21) & 1879048192), 0, 7168);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(ToEGDSPasswordInput, viewModel, c2644vM10427a, iM62152a, i15, i16));
        }
    }

    /* renamed from: e */
    public static final void m144813e(@NotNull TextInput ToEGDSStandardInput, @NotNull InterfaceC26302c viewModel, C2644v c2644v, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ToEGDSStandardInput, "$this$ToEGDSStandardInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1502918549);
        C2644v c2644vM10427a = (i16 & 2) != 0 ? C2644v.INSTANCE.m10427a() : c2644v;
        int iM62152a = (i16 & 4) != 0 ? C21173r.INSTANCE.m62152a() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1502918549, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSStandardInput (TextInput.kt:50)");
        }
        EnumC68191p enumC68191p = EnumC68191p.f272817e;
        String egdsElementId = ToEGDSStandardInput.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String str = egdsElementId;
        String value = ToEGDSStandardInput.getValue();
        String stringLabel = ToEGDSStandardInput.getStringLabel();
        String placeholder = ToEGDSStandardInput.getPlaceholder();
        String instructions = ToEGDSStandardInput.getInstructions();
        List<TextInput.Validation> listM177105f = ToEGDSStandardInput.m177105f();
        if (listM177105f != null) {
            List<TextInput.Validation> list = listM177105f;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TextInput.Validation) it.next()).getValidations());
            }
        } else {
            arrayList = null;
        }
        m144809a(viewModel, str, arrayList, value, stringLabel, enumC68191p, placeholder, instructions, iM62152a, c2644vM10427a, null, false, false, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 197120 | ((i15 << 15) & 234881024) | ((i15 << 21) & 1879048192), 0, 7168);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(ToEGDSStandardInput, viewModel, c2644vM10427a, iM62152a, i15, i16));
        }
    }

    /* renamed from: g */
    public static final boolean m144815g(EnumC68191p enumC68191p, boolean z14) {
        return enumC68191p == EnumC68191p.f272826n && z14;
    }

    /* renamed from: h */
    public static final Modifier m144816h(String str, InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1651558777);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1651558777, i14, -1, "com.eg.universal_login.ui.common.component.creation.onFocusEvent (TextInput.kt:166)");
        }
        Modifier modifierM12971a = C3113f.m12971a(m144817i(interfaceC3048a, 0), new g(interfaceC26302c, str));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return modifierM12971a;
    }

    @NotNull
    /* renamed from: i */
    public static final Modifier m144817i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1127936166);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1127936166, i14, -1, "com.eg.universal_login.ui.common.component.creation.onRelocationEvent (TextInput.kt:155)");
        }
        interfaceC3048a.mo12197N(-1793090641);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C2308d.m8649a();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O;
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12197N(773894976);
        interfaceC3048a.mo12197N(-492369756);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12221Z();
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        interfaceC3048a.mo12221Z();
        Modifier modifierM12971a = C3113f.m12971a(C2308d.m8650b(Modifier.INSTANCE, interfaceC2306b), new h(coroutineScope, interfaceC2306b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return modifierM12971a;
    }

    /* renamed from: j */
    public static final boolean m144818j(InterfaceC26302c interfaceC26302c, boolean z14) {
        return (interfaceC26302c.getPageState().m241891c().getValue().booleanValue() || z14) ? false : true;
    }
}
