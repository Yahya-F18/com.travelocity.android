package ge2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import cd2.AbstractC7937n1;
import cd2.C7963u;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import ge.CardinalTemplate;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsFullScreenDialog;
import he2.C31971a;
import he2.CompareTableState;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53473n2;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ld2.CompareActionStatusTemplate;
import mr1.C53093b;
import mr1.C53098g;
import mv.CompareCheckBox;
import mv.LodgingCompareActionSheetFragment;
import mv.LodgingCompareActionSheetItemTemplateFragment;
import mv.LodgingCompareActionSheetToolbarFragment;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardCompareSection;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vh2.C77793n;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingCompareViewModel.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020\u0002*\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0002H\u0000¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020+H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0000¢\u0006\u0004\b/\u0010*J\u0017\u00100\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b2\u00101J\u0017\u00103\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b3\u00101J\u000f\u00104\u001a\u00020\u0002H\u0000¢\u0006\u0004\b4\u0010*J\u0017\u00105\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b5\u00106J\u001b\u00108\u001a\u00020\f2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b8\u0010\u0018J\u001b\u00109\u001a\u00020\f2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b9\u0010\u0018J\u0017\u0010:\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b:\u0010(J\u000f\u0010;\u001a\u00020\fH\u0000¢\u0006\u0004\b;\u0010\u000eJ\u000f\u0010<\u001a\u00020\fH\u0000¢\u0006\u0004\b<\u0010\u000eJ\u0017\u0010=\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u00020\f2\u0006\u0010?\u001a\u00020$2\b\b\u0002\u0010@\u001a\u00020\u0002H\u0000¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\bC\u0010\u0014J\u000f\u0010D\u001a\u00020\fH\u0000¢\u0006\u0004\bD\u0010\u000eJ\u0011\u0010E\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b\u0003\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR)\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020!\u0018\u00010 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR$\u0010`\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010F\"\u0004\b_\u0010\u0018R\"\u0010f\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u00101R\u0016\u0010h\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010bR\"\u0010m\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010H\u001a\u0004\bj\u0010*\"\u0004\bk\u0010lR \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0o0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR*\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR-\u0010\u0081\u0001\u001a\u00020\u000f2\u0006\u0010|\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0013\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010d\"\u0005\b\u0080\u0001\u00101R/\u0010\u0085\u0001\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010r\u001a\u0005\b\u0083\u0001\u0010*\"\u0005\b\u0084\u0001\u0010lR2\u0010\u008d\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010vR#\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0090\u00018\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R,\u0010¥\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R,\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¦\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R,\u0010µ\u0001\u001a\u0005\u0018\u00010®\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R,\u0010½\u0001\u001a\u0005\u0018\u00010¶\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R \u0010À\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020t8\u0006¢\u0006\u000e\n\u0005\b¾\u0001\u0010v\u001a\u0005\b¿\u0001\u0010xR#\u0010Ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0090\u00018\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010\u0092\u0001\u001a\u0006\bÂ\u0001\u0010\u0094\u0001R \u0010É\u0001\u001a\u00030Ä\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R>\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020p0o2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020p0o8F@BX\u0086\u008e\u0002¢\u0006\u0018\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001*\u0006\bÎ\u0001\u0010Ï\u0001¨\u0006Ñ\u0001"}, m122960d2 = {"Lge2/c0;", "Landroidx/lifecycle/d1;", "", "isTabletMode", "Ltz2/v;", "tracking", "Lvj0/d;", "signalProvider", "Ltz2/o;", "experimentProvider", "<init>", "(ZLtz2/v;Lvj0/d;Ltz2/o;)V", "", "subscribeToSignals", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcd2/k;", "card", "u3", "(ILcd2/k;)V", "", "cardDataId", "b4", "(Ljava/lang/String;)V", "isAd", "Lke/m4;", "analytics", "r4", "(ZLke/m4;)V", "Lge/t1;", "compareActionStatus", "", "Lld2/d;", "s4", "(Lge/t1;)Ljava/util/Map;", "Lcd2/n1$a;", "R3", "(Lcd2/n1$a;)Z", "O3", "(I)Z", "n4", "()Z", "Lkotlin/Function0;", "isSrpScrolling", "t4", "(Lkotlin/jvm/functions/Function0;)V", "N3", "W3", "(I)V", "V3", "U3", "X3", "P3", "(Ljava/lang/String;)Z", "url", "t3", "Y3", "a4", "Z3", "v3", "h4", "(Lge/t1;)V", "lodgingCard", "isFeeInclusivePricing", "m4", "(Lcd2/n1$a;Z)V", "T3", "S3", "w3", "()Ljava/lang/String;", "d", "Z", "e", "Ltz2/v;", "getTracking", "()Ltz2/v;", PhoneLaunchActivity.TAG, "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "g", "Ltz2/o;", "E3", "()Ltz2/o;", "h", "Lge/t1;", "i", "Lkotlin/Lazy;", "x3", "()Ljava/util/Map;", "actionStatusTemplateMap", "j", "Ljava/lang/String;", "z3", "d4", "compareActionPrompt", "k", "I", "I3", "()I", "l4", "maxProperties", "l", "selectedCardIndex", "m", "Q3", "setSwipeReveal$lodging_productionRelease", "(Z)V", "isSwipeReveal", "Ln0/i1;", "", "Lge2/x;", "n", "Ln0/i1;", "propertyList", "Law3/e0;", "o", "Law3/e0;", "K3", "()Law3/e0;", "setRevealedCardIndex", "(Law3/e0;)V", "revealedCardIndex", "<set-?>", "p", "Ln0/f1;", "F3", "j4", OTUXParamsKeys.OT_UX_HEIGHT, "q", "getLoading", "setLoading", IdentifiersLandingPage.TEST_TAG_LOADING, "", "r", "Ljava/util/Set;", "getSponsoredPropertyClickedBeacons", "()Ljava/util/Set;", "setSponsoredPropertyClickedBeacons", "(Ljava/util/Set;)V", "sponsoredPropertyClickedBeacons", "s", "_srpScrollState", "Law3/s0;", "t", "Law3/s0;", "L3", "()Law3/s0;", "srpScrollState", "Lke/l;", "u", "Lke/l;", "A3", "()Lke/l;", "e4", "(Lke/l;)V", "compareActionSheetAnalytics", "Lmv/m;", Defaults.ABLY_VERSION_PARAM, "Lmv/m;", "B3", "()Lmv/m;", "f4", "(Lmv/m;)V", "compareActionSheetItemTemplate", "Lmv/q;", "w", "Lmv/q;", "C3", "()Lmv/q;", "g4", "(Lmv/q;)V", "compareActionSheetToolbar", "Lmv/e$a;", "x", "Lmv/e$a;", "y3", "()Lmv/e$a;", "c4", "(Lmv/e$a;)V", "cancelActionButton", "Lge/v3;", "y", "Lge/v3;", "D3", "()Lge/v3;", "i4", "(Lge/v3;)V", "compareTableDialog", "z", "M3", "_loadSpinner", "A", "H3", "loadSpinner", "Lge2/u0;", "B", "Lge2/u0;", "J3", "()Lge2/u0;", "onboardingController", "G3", "()Ljava/util/List;", "k4", "(Ljava/util/List;)V", "getIndexedPropertyList$delegate", "(Lge2/c0;)Ljava/lang/Object;", "indexedPropertyList", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.c0 */
/* loaded from: classes19.dex */
public final class C29729c0 extends AbstractC4086d1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> loadSpinner;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final C29766u0 onboardingController;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isTabletMode;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: h, reason: from kotlin metadata */
    public EgdsCardinalLocalizedText compareActionStatus;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy actionStatusTemplateMap;

    /* renamed from: j, reason: from kotlin metadata */
    public String compareActionPrompt;

    /* renamed from: k, reason: from kotlin metadata */
    public int maxProperties;

    /* renamed from: l, reason: from kotlin metadata */
    public int selectedCardIndex;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isSwipeReveal;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<List<IndexedProperty>> propertyList;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Integer> revealedCardIndex;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 height;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 loading;

    /* renamed from: r, reason: from kotlin metadata */
    public Set<String> sponsoredPropertyClickedBeacons;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _srpScrollState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> srpScrollState;

    /* renamed from: u, reason: from kotlin metadata */
    public ClientSideAnalytics compareActionSheetAnalytics;

    /* renamed from: v, reason: from kotlin metadata */
    public LodgingCompareActionSheetItemTemplateFragment compareActionSheetItemTemplate;

    /* renamed from: w, reason: from kotlin metadata */
    public LodgingCompareActionSheetToolbarFragment compareActionSheetToolbar;

    /* renamed from: x, reason: from kotlin metadata */
    public LodgingCompareActionSheetFragment.CancelAction cancelActionButton;

    /* renamed from: y, reason: from kotlin metadata */
    public EgdsFullScreenDialog compareTableDialog;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _loadSpinner;

    /* compiled from: LodgingCompareViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.LodgingCompareViewModel$onItemCollapsed$1", m123675f = "LodgingCompareViewModel.kt", m123676l = {188}, m123677m = "invokeSuspend")
    /* renamed from: ge2.c0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f110938d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29729c0.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f110938d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<Integer> interfaceC5597e0M88652K3 = C29729c0.this.m88652K3();
                this.f110938d = 1;
                if (interfaceC5597e0M88652K3.emit(null, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingCompareViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.LodgingCompareViewModel$onItemExpanded$1", m123675f = "LodgingCompareViewModel.kt", m123676l = {180}, m123677m = "invokeSuspend")
    /* renamed from: ge2.c0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f110940d;

        /* renamed from: f */
        public final /* synthetic */ int f110942f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f110942f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29729c0.this.new b(this.f110942f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f110940d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<Integer> interfaceC5597e0M88652K3 = C29729c0.this.m88652K3();
                Integer numM123672d = Boxing.m123672d(this.f110942f);
                this.f110940d = 1;
                if (interfaceC5597e0M88652K3.emit(numM123672d, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C29729c0(boolean z14, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC77835d signalProvider, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.isTabletMode = z14;
        this.tracking = tracking;
        this.signalProvider = signalProvider;
        this.experimentProvider = experimentProvider;
        this.actionStatusTemplateMap = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ge2.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C29729c0.m88641s3(this.f111061d);
            }
        });
        this.maxProperties = 5;
        this.selectedCardIndex = -1;
        this.propertyList = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        this.revealedCardIndex = C5629u0.m25784a(null);
        this.height = C53473n2.m167575a(0);
        Boolean bool = Boolean.FALSE;
        this.loading = C53513x2.m167685f(bool, null, 2, null);
        this.sponsoredPropertyClickedBeacons = new HashSet(C41063f.m123527n());
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._srpScrollState = interfaceC5597e0M25784a;
        this.srpScrollState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._loadSpinner = interfaceC5597e0M25784a2;
        this.loadSpinner = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.onboardingController = new C29766u0(experimentProvider);
        subscribeToSignals();
    }

    /* renamed from: o4 */
    public static final Unit m88635o4(C29729c0 c29729c0, C29725b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c29729c0.onboardingController.m88796f();
        c29729c0.onboardingController.m88811u(it.getPayload().getEnableOnboarding());
        c29729c0.onboardingController.m88812v(it.getPayload().getEnablePeek());
        return Unit.f159932a;
    }

    /* renamed from: p4 */
    public static final Unit m88637p4(C29729c0 c29729c0, C53098g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c29729c0.onboardingController.m88810t(!it.getPayload().booleanValue());
        return Unit.f159932a;
    }

    /* renamed from: q4 */
    public static final Unit m88639q4(C29729c0 c29729c0, C53093b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c29729c0.onboardingController.m88809s(it.getPayload().booleanValue());
        return Unit.f159932a;
    }

    /* renamed from: s3 */
    public static final Map m88641s3(C29729c0 c29729c0) {
        return c29729c0.m88683s4(c29729c0.compareActionStatus);
    }

    private final void subscribeToSignals() {
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        Function1 function1 = new Function1() { // from class: ge2.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C29729c0.m88635o4(this.f111063d, (C29725b) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C29725b.class), interfaceC84103o0M18680a, C84060e1.m264496c(), null, function1);
        InterfaceC77835d interfaceC77835d2 = this.signalProvider;
        InterfaceC84103o0 interfaceC84103o0M18680a2 = C4089e1.m18680a(this);
        Function1 function12 = new Function1() { // from class: ge2.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C29729c0.m88637p4(this.f110893d, (C53098g) obj);
            }
        };
        interfaceC77835d2.subscribe(Reflection.m123839c(C53098g.class), interfaceC84103o0M18680a2, C84060e1.m264496c(), null, function12);
        InterfaceC77835d interfaceC77835d3 = this.signalProvider;
        InterfaceC84103o0 interfaceC84103o0M18680a3 = C4089e1.m18680a(this);
        Function1 function13 = new Function1() { // from class: ge2.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C29729c0.m88639q4(this.f110896d, (C53093b) obj);
            }
        };
        interfaceC77835d3.subscribe(Reflection.m123839c(C53093b.class), interfaceC84103o0M18680a3, C84060e1.m264496c(), null, function13);
    }

    /* renamed from: A3, reason: from getter */
    public final ClientSideAnalytics getCompareActionSheetAnalytics() {
        return this.compareActionSheetAnalytics;
    }

    /* renamed from: B3, reason: from getter */
    public final LodgingCompareActionSheetItemTemplateFragment getCompareActionSheetItemTemplate() {
        return this.compareActionSheetItemTemplate;
    }

    /* renamed from: C3, reason: from getter */
    public final LodgingCompareActionSheetToolbarFragment getCompareActionSheetToolbar() {
        return this.compareActionSheetToolbar;
    }

    /* renamed from: D3, reason: from getter */
    public final EgdsFullScreenDialog getCompareTableDialog() {
        return this.compareTableDialog;
    }

    @NotNull
    /* renamed from: E3, reason: from getter */
    public final AbstractC74583o getExperimentProvider() {
        return this.experimentProvider;
    }

    /* renamed from: F3 */
    public final int m88647F3() {
        return this.height.getIntValue();
    }

    @NotNull
    /* renamed from: G3 */
    public final List<IndexedProperty> m88648G3() {
        return this.propertyList.getValue();
    }

    @NotNull
    /* renamed from: H3 */
    public final InterfaceC5625s0<Boolean> m88649H3() {
        return this.loadSpinner;
    }

    /* renamed from: I3, reason: from getter */
    public final int getMaxProperties() {
        return this.maxProperties;
    }

    @NotNull
    /* renamed from: J3, reason: from getter */
    public final C29766u0 getOnboardingController() {
        return this.onboardingController;
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC5597e0<Integer> m88652K3() {
        return this.revealedCardIndex;
    }

    @NotNull
    /* renamed from: L3 */
    public final InterfaceC5625s0<Boolean> m88653L3() {
        return this.srpScrollState;
    }

    @NotNull
    /* renamed from: M3 */
    public final InterfaceC5597e0<Boolean> m88654M3() {
        return this._loadSpinner;
    }

    /* renamed from: N3, reason: from getter */
    public final boolean getIsSwipeReveal() {
        return this.isSwipeReveal;
    }

    /* renamed from: O3 */
    public final boolean m88656O3(int index) {
        return index == this.selectedCardIndex && this.onboardingController.m88793c() > 0 && this.onboardingController.m88800j() && !this.onboardingController.m88794d() && this.onboardingController.getShowPeekFlag();
    }

    /* renamed from: P3 */
    public final boolean m88657P3(@NotNull String cardDataId) {
        Intrinsics.checkNotNullParameter(cardDataId, "cardDataId");
        if (getIsSwipeReveal()) {
            List<IndexedProperty> listM88648G3 = m88648G3();
            if ((listM88648G3 instanceof Collection) && listM88648G3.isEmpty()) {
                return false;
            }
            Iterator<T> it = listM88648G3.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(((IndexedProperty) it.next()).getCardDataId(), cardDataId)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: Q3 */
    public final boolean m88658Q3() {
        return this.isSwipeReveal;
    }

    /* renamed from: R3 */
    public final boolean m88659R3(AbstractC7937n1.a aVar) {
        return aVar.getData().getThreeDotsMenu() != null;
    }

    /* renamed from: S3 */
    public final void m88660S3() {
        Integer value = this.revealedCardIndex.getValue();
        if (value != null) {
            m88663V3(value.intValue());
        }
    }

    /* renamed from: T3 */
    public final void m88661T3(int index, @NotNull LodgingCardData card) {
        List<String> listM32364c;
        List<String> listM32364c2;
        Intrinsics.checkNotNullParameter(card, "card");
        if (getIsSwipeReveal()) {
            if (!m88657P3(card.getId())) {
                if (m88648G3().isEmpty()) {
                    InterfaceC74590v.a.m234672f(this.tracking, "HOT.SR.PROPERTY.COMPARISON.bottom.open", null, null, null, 14, null);
                }
                CardLinkData cardLink = card.getCardLink();
                if (cardLink != null && (listM32364c = cardLink.m32364c()) != null) {
                    Iterator<T> it = listM32364c.iterator();
                    while (it.hasNext()) {
                        m88684t3((String) it.next());
                    }
                }
                m88686u3(index, card);
                m88663V3(index);
                return;
            }
            m88669b4(card.getId());
            m88663V3(index);
            CardLinkData cardLink2 = card.getCardLink();
            if (cardLink2 != null && (listM32364c2 = cardLink2.m32364c()) != null) {
                Iterator<T> it4 = listM32364c2.iterator();
                while (it4.hasNext()) {
                    m88666Y3((String) it4.next());
                }
            }
            if (m88648G3().isEmpty()) {
                InterfaceC74590v.a.m234672f(this.tracking, "HOT.SR.PROPERTY.COMPARISON.bottom.close", null, null, null, 14, null);
            }
        }
    }

    /* renamed from: U3 */
    public final void m88662U3(int index) {
        this.selectedCardIndex = index;
    }

    /* renamed from: V3 */
    public final void m88663V3(int index) {
        Integer value = this.revealedCardIndex.getValue();
        if (value != null && value.intValue() == index) {
            InterfaceC74590v.a.m234672f(this.tracking, "HOT.SR.PROPERTY.COMPARISON.Swipe.close", null, null, null, 14, null);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        }
    }

    /* renamed from: W3 */
    public final void m88664W3(int index) {
        Integer value = this.revealedCardIndex.getValue();
        if (value != null && value.intValue() == index) {
            return;
        }
        m88660S3();
        InterfaceC74590v.a.m234672f(this.tracking, "HOT.SR.PROPERTY.COMPARISON.Swipe.open", null, null, null, 14, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(index, null), 3, null);
    }

    /* renamed from: X3 */
    public final boolean m88665X3() {
        return m88648G3().size() >= this.maxProperties;
    }

    /* renamed from: Y3 */
    public final void m88666Y3(String url) {
        Set<String> set;
        if (url == null || (set = this.sponsoredPropertyClickedBeacons) == null) {
            return;
        }
        set.remove(url);
    }

    /* renamed from: Z3 */
    public final void m88667Z3() {
        this.propertyList.setValue(C41063f.m123527n());
    }

    /* renamed from: a4 */
    public final boolean m88668a4(int index) {
        LodgingCardData data;
        IndexedProperty indexedProperty = (IndexedProperty) CollectionsKt.m123365x0(this.propertyList.getValue(), index);
        int i14 = 0;
        boolean zM32776g = (indexedProperty == null || (data = indexedProperty.getData()) == null) ? false : C7963u.m32776g(data);
        InterfaceC53449i1<List<IndexedProperty>> interfaceC53449i1 = this.propertyList;
        List<IndexedProperty> value = interfaceC53449i1.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            if (i14 != index) {
                arrayList.add(obj);
            }
            i14 = i15;
        }
        interfaceC53449i1.setValue(arrayList);
        return zM32776g;
    }

    /* renamed from: b4 */
    public final void m88669b4(String cardDataId) {
        CompareCheckBox.UncheckedAnalytics uncheckedAnalytics;
        LodgingCardCompareSection lodgingCardCompareSection;
        LodgingCardCompareSection.CompareAction compareAction;
        if (getIsSwipeReveal()) {
            List<IndexedProperty> value = this.propertyList.getValue();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                if (Intrinsics.m123810e(((IndexedProperty) obj).getCardDataId(), cardDataId)) {
                    arrayList2.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List<IndexedProperty> list = (List) pair.m122967a();
            List list2 = (List) pair.m122968b();
            InterfaceC53449i1<List<IndexedProperty>> interfaceC53449i1 = this.propertyList;
            List<IndexedProperty> value2 = interfaceC53449i1.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : value2) {
                if (!Intrinsics.m123810e(((IndexedProperty) obj2).getCardDataId(), cardDataId)) {
                    arrayList3.add(obj2);
                }
            }
            interfaceC53449i1.setValue(arrayList3);
            this.propertyList.setValue(list);
            IndexedProperty indexedProperty = (IndexedProperty) CollectionsKt.firstOrNull(list2);
            if (indexedProperty != null) {
                LodgingCard.CompareSection compareSection = indexedProperty.getData().getCompareSection();
                UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = null;
                CompareCheckBox compareCheckBox = (compareSection == null || (lodgingCardCompareSection = compareSection.getLodgingCardCompareSection()) == null || (compareAction = lodgingCardCompareSection.getCompareAction()) == null) ? null : compareAction.getCompareCheckBox();
                if (compareCheckBox != null && (uncheckedAnalytics = compareCheckBox.getUncheckedAnalytics()) != null) {
                    uisPrimeClientSideAnalytics = uncheckedAnalytics.getUisPrimeClientSideAnalytics();
                }
                m88682r4(C7963u.m32776g(indexedProperty.getData()), uisPrimeClientSideAnalytics);
            }
        }
    }

    /* renamed from: c4 */
    public final void m88670c4(LodgingCompareActionSheetFragment.CancelAction cancelAction) {
        this.cancelActionButton = cancelAction;
    }

    /* renamed from: d4 */
    public final void m88671d4(String str) {
        this.compareActionPrompt = str;
    }

    /* renamed from: e4 */
    public final void m88672e4(ClientSideAnalytics clientSideAnalytics) {
        this.compareActionSheetAnalytics = clientSideAnalytics;
    }

    /* renamed from: f4 */
    public final void m88673f4(LodgingCompareActionSheetItemTemplateFragment lodgingCompareActionSheetItemTemplateFragment) {
        this.compareActionSheetItemTemplate = lodgingCompareActionSheetItemTemplateFragment;
    }

    /* renamed from: g4 */
    public final void m88674g4(LodgingCompareActionSheetToolbarFragment lodgingCompareActionSheetToolbarFragment) {
        this.compareActionSheetToolbar = lodgingCompareActionSheetToolbarFragment;
    }

    /* renamed from: h4 */
    public final void m88675h4(@NotNull EgdsCardinalLocalizedText compareActionStatus) {
        Intrinsics.checkNotNullParameter(compareActionStatus, "compareActionStatus");
        this.compareActionStatus = compareActionStatus;
    }

    /* renamed from: i4 */
    public final void m88676i4(EgdsFullScreenDialog egdsFullScreenDialog) {
        this.compareTableDialog = egdsFullScreenDialog;
    }

    /* renamed from: j4 */
    public final void m88677j4(int i14) {
        this.height.setIntValue(i14);
    }

    /* renamed from: k4 */
    public final void m88678k4(List<IndexedProperty> list) {
        this.propertyList.setValue(list);
    }

    /* renamed from: l4 */
    public final void m88679l4(int i14) {
        this.maxProperties = i14;
    }

    /* renamed from: m4 */
    public final void m88680m4(@NotNull AbstractC7937n1.a lodgingCard, boolean isFeeInclusivePricing) {
        Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
        this.onboardingController.m88808r(isFeeInclusivePricing);
        this.onboardingController.m88813w(m88659R3(lodgingCard));
        if (lodgingCard.getData().getCompareSection() == null) {
            this.isSwipeReveal = false;
            return;
        }
        CompareCheckBox compareCheckBox = lodgingCard.getData().getCompareSection().getLodgingCardCompareSection().getCompareAction().getCompareCheckBox();
        if (!C41405k.m130399B(compareCheckBox != null ? compareCheckBox.getEgdsElementId() : null, "comparison_swipe", false, 2, null) || this.isSwipeReveal) {
            return;
        }
        this.isSwipeReveal = true;
    }

    /* renamed from: n4 */
    public final boolean m88681n4() {
        return getIsSwipeReveal() && this.onboardingController.m88799i() && !this.onboardingController.getIsThreeDotsMenuEnabled() && this.onboardingController.m88794d() && this.onboardingController.m88793c() > 0 && this.onboardingController.m88798h() && !this.onboardingController.m88797g();
    }

    /* renamed from: r4 */
    public final void m88682r4(boolean isAd, UisPrimeClientSideAnalytics analytics) {
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        Map<String, String> mapM244609E;
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c2;
        Map<String, String> mapM244609E2;
        if (isAd) {
            if (analytics == null || (listM120756c2 = analytics.m120756c()) == null || (mapM244609E2 = C77793n.m244609E(listM120756c2)) == null) {
                return;
            }
            InterfaceC74590v.a.m234672f(this.tracking, analytics.getReferrerId(), analytics.getLinkName(), null, mapM244609E2, 4, null);
            return;
        }
        if (analytics == null || (listM120756c = analytics.m120756c()) == null || (mapM244609E = C77793n.m244609E(listM120756c)) == null) {
            return;
        }
        InterfaceC74590v.a.m234672f(this.tracking, analytics.getReferrerId(), analytics.getLinkName(), null, mapM244609E, 4, null);
    }

    /* renamed from: s4 */
    public final Map<Integer, CompareActionStatusTemplate> m88683s4(EgdsCardinalLocalizedText compareActionStatus) {
        EgdsCardinalLocalizedText.AccessibilityTemplate accessibilityTemplate;
        CardinalTemplate cardinalTemplate;
        if (compareActionStatus == null) {
            return null;
        }
        HashMap map = new HashMap();
        int i14 = 0;
        for (Object obj : compareActionStatus.m88236e()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            EgdsCardinalLocalizedText.Template template = (EgdsCardinalLocalizedText.Template) obj;
            List<EgdsCardinalLocalizedText.AccessibilityTemplate> listM88232a = compareActionStatus.m88232a();
            String template2 = (listM88232a == null || (accessibilityTemplate = (EgdsCardinalLocalizedText.AccessibilityTemplate) CollectionsKt.m123365x0(listM88232a, i14)) == null || (cardinalTemplate = accessibilityTemplate.getCardinalTemplate()) == null) ? null : cardinalTemplate.getTemplate();
            Integer numValueOf = Integer.valueOf(i14);
            String strM130407J = C41405k.m130407J(template.getCardinalTemplate().getTemplate(), "${properties}", String.valueOf(i14), false, 4, null);
            String strM130407J2 = template2 != null ? C41405k.m130407J(template2, "${properties}", String.valueOf(i14), false, 4, null) : null;
            if (strM130407J2 == null) {
                strM130407J2 = "";
            }
            map.put(numValueOf, new CompareActionStatusTemplate(strM130407J2, strM130407J));
            i14 = i15;
        }
        return map;
    }

    /* renamed from: t3 */
    public final void m88684t3(String url) {
        Set<String> set;
        if (url == null || (set = this.sponsoredPropertyClickedBeacons) == null) {
            return;
        }
        set.add(url);
    }

    /* renamed from: t4 */
    public final void m88685t4(@NotNull Function0<Boolean> isSrpScrolling) {
        Boolean value;
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(isSrpScrolling, "isSrpScrolling");
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._srpScrollState;
        do {
            value = interfaceC5597e0.getValue();
            value.getClass();
            boolInvoke = isSrpScrolling.invoke();
            boolInvoke.booleanValue();
        } while (!interfaceC5597e0.compareAndSet(value, boolInvoke));
    }

    /* renamed from: u3 */
    public final void m88686u3(int index, LodgingCardData card) {
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        Map<String, String> mapM244609E;
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c2;
        Map<String, String> mapM244609E2;
        CompareCheckBox.CheckedAnalytics checkedAnalytics;
        LodgingCardCompareSection lodgingCardCompareSection;
        LodgingCardCompareSection.CompareAction compareAction;
        if (getIsSwipeReveal()) {
            ArrayList arrayList = new ArrayList();
            for (IndexedProperty indexedProperty : this.propertyList.getValue()) {
                if (indexedProperty.getIndex() == index) {
                    return;
                } else {
                    arrayList.add(indexedProperty);
                }
            }
            arrayList.add(new IndexedProperty(index, card.getId(), card));
            this.propertyList.setValue(arrayList);
            LodgingCard.CompareSection compareSection = card.getCompareSection();
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = null;
            CompareCheckBox compareCheckBox = (compareSection == null || (lodgingCardCompareSection = compareSection.getLodgingCardCompareSection()) == null || (compareAction = lodgingCardCompareSection.getCompareAction()) == null) ? null : compareAction.getCompareCheckBox();
            if (compareCheckBox != null && (checkedAnalytics = compareCheckBox.getCheckedAnalytics()) != null) {
                uisPrimeClientSideAnalytics = checkedAnalytics.getUisPrimeClientSideAnalytics();
            }
            if (C7963u.m32776g(card)) {
                if (uisPrimeClientSideAnalytics != null && (listM120756c2 = uisPrimeClientSideAnalytics.m120756c()) != null && (mapM244609E2 = C77793n.m244609E(listM120756c2)) != null) {
                    InterfaceC74590v.a.m234672f(this.tracking, uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), null, mapM244609E2, 4, null);
                }
            } else if (uisPrimeClientSideAnalytics != null && (listM120756c = uisPrimeClientSideAnalytics.m120756c()) != null && (mapM244609E = C77793n.m244609E(listM120756c)) != null) {
                InterfaceC74590v.a.m234672f(this.tracking, uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), null, mapM244609E, 4, null);
            }
            this.onboardingController.m88807q(true);
        }
    }

    /* renamed from: v3 */
    public final void m88687v3() {
        C31971a c31971a = C31971a.f120182a;
        CompareTableState compareTableStateM94670c = c31971a.m94670c();
        if (compareTableStateM94670c.getIsTableOpen()) {
            compareTableStateM94670c.m94680d(true);
            compareTableStateM94670c.m94679c(false);
        } else {
            if (!m88648G3().isEmpty()) {
                m88678k4(C41063f.m123527n());
            }
            this.revealedCardIndex.setValue(null);
            c31971a.m94671d();
        }
    }

    /* renamed from: w3 */
    public final String m88688w3() {
        if (m88648G3().size() == 1) {
            return this.compareActionPrompt;
        }
        Map<Integer, CompareActionStatusTemplate> mapM88689x3 = m88689x3();
        CompareActionStatusTemplate compareActionStatusTemplate = mapM88689x3 != null ? mapM88689x3.get(Integer.valueOf(m88648G3().size())) : null;
        if (compareActionStatusTemplate != null) {
            return compareActionStatusTemplate.getAccessibility();
        }
        return null;
    }

    /* renamed from: x3 */
    public final Map<Integer, CompareActionStatusTemplate> m88689x3() {
        return (Map) this.actionStatusTemplateMap.getValue();
    }

    /* renamed from: y3, reason: from getter */
    public final LodgingCompareActionSheetFragment.CancelAction getCancelActionButton() {
        return this.cancelActionButton;
    }

    /* renamed from: z3, reason: from getter */
    public final String getCompareActionPrompt() {
        return this.compareActionPrompt;
    }
}
