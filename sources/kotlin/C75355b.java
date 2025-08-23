package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.C2370c;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mb3.C46596b;
import nb3.C53929e;
import ob3.C57260b;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p166d2.InterfaceC21142b1;
import p166d2.TextFieldValue;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import rc3.InterfaceC64044a;
import sb3.EGDSTextAreaValidation;
import sb3.EGDSTextAreaViewModel;

/* compiled from: EGDSTextArea.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \u001aU\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a£\u0001\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a©\u0001\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u009f\u0001\u0010(\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b(\u0010)\u001a\u0097\u0001\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b+\u0010,\u001aM\u0010/\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-H\u0003¢\u0006\u0004\b/\u00100\u001aE\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060-H\u0003¢\u0006\u0004\b3\u00104\u001a!\u00107\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b7\u00108\u001a#\u0010:\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u00109\u001a\u00020\u0016H\u0003¢\u0006\u0004\b:\u0010;\u001a+\u0010=\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00162\u0006\u00109\u001a\u00020\u0016H\u0003¢\u0006\u0004\b=\u0010>\u001a+\u0010@\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010?\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0005H\u0003¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010D\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\bH\u0003¢\u0006\u0004\bD\u0010E\u001a!\u0010H\u001a\u00020\u00052\b\b\u0001\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u0016H\u0003¢\u0006\u0004\bH\u0010I\u001a\u001b\u0010J\u001a\u00020\b*\u00020\u00132\u0006\u0010?\u001a\u00020\u0016H\u0002¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010L\u001a\u00020\b*\u00020\u00132\u0006\u0010?\u001a\u00020\u0016H\u0002¢\u0006\u0004\bL\u0010K¨\u0006M²\u0006\f\u0010#\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lsb3/o;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onValueChange", "", "enabled", "readOnly", "Lrc3/a;", "type", "d", "(Lsb3/o;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZZLrc3/a;Landroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "value", "placeholder", "errorMessage", "Lsb3/n;", "validation", "required", "", "maxRows", "minRows", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/n;ZZZLjava/lang/Integer;ILrc3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Ld2/q0;", "textFieldValue", "Ld2/b1;", "visualTransformation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ld2/q0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lsb3/n;ZZZLjava/lang/Integer;ILrc3/a;Ld2/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "counterText", "resolvedError", "focused", "La0/l;", "source", "chatType", "minLines", "h", "(Ld2/q0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZZZZLa0/l;Ld2/b1;ZILsb3/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "textValue", "i", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZZZZLa0/l;ZILsb3/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "innerTextField", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "isFocused", "content", "g", "(ZZZLjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "resolvedErrorMessage", "rightCounterText", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "textLengthCount", "w", "(Lsb3/n;ILandroidx/compose/runtime/a;I)Ljava/lang/String;", "maxChars", "u", "(Ljava/lang/String;Ljava/lang/Integer;ILandroidx/compose/runtime/a;II)Ljava/lang/String;", "textLength", Defaults.ABLY_VERSION_PARAM, "(Lsb3/n;ILjava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "isError", "k", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "messageResId", "diff", "t", "(IILandroidx/compose/runtime/a;I)Ljava/lang/String;", "y", "(Lsb3/n;I)Z", "x", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.b */
/* loaded from: classes7.dex */
public final class C75355b {

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f304438d = new a();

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

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final b f304439d = new b();

        public b() {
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
            C77035t.m241666u0(semantics, "EGDSTextAreaError");
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304440d;

        /* renamed from: e */
        public final /* synthetic */ String f304441e;

        /* renamed from: f */
        public final /* synthetic */ int f304442f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, int i14) {
            super(2);
            this.f304440d = str;
            this.f304441e = str2;
            this.f304442f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75355b.m236222a(this.f304440d, this.f304441e, interfaceC3048a, C53512x1.m167679a(this.f304442f | 1));
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304443d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f304444e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304445f;

        /* renamed from: g */
        public final /* synthetic */ String f304446g;

        /* renamed from: h */
        public final /* synthetic */ String f304447h;

        /* renamed from: i */
        public final /* synthetic */ EGDSTextAreaValidation f304448i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304449j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304450k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304451l;

        /* renamed from: m */
        public final /* synthetic */ Integer f304452m;

        /* renamed from: n */
        public final /* synthetic */ int f304453n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC64044a f304454o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC21142b1 f304455p;

        /* renamed from: q */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304456q;

        /* renamed from: r */
        public final /* synthetic */ int f304457r;

        /* renamed from: s */
        public final /* synthetic */ int f304458s;

        /* renamed from: t */
        public final /* synthetic */ int f304459t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, TextFieldValue textFieldValue, Modifier modifier, String str2, String str3, EGDSTextAreaValidation eGDSTextAreaValidation, boolean z14, boolean z15, boolean z16, Integer num, int i14, InterfaceC64044a interfaceC64044a, InterfaceC21142b1 interfaceC21142b1, Function1<? super TextFieldValue, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f304443d = str;
            this.f304444e = textFieldValue;
            this.f304445f = modifier;
            this.f304446g = str2;
            this.f304447h = str3;
            this.f304448i = eGDSTextAreaValidation;
            this.f304449j = z14;
            this.f304450k = z15;
            this.f304451l = z16;
            this.f304452m = num;
            this.f304453n = i14;
            this.f304454o = interfaceC64044a;
            this.f304455p = interfaceC21142b1;
            this.f304456q = function1;
            this.f304457r = i15;
            this.f304458s = i16;
            this.f304459t = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C75355b.m236224c(this.f304443d, this.f304444e, this.f304445f, this.f304446g, this.f304447h, this.f304448i, this.f304449j, this.f304450k, this.f304451l, this.f304452m, this.f304453n, this.f304454o, this.f304455p, this.f304456q, interfaceC3048a, C53512x1.m167679a(this.f304457r | 1), C53512x1.m167679a(this.f304458s), this.f304459t);
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$e */
    public static final class e extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final e f304460d = new e();

        public e() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTextAreaViewModel f304461d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304462e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f304463f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304464g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304465h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC64044a f304466i;

        /* renamed from: j */
        public final /* synthetic */ int f304467j;

        /* renamed from: k */
        public final /* synthetic */ int f304468k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(EGDSTextAreaViewModel eGDSTextAreaViewModel, Modifier modifier, Function1<? super String, Unit> function1, boolean z14, boolean z15, InterfaceC64044a interfaceC64044a, int i14, int i15) {
            super(2);
            this.f304461d = eGDSTextAreaViewModel;
            this.f304462e = modifier;
            this.f304463f = function1;
            this.f304464g = z14;
            this.f304465h = z15;
            this.f304466i = interfaceC64044a;
            this.f304467j = i14;
            this.f304468k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75355b.m236225d(this.f304461d, this.f304462e, this.f304463f, this.f304464g, this.f304465h, this.f304466i, interfaceC3048a, C53512x1.m167679a(this.f304467j | 1), this.f304468k);
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$g */
    public static final class g extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final g f304469d = new g();

        public g() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304470d;

        /* renamed from: e */
        public final /* synthetic */ String f304471e;

        /* renamed from: f */
        public final /* synthetic */ String f304472f;

        /* renamed from: g */
        public final /* synthetic */ String f304473g;

        /* renamed from: h */
        public final /* synthetic */ Integer f304474h;

        /* renamed from: i */
        public final /* synthetic */ String f304475i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304476j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304477k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304478l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC0016l f304479m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304480n;

        /* renamed from: o */
        public final /* synthetic */ int f304481o;

        /* renamed from: p */
        public final /* synthetic */ EGDSTextAreaValidation f304482p;

        /* renamed from: q */
        public final /* synthetic */ Function1<String, Unit> f304483q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f304484r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, String str2, String str3, String str4, Integer num, String str5, boolean z14, boolean z15, boolean z16, InterfaceC0016l interfaceC0016l, boolean z17, int i14, EGDSTextAreaValidation eGDSTextAreaValidation, Function1<? super String, Unit> function1, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(2);
            this.f304470d = str;
            this.f304471e = str2;
            this.f304472f = str3;
            this.f304473g = str4;
            this.f304474h = num;
            this.f304475i = str5;
            this.f304476j = z14;
            this.f304477k = z15;
            this.f304478l = z16;
            this.f304479m = interfaceC0016l;
            this.f304480n = z17;
            this.f304481o = i14;
            this.f304482p = eGDSTextAreaValidation;
            this.f304483q = function1;
            this.f304484r = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1464858180, i14, -1, "com.expediagroup.egds.components.core.composables.input.EGDSTextArea.<anonymous>.<anonymous> (EGDSTextArea.kt:207)");
            }
            String str = this.f304470d;
            String str2 = str == null ? "" : str;
            String str3 = this.f304471e;
            C75355b.m236230i(this.f304472f, str2, this.f304473g, this.f304474h, str3 == null ? "" : str3, this.f304475i, this.f304476j, this.f304477k, C75355b.m236226e(this.f304484r), this.f304478l, this.f304479m, this.f304480n, this.f304481o, this.f304482p, this.f304483q, interfaceC3048a, 0, 4102);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304485d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304486e;

        /* renamed from: f */
        public final /* synthetic */ String f304487f;

        /* renamed from: g */
        public final /* synthetic */ String f304488g;

        /* renamed from: h */
        public final /* synthetic */ String f304489h;

        /* renamed from: i */
        public final /* synthetic */ EGDSTextAreaValidation f304490i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304491j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304492k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304493l;

        /* renamed from: m */
        public final /* synthetic */ Integer f304494m;

        /* renamed from: n */
        public final /* synthetic */ int f304495n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC64044a f304496o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f304497p;

        /* renamed from: q */
        public final /* synthetic */ int f304498q;

        /* renamed from: r */
        public final /* synthetic */ int f304499r;

        /* renamed from: s */
        public final /* synthetic */ int f304500s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, Modifier modifier, String str2, String str3, String str4, EGDSTextAreaValidation eGDSTextAreaValidation, boolean z14, boolean z15, boolean z16, Integer num, int i14, InterfaceC64044a interfaceC64044a, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f304485d = str;
            this.f304486e = modifier;
            this.f304487f = str2;
            this.f304488g = str3;
            this.f304489h = str4;
            this.f304490i = eGDSTextAreaValidation;
            this.f304491j = z14;
            this.f304492k = z15;
            this.f304493l = z16;
            this.f304494m = num;
            this.f304495n = i14;
            this.f304496o = interfaceC64044a;
            this.f304497p = function1;
            this.f304498q = i15;
            this.f304499r = i16;
            this.f304500s = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75355b.m236223b(this.f304485d, this.f304486e, this.f304487f, this.f304488g, this.f304489h, this.f304490i, this.f304491j, this.f304492k, this.f304493l, this.f304494m, this.f304495n, this.f304496o, this.f304497p, interfaceC3048a, C53512x1.m167679a(this.f304498q | 1), C53512x1.m167679a(this.f304499r), this.f304500s);
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$j */
    public static final class j extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public static final j f304501d = new j();

        public j() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304502d;

        /* renamed from: e */
        public final /* synthetic */ String f304503e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f304504f;

        /* renamed from: g */
        public final /* synthetic */ String f304505g;

        /* renamed from: h */
        public final /* synthetic */ Integer f304506h;

        /* renamed from: i */
        public final /* synthetic */ String f304507i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304508j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304509k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304510l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC0016l f304511m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC21142b1 f304512n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304513o;

        /* renamed from: p */
        public final /* synthetic */ int f304514p;

        /* renamed from: q */
        public final /* synthetic */ EGDSTextAreaValidation f304515q;

        /* renamed from: r */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304516r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f304517s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(String str, String str2, TextFieldValue textFieldValue, String str3, Integer num, String str4, boolean z14, boolean z15, boolean z16, InterfaceC0016l interfaceC0016l, InterfaceC21142b1 interfaceC21142b1, boolean z17, int i14, EGDSTextAreaValidation eGDSTextAreaValidation, Function1<? super TextFieldValue, Unit> function1, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(2);
            this.f304502d = str;
            this.f304503e = str2;
            this.f304504f = textFieldValue;
            this.f304505g = str3;
            this.f304506h = num;
            this.f304507i = str4;
            this.f304508j = z14;
            this.f304509k = z15;
            this.f304510l = z16;
            this.f304511m = interfaceC0016l;
            this.f304512n = interfaceC21142b1;
            this.f304513o = z17;
            this.f304514p = i14;
            this.f304515q = eGDSTextAreaValidation;
            this.f304516r = function1;
            this.f304517s = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1145271260, i14, -1, "com.expediagroup.egds.components.core.composables.input.EGDSTextArea.<anonymous>.<anonymous> (EGDSTextArea.kt:287)");
            }
            String str = this.f304502d;
            String str2 = str == null ? "" : str;
            String str3 = this.f304503e;
            C75355b.m236229h(this.f304504f, str2, this.f304505g, this.f304506h, str3 == null ? "" : str3, this.f304507i, this.f304508j, this.f304509k, C75355b.m236227f(this.f304517s), this.f304510l, this.f304511m, this.f304512n, this.f304513o, this.f304514p, this.f304515q, this.f304516r, interfaceC3048a, 0, 32774);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final l f304518d = new l();

        public l() {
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
            C77035t.m241666u0(semantics, "EGDSTextAreaContainer");
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304519d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f304519d = function2;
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
                C3049b.m12472S(1052694305, i14, -1, "com.expediagroup.egds.components.core.composables.input.TextAreaContainer.<anonymous> (EGDSTextArea.kt:502)");
            }
            this.f304519d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304520d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304521e;

        /* renamed from: f */
        public final /* synthetic */ boolean f304522f;

        /* renamed from: g */
        public final /* synthetic */ String f304523g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304524h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304525i;

        /* renamed from: j */
        public final /* synthetic */ int f304526j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(boolean z14, boolean z15, boolean z16, String str, boolean z17, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f304520d = z14;
            this.f304521e = z15;
            this.f304522f = z16;
            this.f304523g = str;
            this.f304524h = z17;
            this.f304525i = function2;
            this.f304526j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75355b.m236228g(this.f304520d, this.f304521e, this.f304522f, this.f304523g, this.f304524h, this.f304525i, interfaceC3048a, C53512x1.m167679a(this.f304526j | 1));
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f304527d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304528e;

        /* renamed from: f */
        public final /* synthetic */ Context f304529f;

        /* renamed from: g */
        public final /* synthetic */ String f304530g;

        /* renamed from: h */
        public final /* synthetic */ String f304531h;

        /* renamed from: i */
        public final /* synthetic */ String f304532i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(TextFieldValue textFieldValue, boolean z14, Context context, String str, String str2, String str3) {
            super(1);
            this.f304527d = textFieldValue;
            this.f304528e = z14;
            this.f304529f = context;
            this.f304530g = str;
            this.f304531h = str2;
            this.f304532i = str3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextAreaField");
            C53929e.f216213a.m168950c(semantics, this.f304527d.m62133h());
            C75359f.m236363k(semantics, this.f304528e, this.f304529f);
            if (this.f304530g.length() > 0) {
                C77035t.m241653o(semantics, this.f304530g);
            }
            if (this.f304531h.length() > 0) {
                C77035t.m241632d0(semantics, this.f304532i);
            }
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$p, reason: from Kotlin metadata */
    public static final class Function0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304533d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f304534e;

        /* renamed from: f */
        public final /* synthetic */ String f304535f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304536g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304537h;

        /* renamed from: i */
        public final /* synthetic */ boolean f304538i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(String str, TextFieldValue textFieldValue, String str2, boolean z14, boolean z15, boolean z16) {
            super(3);
            this.f304533d = str;
            this.f304534e = textFieldValue;
            this.f304535f = str2;
            this.f304536g = z14;
            this.f304537h = z15;
            this.f304538i = z16;
        }

        /* renamed from: a */
        public final void m236247a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 14) == 0) {
                i15 = (interfaceC3048a.mo12203Q(innerTextField) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-760329022, i15, -1, "com.expediagroup.egds.components.core.composables.input.TextAreaField.<anonymous> (EGDSTextArea.kt:347)");
            }
            C75355b.m236231j(this.f304533d, this.f304534e.m62133h(), this.f304535f, this.f304536g, this.f304537h, this.f304538i, innerTextField, interfaceC3048a, (i15 << 18) & 3670016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m236247a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f304539d;

        /* renamed from: e */
        public final /* synthetic */ String f304540e;

        /* renamed from: f */
        public final /* synthetic */ String f304541f;

        /* renamed from: g */
        public final /* synthetic */ Integer f304542g;

        /* renamed from: h */
        public final /* synthetic */ String f304543h;

        /* renamed from: i */
        public final /* synthetic */ String f304544i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304545j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304546k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304547l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304548m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC0016l f304549n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC21142b1 f304550o;

        /* renamed from: p */
        public final /* synthetic */ boolean f304551p;

        /* renamed from: q */
        public final /* synthetic */ int f304552q;

        /* renamed from: r */
        public final /* synthetic */ EGDSTextAreaValidation f304553r;

        /* renamed from: s */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304554s;

        /* renamed from: t */
        public final /* synthetic */ int f304555t;

        /* renamed from: u */
        public final /* synthetic */ int f304556u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(TextFieldValue textFieldValue, String str, String str2, Integer num, String str3, String str4, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, InterfaceC21142b1 interfaceC21142b1, boolean z18, int i14, EGDSTextAreaValidation eGDSTextAreaValidation, Function1<? super TextFieldValue, Unit> function1, int i15, int i16) {
            super(2);
            this.f304539d = textFieldValue;
            this.f304540e = str;
            this.f304541f = str2;
            this.f304542g = num;
            this.f304543h = str3;
            this.f304544i = str4;
            this.f304545j = z14;
            this.f304546k = z15;
            this.f304547l = z16;
            this.f304548m = z17;
            this.f304549n = interfaceC0016l;
            this.f304550o = interfaceC21142b1;
            this.f304551p = z18;
            this.f304552q = i14;
            this.f304553r = eGDSTextAreaValidation;
            this.f304554s = function1;
            this.f304555t = i15;
            this.f304556u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C75355b.m236229h(this.f304539d, this.f304540e, this.f304541f, this.f304542g, this.f304543h, this.f304544i, this.f304545j, this.f304546k, this.f304547l, this.f304548m, this.f304549n, this.f304550o, this.f304551p, this.f304552q, this.f304553r, this.f304554s, interfaceC3048a, C53512x1.m167679a(this.f304555t | 1), C53512x1.m167679a(this.f304556u));
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$r */
    public static final class r extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304557d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304558e;

        /* renamed from: f */
        public final /* synthetic */ Context f304559f;

        /* renamed from: g */
        public final /* synthetic */ String f304560g;

        /* renamed from: h */
        public final /* synthetic */ String f304561h;

        /* renamed from: i */
        public final /* synthetic */ String f304562i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, boolean z14, Context context, String str2, String str3, String str4) {
            super(1);
            this.f304557d = str;
            this.f304558e = z14;
            this.f304559f = context;
            this.f304560g = str2;
            this.f304561h = str3;
            this.f304562i = str4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextAreaField");
            C53929e.f216213a.m168950c(semantics, this.f304557d);
            C75359f.m236363k(semantics, this.f304558e, this.f304559f);
            if (this.f304560g.length() > 0) {
                C77035t.m241653o(semantics, this.f304560g);
            }
            if (this.f304561h.length() > 0) {
                C77035t.m241632d0(semantics, this.f304562i);
            }
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$s, reason: from Kotlin metadata and case insensitive filesystem */
    public static final class C90453s extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304563d;

        /* renamed from: e */
        public final /* synthetic */ String f304564e;

        /* renamed from: f */
        public final /* synthetic */ String f304565f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304566g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304567h;

        /* renamed from: i */
        public final /* synthetic */ boolean f304568i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C90453s(String str, String str2, String str3, boolean z14, boolean z15, boolean z16) {
            super(3);
            this.f304563d = str;
            this.f304564e = str2;
            this.f304565f = str3;
            this.f304566g = z14;
            this.f304567h = z15;
            this.f304568i = z16;
        }

        /* renamed from: a */
        public final void m236248a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 14) == 0) {
                i15 = (interfaceC3048a.mo12203Q(innerTextField) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-447777820, i15, -1, "com.expediagroup.egds.components.core.composables.input.TextAreaField.<anonymous> (EGDSTextArea.kt:407)");
            }
            C75355b.m236231j(this.f304563d, this.f304564e, this.f304565f, this.f304566g, this.f304567h, this.f304568i, innerTextField, interfaceC3048a, (i15 << 18) & 3670016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m236248a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304569d;

        /* renamed from: e */
        public final /* synthetic */ String f304570e;

        /* renamed from: f */
        public final /* synthetic */ String f304571f;

        /* renamed from: g */
        public final /* synthetic */ Integer f304572g;

        /* renamed from: h */
        public final /* synthetic */ String f304573h;

        /* renamed from: i */
        public final /* synthetic */ String f304574i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304575j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304576k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304577l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304578m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC0016l f304579n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304580o;

        /* renamed from: p */
        public final /* synthetic */ int f304581p;

        /* renamed from: q */
        public final /* synthetic */ EGDSTextAreaValidation f304582q;

        /* renamed from: r */
        public final /* synthetic */ Function1<String, Unit> f304583r;

        /* renamed from: s */
        public final /* synthetic */ int f304584s;

        /* renamed from: t */
        public final /* synthetic */ int f304585t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(String str, String str2, String str3, Integer num, String str4, String str5, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, int i14, EGDSTextAreaValidation eGDSTextAreaValidation, Function1<? super String, Unit> function1, int i15, int i16) {
            super(2);
            this.f304569d = str;
            this.f304570e = str2;
            this.f304571f = str3;
            this.f304572g = num;
            this.f304573h = str4;
            this.f304574i = str5;
            this.f304575j = z14;
            this.f304576k = z15;
            this.f304577l = z16;
            this.f304578m = z17;
            this.f304579n = interfaceC0016l;
            this.f304580o = z18;
            this.f304581p = i14;
            this.f304582q = eGDSTextAreaValidation;
            this.f304583r = function1;
            this.f304584s = i15;
            this.f304585t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C75355b.m236230i(this.f304569d, this.f304570e, this.f304571f, this.f304572g, this.f304573h, this.f304574i, this.f304575j, this.f304576k, this.f304577l, this.f304578m, this.f304579n, this.f304580o, this.f304581p, this.f304582q, this.f304583r, interfaceC3048a, C53512x1.m167679a(this.f304584s | 1), C53512x1.m167679a(this.f304585t));
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304586d;

        /* renamed from: e */
        public final /* synthetic */ String f304587e;

        /* renamed from: f */
        public final /* synthetic */ String f304588f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304589g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304590h;

        /* renamed from: i */
        public final /* synthetic */ boolean f304591i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304592j;

        /* renamed from: k */
        public final /* synthetic */ int f304593k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(String str, String str2, String str3, boolean z14, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f304586d = str;
            this.f304587e = str2;
            this.f304588f = str3;
            this.f304589g = z14;
            this.f304590h = z15;
            this.f304591i = z16;
            this.f304592j = function2;
            this.f304593k = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75355b.m236231j(this.f304586d, this.f304587e, this.f304588f, this.f304589g, this.f304590h, this.f304591i, this.f304592j, interfaceC3048a, C53512x1.m167679a(this.f304593k | 1));
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.b$v */
    public static final class v extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final v f304594d = new v();

        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTextAreaCounter");
        }
    }

    /* compiled from: EGDSTextArea.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.b$w */
    public static final class w extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304595d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304596e;

        /* renamed from: f */
        public final /* synthetic */ int f304597f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(String str, boolean z14, int i14) {
            super(2);
            this.f304595d = str;
            this.f304596e = z14;
            this.f304597f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75355b.m236232k(this.f304595d, this.f304596e, interfaceC3048a, C53512x1.m167679a(this.f304597f | 1));
        }
    }

    /* renamed from: a */
    public static final void m236222a(String str, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1005536085);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1005536085, i15, -1, "com.expediagroup.egds.components.core.composables.input.BottomValidationRow (EGDSTextArea.kt:511)");
            }
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM241498f = C77028m.m241498f(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48370h2(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), false, a.f304438d, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            boolean z14 = str.length() > 0;
            interfaceC3048aMo12172C.mo12271u(983372985);
            if (z14) {
                C75359f.m236354b(str, C77028m.m241498f(companion, false, b.f304439d, 1, null), interfaceC3048aMo12172C, i15 & 14, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(983383441);
            if (str2 != null) {
                m236232k(str2, z14, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(str, str2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236223b(@org.jetbrains.annotations.NotNull java.lang.String r33, androidx.compose.p019ui.Modifier r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, sb3.EGDSTextAreaValidation r38, boolean r39, boolean r40, boolean r41, java.lang.Integer r42, int r43, rc3.InterfaceC64044a r44, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75355b.m236223b(java.lang.String, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, sb3.n, boolean, boolean, boolean, java.lang.Integer, int, rc3.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236224c(@org.jetbrains.annotations.NotNull java.lang.String r34, @org.jetbrains.annotations.NotNull p166d2.TextFieldValue r35, androidx.compose.p019ui.Modifier r36, java.lang.String r37, java.lang.String r38, sb3.EGDSTextAreaValidation r39, boolean r40, boolean r41, boolean r42, java.lang.Integer r43, int r44, rc3.InterfaceC64044a r45, p166d2.InterfaceC21142b1 r46, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75355b.m236224c(java.lang.String, d2.q0, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, sb3.n, boolean, boolean, boolean, java.lang.Integer, int, rc3.a, d2.b1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: d */
    public static final void m236225d(@NotNull EGDSTextAreaViewModel viewModel, Modifier modifier, Function1<? super String, Unit> function1, boolean z14, boolean z15, InterfaceC64044a interfaceC64044a, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1949933660);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        Function1<? super String, Unit> function12 = (i15 & 4) != 0 ? e.f304460d : function1;
        boolean z16 = (i15 & 8) != 0 ? true : z14;
        boolean z17 = (i15 & 16) != 0 ? false : z15;
        InterfaceC64044a interfaceC64044a2 = (i15 & 32) != 0 ? InterfaceC64044a.b.f255411a : interfaceC64044a;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1949933660, i14, -1, "com.expediagroup.egds.components.core.composables.input.EGDSTextArea (EGDSTextArea.kt:60)");
        }
        m236223b(viewModel.getLabel(), modifier2, viewModel.getValue(), viewModel.getPlaceholder(), viewModel.getErrorMessage(), viewModel.getValidation(), z17, z16, viewModel.getIsRequired(), viewModel.getMaxRows(), 0, interfaceC64044a2, function12, interfaceC3048aMo12172C, (i14 & 112) | 262144 | ((i14 << 6) & 3670016) | ((i14 << 12) & 29360128), ((i14 >> 12) & 112) | (i14 & 896), 1024);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(viewModel, modifier2, function12, z16, z17, interfaceC64044a2, i14, i15));
        }
    }

    /* renamed from: e */
    public static final boolean m236226e(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final boolean m236227f(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m236228g(boolean z14, boolean z15, boolean z16, String str, boolean z17, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float fM48458s2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-439746339);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((374491 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-439746339, i16, -1, "com.expediagroup.egds.components.core.composables.input.TextAreaContainer (EGDSTextArea.kt:483)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48378i2(interfaceC3048aMo12172C, i17));
            if (z17) {
                interfaceC3048aMo12172C.mo12271u(2102802926);
                fM48458s2 = c18518c.m48426o2(interfaceC3048aMo12172C, i17);
            } else {
                interfaceC3048aMo12172C.mo12271u(2102804022);
                fM48458s2 = c18518c.m48458s2(interfaceC3048aMo12172C, i17);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48458s2;
            BorderStroke borderStrokeM236364l = C75359f.m236364l(z14, str.length() > 0, z15, interfaceC3048aMo12172C, ((i16 << 3) & 896) | (i16 & 14), 0);
            interfaceC3048aMo12172C.mo12271u(2102812994);
            long jM13137g = z15 ? Color.INSTANCE.m13137g() : C75358e.f305075a.m236338a(interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12262r();
            C2774l3.m10993a(C77028m.m241498f(C2043r1.m7576k(C57260b.m178535h(Modifier.INSTANCE, z16, C18525j.f60330a.m48597e(interfaceC3048aMo12172C, C18525j.f60331b), interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 6, 0), f14, 0.0f, 2, null), false, l.f304518d, 1, null), roundedCornerShapeM8720d, jM13137g, 0L, borderStrokeM236364l, 0.0f, C76975c.m241308e(1052694305, true, new m(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 40);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(z14, z15, z16, str, z17, function2, i14));
        }
    }

    /* renamed from: h */
    public static final void m236229h(TextFieldValue textFieldValue, String str, String str2, Integer num, String str3, String str4, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, InterfaceC21142b1 interfaceC21142b1, boolean z18, int i14, EGDSTextAreaValidation eGDSTextAreaValidation, Function1<? super TextFieldValue, Unit> function1, InterfaceC3048a interfaceC3048a, int i15, int i16) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(145952440);
        if (C3049b.m12463J()) {
            C3049b.m12472S(145952440, i15, i16, "com.expediagroup.egds.components.core.composables.input.TextAreaField (EGDSTextArea.kt:331)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        String strM236242u = m236242u(str3, eGDSTextAreaValidation != null ? eGDSTextAreaValidation.getMaxChars() : null, textFieldValue.m62133h().length(), interfaceC3048aMo12172C, (i15 >> 12) & 14, 0);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        int i17 = i15 >> 9;
        C2370c.m8913c(textFieldValue, function1, C77028m.m241498f(C46596b.m146820a(Modifier.INSTANCE), false, new o(textFieldValue, z15, context, str4, str3, strM236242u), 1, null), z14, z15, C75359f.m236365m(interfaceC3048aMo12172C, 0), null, null, false, iIntValue, z18 ? 1 : i14, interfaceC21142b1, null, interfaceC0016l, new SolidColor(C75358e.f305075a.m236339b(interfaceC3048aMo12172C, 6), null), C76975c.m241308e(-760329022, true, new Function0(str2, textFieldValue, str, z16, z17, z18), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | ((i16 >> 12) & 112) | (i17 & 7168) | (i17 & 57344), (i16 & 112) | 196608 | ((i16 << 9) & 7168), 4544);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(textFieldValue, str, str2, num, str3, str4, z14, z15, z16, z17, interfaceC0016l, interfaceC21142b1, z18, i14, eGDSTextAreaValidation, function1, i15, i16));
        }
    }

    /* renamed from: i */
    public static final void m236230i(String str, String str2, String str3, Integer num, String str4, String str5, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, int i14, EGDSTextAreaValidation eGDSTextAreaValidation, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, int i15, int i16) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1535282734);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1535282734, i15, i16, "com.expediagroup.egds.components.core.composables.input.TextAreaField (EGDSTextArea.kt:392)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        String strM236242u = m236242u(str4, eGDSTextAreaValidation != null ? eGDSTextAreaValidation.getMaxChars() : null, str.length(), interfaceC3048aMo12172C, (i15 >> 12) & 14, 0);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        TextStyle textStyleM236365m = C75359f.m236365m(interfaceC3048aMo12172C, 0);
        int i17 = i15 >> 9;
        int i18 = iIntValue;
        C2370c.m8914d(str, function1, C77028m.m241498f(C46596b.m146820a(Modifier.INSTANCE), false, new r(str, z15, context, str5, str4, strM236242u), 1, null), z14, z15, textStyleM236365m, null, null, false, i18, z18 ? 1 : i14, null, null, interfaceC0016l, new SolidColor(C75358e.f305075a.m236339b(interfaceC3048aMo12172C, 6), null), C76975c.m241308e(-447777820, true, new C90453s(str3, str, str2, z16, z17, z18), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | ((i16 >> 9) & 112) | (i17 & 7168) | (i17 & 57344), ((i16 << 9) & 7168) | 196608, 6592);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t(str, str2, str3, num, str4, str5, z14, z15, z16, z17, interfaceC0016l, z18, i14, eGDSTextAreaValidation, function1, i15, i16));
        }
    }

    /* renamed from: j */
    public static final void m236231j(String str, String str2, String str3, boolean z14, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(955638248);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 57344) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 131072 : 65536;
        }
        if ((i14 & 3670016) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((2995931 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(955638248, i15, -1, "com.expediagroup.egds.components.core.composables.input.TextFieldContent (EGDSTextArea.kt:444)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48434p2(interfaceC3048aMo12172C, i16), c18518c.m48466t2(interfaceC3048aMo12172C, i16));
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            int i17 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-2034475712);
            if (str.length() > 0 && !z16) {
                C75359f.m236355c(str, str2, z14, null, z15, false, str3, interfaceC3048aMo12172C, (i17 & WebSocketProtocol.PAYLOAD_SHORT) | ((i17 >> 3) & 896) | (i17 & 57344) | ((i17 << 12) & 3670016), 40);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "EGDSTextAreaTextValue");
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i17 >> 18) & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-858366117);
            if (str3.length() > 0 && str2.length() == 0) {
                C75359f.m236356d(str3, null, 0, 0, interfaceC3048aMo12172C, (i17 >> 6) & 14, 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new u(str, str2, str3, z14, z15, z16, function2, i14));
        }
    }

    /* renamed from: k */
    public static final void m236232k(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jM236341d;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1873475105);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1873475105, i15, -1, "com.expediagroup.egds.components.core.composables.input.TrailingCounterText (EGDSTextArea.kt:626)");
            }
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228479V(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1201660778);
                jM236341d = C75358e.f305075a.m236340c(interfaceC3048aMo12172C, 6);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1201659591);
                jM236341d = C75358e.f305075a.m236341d(interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241495c(Modifier.INSTANCE, v.f304594d), jM236341d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new w(str, z14, i14));
        }
    }

    /* renamed from: t */
    public static final String m236241t(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-426711761);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-426711761, i16, -1, "com.expediagroup.egds.components.core.composables.input.buildErrorMessageFrom (EGDSTextArea.kt:638)");
        }
        String quantityString = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getQuantityString(i14, i15);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String string = C37921a.m113653e(quantityString).m113661k("difference", i15).m113657b().toString();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: u */
    public static final String m236242u(String str, Integer num, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-481886816);
        if ((i16 & 2) != 0) {
            num = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-481886816, i15, -1, "com.expediagroup.egds.components.core.composables.input.getCounterTextDescription (EGDSTextArea.kt:561)");
        }
        if (str.length() <= 0 || StringsKt.m130301U(str, AgentHeaderCreator.AGENT_DIVIDER, false, 2, null)) {
            if (num != null) {
                String quantityString = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getQuantityString(C18376R.plurals.text_area_character_count_description_TEMPLATE, num.intValue());
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                str = C37921a.m113653e(quantityString).m113661k("currentcount", i14).m113661k("maxcount", num.intValue()).m113657b().toString();
            } else {
                str = "";
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* renamed from: v */
    public static final String m236243v(EGDSTextAreaValidation eGDSTextAreaValidation, int i14, String str, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(446536215);
        if (C3049b.m12463J()) {
            C3049b.m12472S(446536215, i15, -1, "com.expediagroup.egds.components.core.composables.input.getErrorText (EGDSTextArea.kt:590)");
        }
        Integer minChars = eGDSTextAreaValidation != null ? eGDSTextAreaValidation.getMinChars() : null;
        Integer maxChars = eGDSTextAreaValidation != null ? eGDSTextAreaValidation.getMaxChars() : null;
        if (str.length() > 0) {
            interfaceC3048a.mo12271u(-139341163);
            interfaceC3048a.mo12262r();
        } else if (eGDSTextAreaValidation != null && m236245x(eGDSTextAreaValidation, i14)) {
            interfaceC3048a.mo12271u(-139224758);
            String minCharsErrorMessage = eGDSTextAreaValidation.getMinCharsErrorMessage();
            if (minCharsErrorMessage == null) {
                minCharsErrorMessage = m236241t(C18376R.plurals.text_area_default_min_chars_validation_message_TEMPLATE, minChars != null ? minChars.intValue() - i14 : 0, interfaceC3048a, 0);
            }
            str = minCharsErrorMessage;
            interfaceC3048a.mo12262r();
        } else if (eGDSTextAreaValidation == null || !m236246y(eGDSTextAreaValidation, i14)) {
            interfaceC3048a.mo12271u(-138485068);
            interfaceC3048a.mo12262r();
            str = null;
        } else {
            interfaceC3048a.mo12271u(-138824982);
            String maxCharsErrorMessage = eGDSTextAreaValidation.getMaxCharsErrorMessage();
            if (maxCharsErrorMessage == null) {
                maxCharsErrorMessage = m236241t(C18376R.plurals.text_area_default_max_chars_validation_message_TEMPLATE, maxChars != null ? i14 - maxChars.intValue() : 0, interfaceC3048a, 0);
            }
            str = maxCharsErrorMessage;
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* renamed from: w */
    public static final String m236244w(EGDSTextAreaValidation eGDSTextAreaValidation, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-159515274);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-159515274, i15, -1, "com.expediagroup.egds.components.core.composables.input.getRightCounterText (EGDSTextArea.kt:542)");
        }
        String str = null;
        Integer maxChars = eGDSTextAreaValidation != null ? eGDSTextAreaValidation.getMaxChars() : null;
        String rightCounterMessage = eGDSTextAreaValidation != null ? eGDSTextAreaValidation.getRightCounterMessage() : null;
        if (maxChars != null) {
            if (rightCounterMessage == null || rightCounterMessage.length() == 0) {
                rightCounterMessage = C37921a.m113651c((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.text_area_character_count_TEMPLATE).m113661k("currentcount", i14).m113661k("maxcount", maxChars.intValue()).m113657b().toString();
            }
            str = rightCounterMessage;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* renamed from: x */
    public static final boolean m236245x(EGDSTextAreaValidation eGDSTextAreaValidation, int i14) {
        Integer minChars = eGDSTextAreaValidation.getMinChars();
        return minChars != null && i14 < minChars.intValue();
    }

    /* renamed from: y */
    public static final boolean m236246y(EGDSTextAreaValidation eGDSTextAreaValidation, int i14) {
        Integer maxChars = eGDSTextAreaValidation.getMaxChars();
        return maxChars != null && i14 > maxChars.intValue();
    }
}
