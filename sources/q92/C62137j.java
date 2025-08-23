package q92;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import ke.ClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l92.C43319j;
import l92.EnumC43315f;
import l92.EnumC43316g;
import l92.EnumC43317h;
import md0.cq1;
import md0.zp1;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechExperienceDialogTrigger;
import p390ku.InsurtechDialog;
import p390ku.InsurtechProductSelectAction;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p92.C59779a;
import p92.C59781c;
import qr1.C62963h;
import re.IconFragment;
import s72.C68042r;
import t21.InsuranceLinkSelected;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechExperienceDialogTrigger.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aØ\u0001\u0010$\u001a\u00020\u001a2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u00152\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u001c\b\u0002\u0010#\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"H\u0007¢\u0006\u0004\b$\u0010%\u001a'\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b(\u0010)\u001a!\u0010.\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0003¢\u0006\u0004\b.\u0010/\u001aW\u00102\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u00101\u001a\u0002002\u001c\b\u0002\u0010#\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"H\u0002¢\u0006\u0004\b2\u00103\u001a=\u00104\u001a\u00020\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b4\u00105\u001aØ\u0001\u00109\u001a\u00020\u001a2\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00101\u001a\u0002002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u001c\b\u0002\u0010#\u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010 j\n\u0012\u0004\u0012\u00020!\u0018\u0001`\"2#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0015H\u0003¢\u0006\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lp92/c;", "insurtechUpdateProductSelectionViewModel", "", "insuranceContinuationToken", "Landroidx/compose/ui/Modifier;", "modifier", "Lnu/b0;", "data", "Lku/h1;", "insurtechDialogData", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Ll92/h;", "insurtechFeature", "Ll92/f;", "insurtechBottomSheetDialogType", "selectedInsuranceProductId", "Ll92/g;", "insurtechDialogType", "Lkotlin/Function1;", "Lku/t5;", "Lkotlin/ParameterName;", "name", "action", "", "onInsurtechUpdateProductSelectionAction", "Lcq1/j;", "bottomSheetDialogHelper", "", "isResidency", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "m", "(Lp92/c;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lnu/b0;Lku/h1;Lwz2/a;Luz2/f;Ll92/h;Ll92/f;Ljava/lang/String;Ll92/g;Lkotlin/jvm/functions/Function1;Lcq1/j;ZLjava/util/ArrayList;Landroidx/compose/runtime/a;III)V", PillElement.JSON_PROPERTY_LABEL, "Ltc3/j;", "x", "(Lnu/b0;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)Ltc3/j;", "Ltz2/v;", "tracking", "Lke/l;", "clientSideAnalytics", "t", "(Ltz2/v;Lke/l;Landroidx/compose/runtime/a;I)V", "Lp92/a;", "insurtechViewModel", "w", "(Lnu/b0;Lku/h1;Ltz2/v;Lke/l;Lp92/a;Ljava/util/ArrayList;)V", Defaults.ABLY_VERSION_PARAM, "(Lku/h1;Ljava/util/ArrayList;Ltz2/v;)V", "Lmd0/zp1;", "triggerType", "dialogId", "j", "(Lmd0/zp1;Ljava/lang/String;Lku/h1;Luz2/f;Lwz2/a;Lp92/a;Ll92/h;Ll92/f;Lp92/c;Ljava/lang/String;Ljava/lang/String;Ll92/g;Lcq1/j;ZLjava/util/ArrayList;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q92.j */
/* loaded from: classes19.dex */
public final class C62137j {

    /* compiled from: InsurtechExperienceDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechexperiencedialogtrigger.InsurtechExperienceDialogTriggerKt$TrackOnDisplayAnalytics$1$1", m123675f = "InsurtechExperienceDialogTrigger.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: q92.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f247097d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f247098e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f247099f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f247098e = interfaceC74590v;
            this.f247099f = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f247098e, this.f247099f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f247097d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f247098e, this.f247099f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechExperienceDialogTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q92.j$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f247100a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f247101b;

        static {
            int[] iArr = new int[cq1.values().length];
            try {
                iArr[cq1.f189328g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cq1.f189329h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f247100a = iArr;
            int[] iArr2 = new int[zp1.values().length];
            try {
                iArr2[zp1.f207786g.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[zp1.f207788i.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[zp1.f207787h.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f247101b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193550j(final md0.zp1 r34, final java.lang.String r35, final p390ku.InsurtechDialog r36, final uz2.EnumC76865f r37, final wz2.EnumC81214a r38, final p92.C59779a r39, final l92.EnumC43317h r40, final l92.EnumC43315f r41, p92.C59781c r42, java.lang.String r43, java.lang.String r44, final l92.EnumC43316g r45, final kotlin.C20475j r46, final boolean r47, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r48, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q92.C62137j.m193550j(md0.zp1, java.lang.String, ku.h1, uz2.f, wz2.a, p92.a, l92.h, l92.f, p92.c, java.lang.String, java.lang.String, l92.g, cq1.j, boolean, java.util.ArrayList, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m193551k(InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m193552l(zp1 zp1Var, String str, InsurtechDialog insurtechDialog, EnumC76865f enumC76865f, EnumC81214a enumC81214a, C59779a c59779a, EnumC43317h enumC43317h, EnumC43315f enumC43315f, C59781c c59781c, String str2, String str3, EnumC43316g enumC43316g, C20475j c20475j, boolean z14, ArrayList arrayList, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m193550j(zp1Var, str, insurtechDialog, enumC76865f, enumC81214a, c59779a, enumC43317h, enumC43315f, c59781c, str2, str3, enumC43316g, c20475j, z14, arrayList, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193553m(p92.C59781c r35, java.lang.String r36, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r37, @org.jetbrains.annotations.NotNull final nu.InsurtechExperienceDialogTrigger r38, final p390ku.InsurtechDialog r39, @org.jetbrains.annotations.NotNull final wz2.EnumC81214a r40, @org.jetbrains.annotations.NotNull final uz2.EnumC76865f r41, l92.EnumC43317h r42, l92.EnumC43315f r43, java.lang.String r44, l92.EnumC43316g r45, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r46, kotlin.C20475j r47, boolean r48, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q92.C62137j.m193553m(p92.c, java.lang.String, androidx.compose.ui.Modifier, nu.b0, ku.h1, wz2.a, uz2.f, l92.h, l92.f, java.lang.String, l92.g, kotlin.jvm.functions.Function1, cq1.j, boolean, java.util.ArrayList, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m193554n(InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m193555o(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C59779a c59779a, ArrayList arrayList) {
        m193563w(insurtechExperienceDialogTrigger, insurtechDialog, interfaceC74590v, clientSideAnalytics, c59779a, arrayList);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m193556p(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = insurtechExperienceDialogTrigger.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m193557q(C59781c c59781c, String str, Modifier modifier, InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InsurtechDialog insurtechDialog, EnumC81214a enumC81214a, EnumC76865f enumC76865f, EnumC43317h enumC43317h, EnumC43315f enumC43315f, String str2, EnumC43316g enumC43316g, Function1 function1, C20475j c20475j, boolean z14, ArrayList arrayList, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m193553m(c59781c, str, modifier, insurtechExperienceDialogTrigger, insurtechDialog, enumC81214a, enumC76865f, enumC43317h, enumC43315f, str2, enumC43316g, function1, c20475j, z14, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m193558r(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = insurtechExperienceDialogTrigger.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m193559s(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C59779a c59779a, ArrayList arrayList) {
        m193563w(insurtechExperienceDialogTrigger, insurtechDialog, interfaceC74590v, clientSideAnalytics, c59779a, arrayList);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m193560t(final InterfaceC74590v interfaceC74590v, final ClientSideAnalytics clientSideAnalytics, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2101974396);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2101974396, i15, -1, "com.eg.shareduicomponents.insurtech.insurtechexperiencedialogtrigger.TrackOnDisplayAnalytics (InsurtechExperienceDialogTrigger.kt:168)");
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-1569249159);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC74590v, clientSideAnalytics, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: q92.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62137j.m193561u(interfaceC74590v, clientSideAnalytics, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m193561u(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193560t(interfaceC74590v, clientSideAnalytics, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m193562v(InsurtechDialog insurtechDialog, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC74590v interfaceC74590v) {
        if (insurtechDialog == null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData : arrayList) {
            if (Intrinsics.m123810e(insurtechClickstreamAnalyticsData.getReferenceId(), insurtechDialog.getDialogId())) {
                Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(insurtechClickstreamAnalyticsData, "Booking Form");
                InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
                String strM122968b = pairM136617a.m122968b();
                if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                    interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
                }
            }
        }
    }

    /* renamed from: w */
    public static final void m193563w(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C59779a c59779a, ArrayList<InsurtechClickstreamAnalyticsData> arrayList) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        m193562v(insurtechDialog, arrayList, interfaceC74590v);
        int i14 = b.f247101b[insurtechExperienceDialogTrigger.getInsurtechDialogAction().ordinal()];
        if (i14 == 1) {
            c59779a.m186882o3();
            return;
        }
        if (i14 == 2) {
            if (StringsKt.m130339n0(insurtechExperienceDialogTrigger.getInsurtechDialogId())) {
                return;
            }
            c59779a.m186884q3();
        } else if (i14 == 3 && insurtechDialog != null) {
            c59779a.m186884q3();
        }
    }

    /* renamed from: x */
    public static final AbstractC72106j m193564x(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC72106j cVar;
        IconFragment iconFragment;
        interfaceC3048a.mo12271u(299708618);
        if (C3049b.m12463J()) {
            C3049b.m12472S(299708618, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechexperiencedialogtrigger.triggerTypeLinkStyle (InsurtechExperienceDialogTrigger.kt:144)");
        }
        InsurtechExperienceDialogTrigger.Icon icon = insurtechExperienceDialogTrigger.getIcon();
        String token = (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken();
        Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
        if (numM195972m != null) {
            cVar = new AbstractC72106j.d(str, EnumC72105i.f289076g, false, !insurtechExperienceDialogTrigger.getDisabled(), numM195972m.intValue(), null, 36, null);
        } else {
            cVar = new AbstractC72106j.c(str, z14 ? EnumC72105i.f289075f : EnumC72105i.f289076g, false, !insurtechExperienceDialogTrigger.getDisabled(), 0.0f, 0, null, 116, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return cVar;
    }
}
