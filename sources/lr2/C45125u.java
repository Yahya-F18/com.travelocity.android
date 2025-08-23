package lr2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.lodging.C18500R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import ee3.AbstractC24672c;
import ee3.SliderTextInputData;
import java.text.NumberFormat;
import java.util.Locale;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.text.C41404j;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import sb3.EnumC68191p;
import xv3.InterfaceC84103o0;

/* compiled from: SliderTextInputs.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u001aç\u0001\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00102\u001c\b\u0002\u0010\u0015\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00102\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00102\"\b\u0002\u0010\u0019\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aE\u0010\"\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0004\b\"\u0010#\u001a¡\u0001\u0010.\u001a\u00020\u00142\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$2\u0006\u0010&\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0'2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0001\u001a\u00020\u00002\"\b\u0002\u0010\u0019\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00172\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00102\b\b\u0002\u0010\u001a\u001a\u00020\bH\u0003¢\u0006\u0004\b.\u0010/\u001aQ\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110$2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110$2\b\b\u0002\u0010\u001a\u001a\u00020\bH\u0000¢\u0006\u0004\b3\u00104\u001a)\u00107\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b7\u00108\u001a'\u00109\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010;\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b;\u0010<¨\u0006@²\u0006\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "inputsModifier", "", "header", "Lee3/b;", "minSliderTextInputData", "maxSliderTextInputData", "", "hasSeparator", "", "steps", "Ll2/h;", "minDistance", "Llr2/a;", "rangeSliderContentDescription", "Lkotlin/Function1;", "", "formatCurrency", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "onValueRangeChange", "onValueRangeChangeFinished", "Lkotlin/Function2;", "Lee3/c;", "onTextInputChanged", "validateMaxInput", "C", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lee3/b;Lee3/b;ZIFLlr2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;III)V", "input", "Z", "(Ljava/lang/String;)F", "Llr2/b0;", "textInputConfig", "Q", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Llr2/b0;ZLandroidx/compose/runtime/a;II)V", "Lkotlin/Pair;", "inputTextData", "isMin", "Ln0/i1;", "displayValue", "focused", "Lsb3/p;", "textInputType", "Landroid/content/Context;", "context", "u", "(Lkotlin/Pair;ZLn0/i1;Ln0/i1;Lsb3/p;Landroid/content/Context;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "newValue", "values", "limits", "Y", "(FZLkotlin/Pair;Lkotlin/Pair;Z)Z", PillElement.JSON_PROPERTY_LABEL, "value", "s", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "X", "(Lee3/b;Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "W", "(Lee3/b;Ljava/lang/String;)Ljava/lang/String;", "rangeSliderValue", "minTextValue", "maxTextValue", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lr2.u */
/* loaded from: classes2.dex */
public final class C45125u {

    /* compiled from: SliderTextInputs.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.teamPriceTextInput.SliderTextInputsKt$SliderTextInput$1$1", m123675f = "SliderTextInputs.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lr2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f181339d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f181340e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f181341f;

        /* renamed from: g */
        public final /* synthetic */ SliderTextInputData f181342g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, String> f181343h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, SliderTextInputData sliderTextInputData, Function1<? super Float, String> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f181340e = interfaceC53449i1;
            this.f181341f = interfaceC53449i12;
            this.f181342g = sliderTextInputData;
            this.f181343h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f181340e, this.f181341f, this.f181342g, this.f181343h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strInvoke;
            C23268a.m68194g();
            if (this.f181339d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f181340e.getValue().booleanValue()) {
                InterfaceC53449i1<String> interfaceC53449i1 = this.f181341f;
                if (C45125u.m142442B(this.f181342g)) {
                    strInvoke = this.f181342g.getBoundedValueString();
                    Intrinsics.m123812g(strInvoke);
                } else {
                    strInvoke = this.f181343h.invoke(Boxing.m123671c(this.f181342g.getValue()));
                }
                interfaceC53449i1.setValue(strInvoke);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m142441A(Pair pair, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, EnumC68191p enumC68191p, Context context, Modifier modifier, Function2 function2, Function1 function1, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m142487u(pair, z14, interfaceC53449i1, interfaceC53449i12, enumC68191p, context, modifier, function2, function1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final boolean m142442B(SliderTextInputData sliderTextInputData) {
        return sliderTextInputData.getValue() == sliderTextInputData.getDefaultLimit() && sliderTextInputData.getBoundedValueString() != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0125  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142443C(androidx.compose.p019ui.Modifier r51, androidx.compose.p019ui.Modifier r52, java.lang.String r53, @org.jetbrains.annotations.NotNull final ee3.SliderTextInputData r54, @org.jetbrains.annotations.NotNull final ee3.SliderTextInputData r55, boolean r56, final int r57, float r58, lr2.EGDSTeamRangeSliderContentDescription r59, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.String> r60, kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r61, kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r62, kotlin.jvm.functions.Function2<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, ? super ee3.AbstractC24672c, kotlin.Unit> r63, boolean r64, androidx.compose.runtime.InterfaceC3048a r65, final int r66, final int r67, final int r68) {
        /*
            Method dump skipped, instructions count: 1810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.C45125u.m142443C(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, ee3.b, ee3.b, boolean, int, float, lr2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: D */
    public static final String m142444D(float f14) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
        currencyInstance.setMaximumFractionDigits(0);
        return currencyInstance.format(Float.valueOf(f14));
    }

    /* renamed from: E */
    public static final void m142445E(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: F */
    public static final Unit m142446F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "EGDSTeamSliderTextInputs");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m142447G(float f14, float f15, SliderTextInputData sliderTextInputData, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String newMinValue) {
        Intrinsics.checkNotNullParameter(newMinValue, "newMinValue");
        float fM123978p = C41123b.m123978p(m142466Z(newMinValue), f14, m142452L(interfaceC53449i1).mo123923k().floatValue() - f15);
        m142453M(interfaceC53449i1, C45420c.m143229b(fM123978p, m142452L(interfaceC53449i1).mo123923k().floatValue()));
        m142455O(interfaceC53449i12, fM123978p);
        sliderTextInputData.m72971m(fM123978p);
        if (function1 != null) {
            function1.invoke(m142452L(interfaceC53449i1));
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m142448H(float f14, float f15, SliderTextInputData sliderTextInputData, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String newMaxValue) {
        Intrinsics.checkNotNullParameter(newMaxValue, "newMaxValue");
        float fM123978p = C41123b.m123978p(m142466Z(newMaxValue), m142452L(interfaceC53449i1).getStart().floatValue() + f14, f15);
        m142453M(interfaceC53449i1, C45420c.m143229b(m142452L(interfaceC53449i1).getStart().floatValue(), fM123978p));
        m142445E(interfaceC53449i12, fM123978p);
        sliderTextInputData.m72971m(fM123978p);
        if (function1 != null) {
            function1.invoke(m142452L(interfaceC53449i1));
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I */
    public static final Unit m142449I(InterfaceC3127m interfaceC3127m, SliderTextInputData sliderTextInputData, float f14, SliderTextInputData sliderTextInputData2, float f15, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, ClosedFloatingPointRange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
        float fRint = (float) Math.rint(((Number) it.getStart()).floatValue());
        float fRint2 = (float) Math.rint(((Number) it.mo123923k()).floatValue());
        if (fRint >= fRint2) {
            return Unit.f159932a;
        }
        m142453M(interfaceC53449i1, C45420c.m143229b(fRint, fRint2));
        if (sliderTextInputData.getReadOnly()) {
            m142453M(interfaceC53449i1, C45420c.m143229b(f14, fRint2));
        }
        if (sliderTextInputData2.getReadOnly()) {
            m142453M(interfaceC53449i1, C45420c.m143229b(fRint, f15));
        }
        m142455O(interfaceC53449i12, m142452L(interfaceC53449i1).getStart().floatValue());
        m142445E(interfaceC53449i13, m142452L(interfaceC53449i1).mo123923k().floatValue());
        sliderTextInputData.m72971m(m142454N(interfaceC53449i12));
        sliderTextInputData2.m72971m(m142456P(interfaceC53449i13));
        if (function1 != null) {
            function1.invoke(m142452L(interfaceC53449i1));
        }
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m142450J(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        if (function1 != null) {
            function1.invoke(m142452L(interfaceC53449i1));
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m142451K(Modifier modifier, Modifier modifier2, String str, SliderTextInputData sliderTextInputData, SliderTextInputData sliderTextInputData2, boolean z14, int i14, float f14, EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription, Function1 function1, Function1 function12, Function1 function13, Function2 function2, boolean z15, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m142443C(modifier, modifier2, str, sliderTextInputData, sliderTextInputData2, z14, i14, f14, eGDSTeamRangeSliderContentDescription, function1, function12, function13, function2, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final ClosedFloatingPointRange<Float> m142452L(InterfaceC53449i1<ClosedFloatingPointRange<Float>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: M */
    public static final void m142453M(InterfaceC53449i1<ClosedFloatingPointRange<Float>> interfaceC53449i1, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        interfaceC53449i1.setValue(closedFloatingPointRange);
    }

    /* renamed from: N */
    public static final float m142454N(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: O */
    public static final void m142455O(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: P */
    public static final float m142456P(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0217  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142457Q(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r36, boolean r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.String> r38, @org.jetbrains.annotations.NotNull final lr2.TextInputConfig r39, final boolean r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.C45125u.m142457Q(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, lr2.b0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public static final Unit m142458R(TextInputConfig textInputConfig, Function1 function1, ClosedFloatingPointRange newRange, AbstractC24672c focusType) {
        Intrinsics.checkNotNullParameter(newRange, "newRange");
        Intrinsics.checkNotNullParameter(focusType, "focusType");
        Function2<ClosedFloatingPointRange<Float>, AbstractC24672c, Unit> function2M142440i = textInputConfig.m142440i();
        if (function2M142440i != null) {
            function2M142440i.invoke(newRange, focusType);
        }
        textInputConfig.m142439h().invoke(function1.invoke(newRange.getStart()));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m142459S(boolean z14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, z14 ? "separator" : "");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T */
    public static final Unit m142460T(TextInputConfig textInputConfig, Function1 function1, ClosedFloatingPointRange newRange, AbstractC24672c focusType) {
        Intrinsics.checkNotNullParameter(newRange, "newRange");
        Intrinsics.checkNotNullParameter(focusType, "focusType");
        Function2<ClosedFloatingPointRange<Float>, AbstractC24672c, Unit> function2M142440i = textInputConfig.m142440i();
        if (function2M142440i != null) {
            function2M142440i.invoke(newRange, focusType);
        }
        textInputConfig.m142438g().invoke(function1.invoke(newRange.mo123923k()));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m142461U(Modifier modifier, boolean z14, Function1 function1, TextInputConfig textInputConfig, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m142457Q(modifier, z14, function1, textInputConfig, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final String m142463W(SliderTextInputData sliderTextInputData, String str) {
        String template = sliderTextInputData.getTemplate();
        String key = sliderTextInputData.getKey();
        if (template == null || key == null || !StringsKt.m130301U(template, key, false, 2, null)) {
            return str;
        }
        return C41405k.m130407J(template, "{" + key + "}", String.valueOf((int) sliderTextInputData.getValue()), false, 4, null);
    }

    /* renamed from: X */
    public static final String m142464X(SliderTextInputData sliderTextInputData, String str, Context context) {
        return C37921a.m113651c(context, C18500R.string.bounded_text_input_cont_desc_TEMPLATE).m113662l("value", (sliderTextInputData.getValue() != sliderTextInputData.getDefaultLimit() || sliderTextInputData.getBoundedAccessibility() == null) ? m142463W(sliderTextInputData, str) : sliderTextInputData.getBoundedAccessibility()).m113662l(PillElement.JSON_PROPERTY_LABEL, sliderTextInputData.getLabel()).m113657b().toString();
    }

    /* renamed from: Y */
    public static final boolean m142465Y(float f14, boolean z14, @NotNull Pair<Float, Float> values, @NotNull Pair<Float, Float> limits, boolean z15) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(limits, "limits");
        float fFloatValue = values.m122967a().floatValue();
        float fFloatValue2 = values.m122968b().floatValue();
        float fFloatValue3 = limits.m122967a().floatValue();
        float fFloatValue4 = limits.m122968b().floatValue();
        if ((!z15 || f14 < fFloatValue4) && f14 > fFloatValue3) {
            return z14 ? f14 >= fFloatValue2 : f14 <= fFloatValue;
        }
        return true;
    }

    /* renamed from: Z */
    public static final float m142466Z(String str) {
        Float fM130397n = C41404j.m130397n(new Regex("[^0-9]").replace(str, ""));
        if (fM130397n != null) {
            return fM130397n.floatValue();
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142485s(final java.lang.String r22, final java.lang.String r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.C45125u.m142485s(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m142486t(String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m142485s(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fa  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142487u(final kotlin.Pair<ee3.SliderTextInputData, ee3.SliderTextInputData> r40, final boolean r41, final kotlin.InterfaceC53449i1<java.lang.String> r42, final kotlin.InterfaceC53449i1<java.lang.Boolean> r43, final sb3.EnumC68191p r44, final android.content.Context r45, final androidx.compose.p019ui.Modifier r46, kotlin.jvm.functions.Function2<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, ? super ee3.AbstractC24672c, kotlin.Unit> r47, final kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.String> r48, boolean r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.C45125u.m142487u(kotlin.Pair, boolean, n0.i1, n0.i1, sb3.p, android.content.Context, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m142488v(boolean z14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, z14 ? "minReadOnly" : "maxReadOnly");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m142489w(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, SliderTextInputData sliderTextInputData, Function1 function1, boolean z14, SliderTextInputData sliderTextInputData2, SliderTextInputData sliderTextInputData3, boolean z15, Function2 function2, InterfaceC3114f0 state) {
        String boundedValueString;
        String boundedValueString2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.mo12972a()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC53449i12.setValue("");
        } else {
            if (((CharSequence) interfaceC53449i12.getValue()).length() == 0) {
                if (m142442B(sliderTextInputData)) {
                    boundedValueString2 = sliderTextInputData.getBoundedValueString();
                    Intrinsics.m123812g(boundedValueString2);
                } else {
                    boundedValueString2 = (String) function1.invoke(Float.valueOf(sliderTextInputData.getValue()));
                }
                interfaceC53449i12.setValue(boundedValueString2);
            } else {
                if (m142465Y(m142466Z((String) interfaceC53449i12.getValue()), z14, new Pair(Float.valueOf(sliderTextInputData2.getValue()), Float.valueOf(sliderTextInputData3.getValue())), new Pair(Float.valueOf(sliderTextInputData2.getLimit()), Float.valueOf(sliderTextInputData3.getLimit())), z15)) {
                    String boundedValueString3 = sliderTextInputData.getBoundedValueString();
                    if (boundedValueString3 == null) {
                        boundedValueString3 = (String) function1.invoke(Float.valueOf(sliderTextInputData.getLimit()));
                    }
                    interfaceC53449i12.setValue(boundedValueString3);
                    sliderTextInputData.m72964f().invoke(Float.valueOf(sliderTextInputData.getLimit()), state);
                } else {
                    String str = (z14 || z14 || m142466Z((String) interfaceC53449i12.getValue()) != sliderTextInputData.getDefaultLimit() || (boundedValueString = sliderTextInputData.getBoundedValueString()) == null) ? (String) function1.invoke(Float.valueOf(m142466Z((String) interfaceC53449i12.getValue()))) : boundedValueString;
                    interfaceC53449i12.setValue(str);
                    sliderTextInputData.m72964f().invoke(Float.valueOf(m142466Z((String) interfaceC53449i12.getValue())), state);
                }
                sliderTextInputData.m72971m(m142466Z((String) interfaceC53449i12.getValue()));
            }
            interfaceC53449i1.setValue(Boolean.FALSE);
            AbstractC24672c abstractC24672c = z14 ? AbstractC24672c.b.f88075a : AbstractC24672c.a.f88074a;
            if (function2 != null) {
                function2.invoke(C45420c.m143229b(sliderTextInputData2.getValue(), sliderTextInputData3.getValue()), abstractC24672c);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m142490x(InterfaceC53449i1 interfaceC53449i1, SliderTextInputData sliderTextInputData, Context context, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241670w0(semantics, new C81400d((String) interfaceC53449i1.getValue(), null, null, 6, null));
        C77035t.m241632d0(semantics, m142464X(sliderTextInputData, (String) interfaceC53449i1.getValue(), context));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m142491y(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m142492z(InterfaceC53449i1 interfaceC53449i1, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        interfaceC53449i1.setValue(new Regex("[^0-9]").replace(newValue, ""));
        return Unit.f159932a;
    }
}
