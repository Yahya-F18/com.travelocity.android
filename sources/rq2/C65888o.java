package rq2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.result.ActivityResult;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.share.sheet.model.SocialShareModel;
import com.p063eg.shareduicomponents.share.sheet.p067ui.TrackSelectionBroadcastReceiver;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l20.SocialShareActionQuery;
import ma.AbstractC46506w0;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.xx1;
import md0.y93;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28658m;
import p607t1.C71330i;
import qq2.C62947b;
import s20.ServerSideErrorToast;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import sq2.SocialShareActionArgument;
import sq2.SocialShareActionBottomSheetExtraData;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import zz2.C89025f;

/* compiled from: SocialShareAction.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\u001a\u009b\u0001\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\u001e\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aI\u0010$\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b$\u0010%\u001a5\u0010(\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b(\u0010)\u001aK\u0010,\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020 2\u0006\u0010\"\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010*2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b,\u0010-\u001a;\u00100\u001a\u00020\u00132\u0006\u0010/\u001a\u00020.2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b0\u00101\u001a\u001f\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020.2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106\u001a\u001f\u00109\u001a\u0002082\u0006\u00107\u001a\u00020.2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b9\u0010:\u001a%\u0010;\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b;\u0010<\u001a\u001f\u0010=\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u000bH\u0003¢\u0006\u0004\b=\u0010>\u001a#\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0?2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ll20/a$c;", "state", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/v93;", "destinationContext", "Lmd0/sk3;", "strategy", "Lma/w0;", "", "optionalPageId", "referrerUrl", "Lmd0/y93;", "shareType", "Lsq2/e;", "extraData", "Lkotlin/Function0;", "", "onShareSheetOpened", "onModalDismissed", "B", "(Ln0/d3;Lmd0/xx1;Lmd0/v93;Lmd0/sk3;Lma/w0;Lma/w0;Lma/w0;Lsq2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "Luz2/d$a;", "result", "Lsq2/d;", Condition.JSON_PROPERTY_ARGUMENTS, "onErrorDialogDismiss", "s", "(Ljava/lang/String;Luz2/d$a;Lsq2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Luz2/d$c;", "Ltz2/w;", "tracking", "onShareSheetDismissed", "u", "(Luz2/d$c;Ltz2/w;Lsq2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ll20/a$h;", "errorMessage", "w", "(Ltz2/w;Ll20/a$h;Lsq2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "z", "(Luz2/d$c;Ltz2/w;Ls72/s;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;", "socialShareModel", "l", "(Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;Ltz2/w;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "F", "(Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;Landroid/content/Context;)Landroid/content/Intent;", "socialModel", "Landroid/content/IntentSender;", "G", "(Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;Landroid/content/Context;)Landroid/content/IntentSender;", "o", "(Luz2/d$a;Lsq2/d;Landroidx/compose/runtime/a;I)V", "q", "(Lsq2/d;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "E", "(Lsq2/d;Landroidx/compose/runtime/a;I)Ljava/util/Map;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rq2.o */
/* loaded from: classes2.dex */
public final class C65888o {

    /* compiled from: SocialShareAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.sheet.ui.SocialShareActionKt$Content$1$1", m123675f = "SocialShareAction.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rq2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f264647d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74591w f264648e;

        /* renamed from: f */
        public final /* synthetic */ SocialShareModel f264649f;

        /* renamed from: g */
        public final /* synthetic */ C21024h<Intent, ActivityResult> f264650g;

        /* renamed from: h */
        public final /* synthetic */ Intent f264651h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f264652i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74591w interfaceC74591w, SocialShareModel socialShareModel, C21024h<Intent, ActivityResult> c21024h, Intent intent, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f264648e = interfaceC74591w;
            this.f264649f = socialShareModel;
            this.f264650g = c21024h;
            this.f264651h = intent;
            this.f264652i = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f264648e, this.f264649f, this.f264650g, this.f264651h, this.f264652i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f264647d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(C74592x.m234673a(this.f264648e), this.f264649f.getOnImpressionAnalytics());
            this.f264650g.m77483a(this.f264651h);
            this.f264652i.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m206786A(AbstractC76863d.Success success, InterfaceC74591w interfaceC74591w, UISPrimePageIdentity uISPrimePageIdentity, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206818z(success, interfaceC74591w, uISPrimePageIdentity, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m206787B(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<l20.SocialShareActionQuery.Data>> r19, @org.jetbrains.annotations.NotNull final md0.xx1 r20, @org.jetbrains.annotations.NotNull final md0.ShareDestinationContextInput r21, @org.jetbrains.annotations.NotNull final md0.sk3 r22, ma.AbstractC46506w0<java.lang.String> r23, ma.AbstractC46506w0<java.lang.String> r24, ma.AbstractC46506w0<? extends md0.y93> r25, sq2.SocialShareActionBottomSheetExtraData r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rq2.C65888o.m206787B(n0.d3, md0.xx1, md0.v93, md0.sk3, ma.w0, ma.w0, ma.w0, sq2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m206788C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m206789D(InterfaceC53426d3 interfaceC53426d3, xx1 xx1Var, ShareDestinationContextInput shareDestinationContextInput, sk3 sk3Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, SocialShareActionBottomSheetExtraData socialShareActionBottomSheetExtraData, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m206787B(interfaceC53426d3, xx1Var, shareDestinationContextInput, sk3Var, abstractC46506w0, abstractC46506w02, abstractC46506w03, socialShareActionBottomSheetExtraData, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Map<String, String> m206790E(SocialShareActionArgument socialShareActionArgument, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-730498012);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-730498012, i14, -1, "com.eg.shareduicomponents.share.sheet.ui.getAdditionalLogData (SocialShareAction.kt:286)");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sharedDestinationData", socialShareActionArgument.getSharedDestinationData().toString());
        linkedHashMap.put("optionalPageId", String.valueOf(socialShareActionArgument.getOptionalPageId()));
        linkedHashMap.put("referrerUrl", String.valueOf(socialShareActionArgument.getReferrerUrl()));
        String strName = socialShareActionArgument.getStrategy().name();
        if (strName == null) {
            strName = "";
        }
        linkedHashMap.put("strategy", strName);
        String rawValue = socialShareActionArgument.getLineOfBusiness().getRawValue();
        if (rawValue == null) {
            rawValue = "";
        }
        linkedHashMap.put(CarConstants.KEY_LINE_OF_BUSINESS, rawValue);
        y93 shareType = socialShareActionArgument.getShareType();
        String rawValue2 = shareType != null ? shareType.getRawValue() : null;
        linkedHashMap.put("shareType", rawValue2 != null ? rawValue2 : "");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return linkedHashMap;
    }

    /* renamed from: F */
    public static final Intent m206791F(SocialShareModel socialShareModel, Context context) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TITLE", socialShareModel.getTitle());
        intent.putExtra("android.intent.extra.TEXT", socialShareModel.getSubTitle());
        intent.putExtra("android.intent.extra.SUBJECT", socialShareModel.getTitle());
        intent.setFlags(536870912);
        intent.setType("text/plain");
        Intent intentCreateChooser = Intent.createChooser(intent, socialShareModel.getTitle(), m206792G(socialShareModel, context));
        Intrinsics.m123812g(intentCreateChooser);
        return intentCreateChooser;
    }

    /* renamed from: G */
    public static final IntentSender m206792G(SocialShareModel socialShareModel, Context context) {
        Intent intent = new Intent(context, (Class<?>) TrackSelectionBroadcastReceiver.class);
        intent.putExtra(TrackSelectionBroadcastReceiver.SOCIAL_SHARE_MODEL_EXTRA, socialShareModel);
        IntentSender intentSender = PendingIntent.getBroadcast(context, 1, intent, 167772160).getIntentSender();
        Intrinsics.checkNotNullExpressionValue(intentSender, "getIntentSender(...)");
        return intentSender;
    }

    /* renamed from: l */
    public static final void m206804l(final SocialShareModel socialShareModel, final InterfaceC74591w interfaceC74591w, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1457353886);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialShareModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function02;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1457353886, i15, -1, "com.eg.shareduicomponents.share.sheet.ui.Content (SocialShareAction.kt:205)");
            }
            C28658m c28658m = new C28658m();
            interfaceC3048aMo12172C.mo12271u(1726090738);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | interfaceC3048aMo12172C.mo12203Q(socialShareModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rq2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65888o.m206805m(interfaceC74591w, socialShareModel, function0, (ActivityResult) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21024h c21024hM61603a = C21019c.m61603a(c28658m, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            Intent intentM206791F = m206791F(socialShareModel, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1726100346);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | interfaceC3048aMo12172C.mo12203Q(socialShareModel) | interfaceC3048aMo12172C.mo12203Q(c21024hM61603a) | interfaceC3048aMo12172C.mo12203Q(intentM206791F) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(interfaceC74591w, socialShareModel, c21024hM61603a, intentM206791F, function03, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206806n(socialShareModel, interfaceC74591w, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m206805m(InterfaceC74591w interfaceC74591w, SocialShareModel socialShareModel, Function0 function0, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(C74592x.m234673a(interfaceC74591w), socialShareModel.getOnCloseAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m206806n(SocialShareModel socialShareModel, InterfaceC74591w interfaceC74591w, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206804l(socialShareModel, interfaceC74591w, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m206807o(@NotNull AbstractC76863d.Error<SocialShareActionQuery.Data> result, @NotNull final SocialShareActionArgument arguments, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC76863d.Error<SocialShareActionQuery.Data> error;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1799681745);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(arguments) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            error = result;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1799681745, i15, -1, "com.eg.shareduicomponents.share.sheet.ui.LogError (SocialShareAction.kt:261)");
            }
            error = result;
            C89025f.m279684g("SocialShareActionBottomSheet", error, null, m206790E(arguments, interfaceC3048aMo12172C, (i15 >> 3) & 14), interfaceC3048aMo12172C, (AbstractC76863d.Error.f311897j << 3) | 6 | ((i15 << 3) & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206808p(error, arguments, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m206808p(AbstractC76863d.Error error, SocialShareActionArgument socialShareActionArgument, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206807o(error, socialShareActionArgument, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m206809q(final SocialShareActionArgument socialShareActionArgument, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1175293867);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialShareActionArgument) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1175293867, i15, -1, "com.eg.shareduicomponents.share.sheet.ui.LogSuccessServerResponseWithError (SocialShareAction.kt:274)");
            }
            str2 = str;
            C89025f.m279683f("SocialShareActionBottomSheet", str2, null, m206790E(socialShareActionArgument, interfaceC3048aMo12172C, i15 & 14), interfaceC3048aMo12172C, (i15 & 112) | 6, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206810r(socialShareActionArgument, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m206810r(SocialShareActionArgument socialShareActionArgument, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206809q(socialShareActionArgument, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m206811s(String str, AbstractC76863d.Error<SocialShareActionQuery.Data> error, final SocialShareActionArgument socialShareActionArgument, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        String str2;
        int i16;
        Function0<Unit> function02;
        String string;
        AbstractC76863d.Error<SocialShareActionQuery.Data> error2 = error;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(68968517);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            str2 = str;
        } else if ((i14 & 6) == 0) {
            str2 = str;
            i16 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(error2) : interfaceC3048aMo12172C.mo12203Q(error2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(socialShareActionArgument) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
            }
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Unit unit = null;
            if (i17 != 0) {
                str2 = null;
            }
            if (i18 != 0) {
                error2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(68968517, i16, -1, "com.eg.shareduicomponents.share.sheet.ui.OnError (SocialShareAction.kt:115)");
            }
            interfaceC3048aMo12172C.mo12271u(1990398424);
            if (str2 == null) {
                string = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getString(C9064R.string.error_screen_generic_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = str2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1990401265);
            if (error2 != null) {
                int i19 = i16 >> 3;
                m206807o(error2, socialShareActionArgument, interfaceC3048aMo12172C, AbstractC76863d.Error.f311897j | (i19 & 14) | (i19 & 112));
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1990401109);
            if (unit == null) {
                m206809q(socialShareActionArgument, string, interfaceC3048aMo12172C, (i16 >> 6) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46268e(string, EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0), false, function02, 2, null)}, function0, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48 | (i16 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final AbstractC76863d.Error<SocialShareActionQuery.Data> error3 = error2;
        final String str3 = str2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206812t(str3, error3, socialShareActionArgument, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m206812t(String str, AbstractC76863d.Error error, SocialShareActionArgument socialShareActionArgument, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m206811s(str, error, socialShareActionArgument, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m206813u(AbstractC76863d.Success<SocialShareActionQuery.Data> success, InterfaceC74591w interfaceC74591w, SocialShareActionArgument socialShareActionArgument, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        final SocialShareActionArgument socialShareActionArgument2;
        final InterfaceC74591w interfaceC74591w2;
        final AbstractC76863d.Success<SocialShareActionQuery.Data> success2;
        final Function0<Unit> function04;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1304731226);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(socialShareActionArgument) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function0;
            function04 = function02;
            socialShareActionArgument2 = socialShareActionArgument;
            interfaceC74591w2 = interfaceC74591w;
            success2 = success;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1304731226, i15, -1, "com.eg.shareduicomponents.share.sheet.ui.OnSuccess (SocialShareAction.kt:141)");
            }
            SocialShareActionQuery.ServerSideErrorToast serverSideErrorToast = success.mo240752a().getSocialShareAction().getServerSideErrorToast();
            if (serverSideErrorToast != null) {
                interfaceC3048aMo12172C.mo12271u(522727526);
                function03 = function0;
                m206815w(interfaceC74591w, serverSideErrorToast, socialShareActionArgument, function03, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (i15 & 896) | (i15 & 7168));
                interfaceC74591w2 = interfaceC74591w;
                socialShareActionArgument2 = socialShareActionArgument;
                interfaceC3048aMo12172C.mo12262r();
                success2 = success;
                function04 = function02;
            } else {
                function03 = function0;
                socialShareActionArgument2 = socialShareActionArgument;
                interfaceC74591w2 = interfaceC74591w;
                interfaceC3048aMo12172C.mo12271u(522945859);
                SocialShareActionBottomSheetExtraData extraData = socialShareActionArgument2.getExtraData();
                m206818z(success, interfaceC74591w2, extraData != null ? extraData.getPageIdentity() : null, function03, function02, interfaceC3048aMo12172C, AbstractC76863d.Success.f311906j | (i15 & 14) | (i15 & 112) | (i15 & 7168) | (i15 & 57344));
                success2 = success;
                function04 = function02;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function05 = function03;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206814v(success2, interfaceC74591w2, socialShareActionArgument2, function05, function04, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m206814v(AbstractC76863d.Success success, InterfaceC74591w interfaceC74591w, SocialShareActionArgument socialShareActionArgument, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206813u(success, interfaceC74591w, socialShareActionArgument, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m206815w(final InterfaceC74591w interfaceC74591w, final SocialShareActionQuery.ServerSideErrorToast serverSideErrorToast, SocialShareActionArgument socialShareActionArgument, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final SocialShareActionArgument socialShareActionArgument2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-449645498);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(serverSideErrorToast) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(socialShareActionArgument) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            socialShareActionArgument2 = socialShareActionArgument;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-449645498, i15, -1, "com.eg.shareduicomponents.share.sheet.ui.ShareErrorComponent (SocialShareAction.kt:168)");
            }
            final ServerSideErrorToast serverSideErrorToast2 = serverSideErrorToast.getOnSocialShareErrorToast().getServerSideErrorToast();
            interfaceC3048aMo12172C.mo12271u(-682845753);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | interfaceC3048aMo12172C.mo12203Q(serverSideErrorToast2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rq2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65888o.m206817y(interfaceC74591w, serverSideErrorToast2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            m206811s(serverSideErrorToast2.getText(), null, socialShareActionArgument, function0, interfaceC3048aMo12172C, i15 & 8064, 2);
            socialShareActionArgument2 = socialShareActionArgument;
            function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206816x(interfaceC74591w, serverSideErrorToast, socialShareActionArgument2, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m206816x(InterfaceC74591w interfaceC74591w, SocialShareActionQuery.ServerSideErrorToast serverSideErrorToast, SocialShareActionArgument socialShareActionArgument, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m206815w(interfaceC74591w, serverSideErrorToast, socialShareActionArgument, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m206817y(InterfaceC74591w interfaceC74591w, ServerSideErrorToast serverSideErrorToast) {
        C68042r.m213549l(C74592x.m234673a(interfaceC74591w), serverSideErrorToast.getAnalytics().getOnClientSideAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m206818z(final AbstractC76863d.Success<SocialShareActionQuery.Data> success, InterfaceC74591w interfaceC74591w, final UISPrimePageIdentity uISPrimePageIdentity, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74591w interfaceC74591w2;
        final Function0<Unit> function03;
        final Function0<Unit> function04;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1832081399);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC74591w2 = interfaceC74591w;
            function04 = function02;
            function03 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1832081399, i15, -1, "com.eg.shareduicomponents.share.sheet.ui.ShareSheetContent (SocialShareAction.kt:188)");
            }
            int i16 = i15 & 112;
            int i17 = i15 >> 3;
            interfaceC74591w2 = interfaceC74591w;
            m206804l(C62947b.m195935d(success.mo240752a().getSocialShareAction(), uISPrimePageIdentity), interfaceC74591w2, function0, function02, interfaceC3048aMo12172C, i16 | (i17 & 896) | (i17 & 7168));
            function03 = function0;
            function04 = function02;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC74591w interfaceC74591w3 = interfaceC74591w2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rq2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65888o.m206786A(success, interfaceC74591w3, uISPrimePageIdentity, function03, function04, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
