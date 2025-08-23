package wd2;

import af2.C0801u0;
import af2.GuestRatingSection;
import af2.SummarySection;
import af2.VendorIcon;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2789o3;
import androidx.compose.material.FractionalThreshold;
import androidx.compose.material.InterfaceC2717b4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cd2.AbstractC7918j1;
import cd2.C7957s1;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import cd2.LodgingPropertyListingScrollTracking;
import cd2.ShoppingJoinListActionsData;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.lodging.C9324R;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import dd2.C21631e;
import du3.C23268a;
import ed2.C24598f;
import fe2.LodgingPriceSectionData;
import ge.EgdsGraphicText;
import ge.EgdsStandardBadge;
import ge2.C29729c0;
import gs2.C30629i;
import hd2.C31853l;
import hd2.EnumC31842a;
import ie2.C34183h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ju3.C38171b;
import kb2.TripsSaveItemVM;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.ContextInput;
import md0.kb3;
import md0.lp0;
import md0.uq4;
import md0.vr0;
import md3.AbstractC52073a;
import oe2.C57401h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.C33529t;
import p396l2.C42759h;
import p415lq.UIGraphicFragment;
import p497oy.LocationInfo;
import p497oy.LodgingCard;
import p497oy.ProductCardOverLay;
import p497oy.ShoppingProductCardSheet;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.CustomAccessibilityAction;
import p659v1.InterfaceC77038w;
import p825zx.FunctionParams;
import p825zx.ShoppingInvokeFunction;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingOverlay;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import p825zx.ShoppingScrollsToView;
import pd2.C59948n;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qd2.C62268w;
import ql2.C62638s;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68180e;
import tc2.C72096b;
import tz2.AbstractC74583o;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import ud2.C75484a;
import vd2.C77701a;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import wd2.C79203e1;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zd2.LodgingLocationInfo;

/* compiled from: LodgingPropertyListingCompactCard.kt */
@Metadata(m122959d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aÈ\u0001\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b%\u0010&\u001ah\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0)H\u0003¢\u0006\u0004\b+\u0010,\u001aR\u00101\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010#2\u0006\u0010(\u001a\u00020'2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002¢\u0006\u0004\b1\u00102\u001ad\u00105\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\b\b\u0002\u0010*\u001a\u00020\u000f2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\u001a\u0013\u00109\u001a\u000208*\u000207H\u0000¢\u0006\u0004\b9\u0010:\u001a\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0019\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bD\u0010E\u001a\u0019\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bG\u0010H\u001a\u0013\u0010K\u001a\u00020J*\u00020IH\u0000¢\u0006\u0004\bK\u0010L\u001a\u0013\u0010O\u001a\u00020N*\u00020MH\u0000¢\u0006\u0004\bO\u0010P\u001a\u0013\u0010S\u001a\u00020R*\u00020QH\u0000¢\u0006\u0004\bS\u0010T\u001a\u0013\u0010W\u001a\u00020V*\u00020UH\u0000¢\u0006\u0004\bW\u0010X\u001a\u0013\u0010[\u001a\u00020Z*\u00020YH\u0000¢\u0006\u0004\b[\u0010\\\u001aÆ\u0001\u0010d\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\f\u0010`\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a2\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00172\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u000fH\u0003¢\u0006\u0004\bd\u0010e\u001aæ\u0001\u0010g\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0014\b\u0002\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00122\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0006H\u0001¢\u0006\u0004\bg\u0010h\u001aÜ\u0001\u0010i\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00172\u0006\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0006H\u0003¢\u0006\u0004\bi\u0010j\u001a+\u0010o\u001a\u00020k2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010n\u001a\u00020mH\u0002¢\u0006\u0004\bo\u0010p\u001a#\u0010q\u001a\u0004\u0018\u00010k2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010n\u001a\u00020mH\u0002¢\u0006\u0004\bq\u0010r\u001a!\u0010t\u001a\u00020s2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\bt\u0010u\u001aæ\u0001\u0010v\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u00122\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0014\b\u0002\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00122\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0006H\u0001¢\u0006\u0004\bv\u0010h\u001aK\u0010w\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0017H\u0003¢\u0006\u0004\bw\u0010x\u001a\u0017\u0010{\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020yH\u0003¢\u0006\u0004\b{\u0010|\u001a(\u0010\u007f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020}2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001a@\u0010\u0081\u0001\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0017H\u0007¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\"\u0010\u0083\u0001\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0085\u0001"}, m122960d2 = {"Lcd2/k;", "card", "Lcd2/u0;", "scrollTracking", "Landroidx/compose/ui/Modifier;", "modifier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lge2/c0;", "compareViewModel", "Lkotlin/Function0;", "", "lodgingCardDismissAction", "Loe2/h;", "quickPreviewViewModel", "", "isMapCard", "isTablet", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "Lkotlin/Function2;", "Ld1/g;", "onGlobalPosition", "targetIndex", "allowEmptyImage", "indexAmongCards", "V", "(Lcd2/k;Lcd2/u0;Landroidx/compose/ui/Modifier;ILge2/c0;Lkotlin/jvm/functions/Function0;Loe2/h;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;IZILandroidx/compose/runtime/a;III)V", "y0", "(Lge2/c0;)Z", "cardData", "onCompareChanged", "", "Lv1/e;", "t0", "(Lcd2/k;Lge2/c0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ljava/util/List;", "Ltz2/v;", "tracker", "Ln0/i1;", "isImageClicked", "B", "(Lcd2/k;Lcd2/u0;Ltz2/v;ILkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function0;", "Lzx/p;", "function", "Loy/c1$t0;", "shoppingInvokeFunctionParams", "s0", "(Lzx/p;Ljava/util/List;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Ltc2/b;", "analyticsData", "r0", "(Lcd2/k;Ltz2/v;Lcd2/u0;ILkotlin/jvm/functions/Function1;ZLtc2/b;)V", "Loy/c1$u0;", "Lzx/k0;", "I0", "(Loy/c1$u0;)Lzx/k0;", "Loy/c1$a;", "action", "Lzx/k0$b;", "z0", "(Loy/c1$a;)Lzx/k0$b;", "Lzx/k0$e;", "C0", "(Loy/c1$a;)Lzx/k0$e;", "Lzx/k0$d;", "B0", "(Loy/c1$a;)Lzx/k0$d;", "Lzx/k0$c;", "A0", "(Loy/c1$a;)Lzx/k0$c;", "Loy/c1$n;", "Lzx/s0$b;", "E0", "(Loy/c1$n;)Lzx/s0$b;", "Loy/c1$o;", "Lzx/w$b;", "D0", "(Loy/c1$o;)Lzx/w$b;", "Loy/wa;", "Lzx/d0;", "H0", "(Loy/wa;)Lzx/d0;", "Loy/me;", "Lzx/c0$b;", "F0", "(Loy/me;)Lzx/c0$b;", "Loy/me$b;", "Lzx/c0$c;", "G0", "(Loy/me$b;)Lzx/c0$c;", "draggableWidth", "onCardContentClick", "onCardImageClick", "customAccessibilityActions", "Landroidx/compose/material/o3;", "Lhd2/a;", "draggableCardState", "I", "(Lge2/c0;IILcd2/k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/material/o3;Lkotlin/jvm/functions/Function2;IIZLandroidx/compose/runtime/a;III)V", "imageOverlayContent", "e0", "(ILcd2/k;Landroidx/compose/ui/Modifier;Lge2/c0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZILandroidx/compose/runtime/a;III)V", "T", "(Lcd2/k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ILge2/c0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;IZILandroidx/compose/runtime/a;III)V", "", "propertyName", "Landroid/content/Context;", "context", "v0", "(Lge2/c0;Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "w0", "(Lge2/c0;Landroid/content/Context;)Ljava/lang/String;", "Lsb3/b;", "x0", "(Lge2/c0;Lcd2/k;Landroidx/compose/runtime/a;I)Lsb3/b;", "h0", "b0", "(Lcd2/k;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lzd2/a;", "locationInfo", "Q", "(Lzd2/a;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", "F", "(Lcd2/k;Lvj0/d;ZLandroidx/compose/runtime/a;I)V", "M", "(Lcd2/k;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "k0", "(Lcd2/k;ZLandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.e1 */
/* loaded from: classes19.dex */
public final class C79203e1 {

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$a */
    public static final class a implements Function1<C21631e, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f326229d;

        public a(C62638s c62638s) {
            this.f326229d = c62638s;
        }

        /* renamed from: a */
        public final void m249731a(C21631e signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f326229d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21631e c21631e) {
            m249731a(c21631e);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: wd2.e1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326230d;

        /* renamed from: e */
        public /* synthetic */ Object f326231e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f326232f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f326233g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f326234h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f326235i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f326232f = interfaceC77835d;
            this.f326233g = coroutineContext;
            this.f326234h = function1;
            this.f326235i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f326232f, this.f326233g, this.f326234h, this.f326235i, continuation);
            bVar.f326231e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326230d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f326231e;
            this.f326232f.subscribe(Reflection.m123839c(C21631e.class), interfaceC84103o0, this.f326233g, this.f326234h, this.f326235i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f326236d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f326237e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f326238f;

        /* renamed from: g */
        public final /* synthetic */ C29729c0 f326239g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f326240h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f326241i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326242j;

        /* renamed from: k */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f326243k;

        /* renamed from: l */
        public final /* synthetic */ int f326244l;

        /* renamed from: m */
        public final /* synthetic */ boolean f326245m;

        /* renamed from: n */
        public final /* synthetic */ int f326246n;

        /* compiled from: LodgingPropertyListingCompactCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.e1$c$a */
        public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f326247d;

            /* renamed from: e */
            public final /* synthetic */ C29729c0 f326248e;

            /* renamed from: f */
            public final /* synthetic */ LodgingCardData f326249f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326250g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(int i14, C29729c0 c29729c0, LodgingCardData lodgingCardData, Function1<? super AbstractC7918j1, Unit> function1) {
                this.f326247d = i14;
                this.f326248e = c29729c0;
                this.f326249f = lodgingCardData;
                this.f326250g = function1;
            }

            /* renamed from: a */
            public final void m249733a(Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
                int i15;
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                if ((i14 & 6) == 0) {
                    i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
                } else {
                    i15 = i14;
                }
                if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1797044448, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.DraggableCompactCardInSRP.<anonymous>.<anonymous> (LodgingPropertyListingCompactCard.kt:685)");
                }
                C79190c0.m249635u(modifier, this.f326247d, this.f326248e, this.f326249f, true, false, this.f326250g, interfaceC3048a, (i15 & 14) | 24576, 32);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m249733a(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, LodgingCardData lodgingCardData, Modifier modifier, C29729c0 c29729c0, Function0<Unit> function0, Function0<Unit> function02, Function1<? super AbstractC7918j1, Unit> function1, Function2<? super C21061g, ? super Integer, Unit> function2, int i15, boolean z14, int i16) {
            this.f326236d = i14;
            this.f326237e = lodgingCardData;
            this.f326238f = modifier;
            this.f326239g = c29729c0;
            this.f326240h = function0;
            this.f326241i = function02;
            this.f326242j = function1;
            this.f326243k = function2;
            this.f326244l = i15;
            this.f326245m = z14;
            this.f326246n = i16;
        }

        /* renamed from: a */
        public final void m249732a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2127795329, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.DraggableCompactCardInSRP.<anonymous> (LodgingPropertyListingCompactCard.kt:676)");
            }
            int i15 = this.f326236d;
            LodgingCardData lodgingCardData = this.f326237e;
            Modifier modifier = this.f326238f;
            C29729c0 c29729c0 = this.f326239g;
            Function0<Unit> function0 = this.f326240h;
            Function0<Unit> function02 = this.f326241i;
            Function1<AbstractC7918j1, Unit> function1 = this.f326242j;
            C79203e1.m249694h0(i15, lodgingCardData, modifier, c29729c0, function0, function02, function1, false, false, null, C76975c.m241308e(1797044448, true, new a(i15, c29729c0, lodgingCardData, function1), interfaceC3048a, 54), this.f326243k, this.f326244l, this.f326245m, this.f326246n, interfaceC3048a, 0, 6, 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249732a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingCompactCardKt$LodgingCompactCardContent$1$1", m123675f = "LodgingPropertyListingCompactCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.e1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326251d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f326252e;

        /* renamed from: f */
        public final /* synthetic */ TripsSaveItemVM f326253f;

        /* renamed from: g */
        public final /* synthetic */ LodgingCardData f326254g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC74589u interfaceC74589u, TripsSaveItemVM tripsSaveItemVM, LodgingCardData lodgingCardData, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f326252e = interfaceC74589u;
            this.f326253f = tripsSaveItemVM;
            this.f326254g = lodgingCardData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f326252e, this.f326253f, this.f326254g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326251d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C74588t.m234663a(this.f326252e, this.f326253f == null ? new AbstractC74587s.Visible("SaveTripItem::Data-Unavailable", null, 2, null) : new AbstractC74587s.Visible("SaveTripItem::Data-Available", null, 2, null));
            if (this.f326254g.m32555l() != null) {
                C74588t.m234663a(this.f326252e, new AbstractC74587s.Visible("SRP Lodging page load: Successful", null, 2, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f326255d;

        /* renamed from: e */
        public final /* synthetic */ float f326256e;

        public e(C3662g c3662g, float f14) {
            this.f326255d = c3662g;
            this.f326256e = f14;
        }

        /* renamed from: a */
        public final void m249734a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            constrainAs.m15651q(constrainAs.getParent().getStart(), this.f326255d.getTop(), this.f326255d.getStart(), this.f326255d.getBottom(), (16128 & 16) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 32) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 64) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 128) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15652s(companion.m15785a());
            constrainAs.m15655v(companion.m15790f(this.f326256e));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m249734a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$f */
    public static final class f implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f326257d = new f();

        /* renamed from: a */
        public final void m249735a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m249735a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.e1$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCardData f326258d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f326259e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f326260f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f326261g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326262h;

        /* renamed from: i */
        public final /* synthetic */ int f326263i;

        /* renamed from: j */
        public final /* synthetic */ int f326264j;

        /* compiled from: LodgingPropertyListingCompactCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.e1$g$a */
        public static final class a implements Function1<Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f326265d;

            public a(Function0<Unit> function0) {
                this.f326265d = function0;
            }

            /* renamed from: a */
            public final void m249737a(int i14) {
                C77701a.m243715b(i14);
                this.f326265d.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                m249737a(num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(LodgingCardData lodgingCardData, Modifier modifier, Function0<Unit> function0, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super AbstractC7918j1, Unit> function1, int i14, int i15) {
            this.f326258d = lodgingCardData;
            this.f326259e = modifier;
            this.f326260f = function0;
            this.f326261g = function3;
            this.f326262h = function1;
            this.f326263i = i14;
            this.f326264j = i15;
        }

        /* renamed from: a */
        public final void m249736a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-650125379, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactCardContent.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingCompactCard.kt:872)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ImageSection");
            LodgingCardData lodgingCardData = this.f326258d;
            Modifier modifier = this.f326259e;
            Function0<Unit> function0 = this.f326260f;
            Function3<Modifier, InterfaceC3048a, Integer, Unit> function3 = this.f326261g;
            Function1<AbstractC7918j1, Unit> function1 = this.f326262h;
            int i15 = this.f326263i;
            int i16 = this.f326264j;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(1861227964);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62268w.m193944A(true, lodgingCardData, modifier, (Function1) objMo12199O, function3, function1, i15, i16, null, interfaceC3048a, 6, 256);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249736a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f326266d;

        public h(C3662g c3662g) {
            this.f326266d = c3662g;
        }

        /* renamed from: a */
        public final void m249738a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            AbstractC3668j.HorizontalAnchor top = constrainAs.getParent().getTop();
            AbstractC3668j.HorizontalAnchor bottom = constrainAs.getParent().getBottom();
            constrainAs.m15651q(this.f326266d.getEnd(), top, constrainAs.getParent().getEnd(), bottom, (16128 & 16) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 32) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 64) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 128) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15652s(companion.m15788d());
            constrainAs.m15655v(companion.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m249738a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$i */
    public static final class i implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f326267d;

        public i(Function0<Unit> function0) {
            this.f326267d = function0;
        }

        /* renamed from: a */
        public final void m249739a() {
            this.f326267d.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m249739a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$j */
    public static final class j implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C29729c0 f326268d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f326269e;

        /* renamed from: f */
        public final /* synthetic */ Context f326270f;

        public j(C29729c0 c29729c0, LodgingCardData lodgingCardData, Context context) {
            this.f326268d = c29729c0;
            this.f326269e = lodgingCardData;
            this.f326270f = context;
        }

        /* renamed from: a */
        public final void m249740a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241632d0(semantics, C79203e1.m249722v0(this.f326268d, this.f326269e.getPropertyName(), this.f326270f));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m249740a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.e1$k */
    public static final class k implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C29729c0 f326271d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f326272e;

        /* renamed from: f */
        public final /* synthetic */ Context f326273f;

        /* renamed from: g */
        public final /* synthetic */ int f326274g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f326275h;

        /* renamed from: i */
        public final /* synthetic */ boolean f326276i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f326277j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC2006f1 f326278k;

        /* renamed from: l */
        public final /* synthetic */ boolean f326279l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326280m;

        /* renamed from: n */
        public final /* synthetic */ boolean f326281n;

        /* renamed from: o */
        public final /* synthetic */ int f326282o;

        /* renamed from: p */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f326283p;

        /* renamed from: q */
        public final /* synthetic */ boolean f326284q;

        /* compiled from: LodgingPropertyListingCompactCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.e1$k$a */
        public static final class a implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f326285d = new a();

            /* renamed from: a */
            public final void m249742a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241598D0(semantics, true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m249742a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: LodgingPropertyListingCompactCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.e1$k$b */
        public static final class b implements Function2<C21061g, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f326286d;

            /* renamed from: e */
            public final /* synthetic */ int f326287e;

            /* renamed from: f */
            public final /* synthetic */ Function2<C21061g, Integer, Unit> f326288f;

            /* JADX WARN: Multi-variable type inference failed */
            public b(int i14, int i15, Function2<? super C21061g, ? super Integer, Unit> function2) {
                this.f326286d = i14;
                this.f326287e = i15;
                this.f326288f = function2;
            }

            /* renamed from: a */
            public final void m249743a(long j14, int i14) {
                if (this.f326286d == this.f326287e) {
                    this.f326288f.invoke(C21061g.m61887d(j14), Integer.valueOf(i14));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g, Integer num) {
                m249743a(c21061g.getPackedValue(), num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public k(C29729c0 c29729c0, LodgingCardData lodgingCardData, Context context, int i14, Function0<Unit> function0, boolean z14, Function0<Unit> function02, InterfaceC2006f1 interfaceC2006f1, boolean z15, Function1<? super AbstractC7918j1, Unit> function1, boolean z16, int i15, Function2<? super C21061g, ? super Integer, Unit> function2, boolean z17) {
            this.f326271d = c29729c0;
            this.f326272e = lodgingCardData;
            this.f326273f = context;
            this.f326274g = i14;
            this.f326275h = function0;
            this.f326276i = z14;
            this.f326277j = function02;
            this.f326278k = interfaceC2006f1;
            this.f326279l = z15;
            this.f326280m = function1;
            this.f326281n = z16;
            this.f326282o = i15;
            this.f326283p = function2;
            this.f326284q = z17;
        }

        /* renamed from: a */
        public final void m249741a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsStandardBadge egdsStandardBadge;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1961702410, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactCardContent.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyListingCompactCard.kt:918)");
            }
            C29729c0 c29729c0 = this.f326271d;
            String string = (c29729c0 == null || !c29729c0.m88657P3(this.f326272e.getId())) ? null : this.f326273f.getResources().getString(C9324R.string.property_selected_accessibility);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
            interfaceC3048a.mo12271u(-1650503369);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = a.f326285d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7561E, false, (Function1) objMo12199O, 1, null), "DetailsSection");
            int i15 = this.f326274g;
            LodgingCardData lodgingCardData = this.f326272e;
            Function0<Unit> function0 = this.f326275h;
            boolean z14 = this.f326276i;
            Function0<Unit> function02 = this.f326277j;
            InterfaceC2006f1 interfaceC2006f1 = this.f326278k;
            boolean z15 = this.f326279l;
            Function1<AbstractC7918j1, Unit> function1 = this.f326280m;
            boolean z16 = this.f326281n;
            int i16 = this.f326282o;
            Function2<C21061g, Integer, Unit> function2 = this.f326283p;
            boolean z17 = this.f326284q;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            String str = string;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C34183h.m101843h(i15, lodgingCardData, function0, true, str, false, z14, function02, interfaceC3048a, 3072, 32);
            Modifier modifierM7347j = C1998d1.m7347j(companion, interfaceC2006f1);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            List<EgdsStandardBadge> listM32541G = lodgingCardData.m32541G();
            if (listM32541G == null || (egdsStandardBadge = (EgdsStandardBadge) CollectionsKt.firstOrNull(listM32541G)) == null || !z17) {
                egdsStandardBadge = null;
            }
            interfaceC3048a.mo12271u(1028931286);
            if (egdsStandardBadge != null) {
                if (!z14 || !Intrinsics.m123810e(egdsStandardBadge.getEgdsElementId(), "LONG_STAY_DISCOUNT_BADGE")) {
                    C24598f.m72670d(egdsStandardBadge, C1998d1.m7350m(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null), interfaceC3048a, 0, 0);
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048a.mo12271u(1028961182);
            boolean zMo12283y = interfaceC3048a.mo12283y(i15) | interfaceC3048a.mo12283y(i16) | interfaceC3048a.mo12268t(function2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new b(i15, i16, function2);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C79203e1.m249682b0(lodgingCardData, modifierM7352o, z14, z16, (Function2) objMo12199O2, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322589x0.getId()).isVariant1();
            interfaceC3048a.mo12271u(1861366845);
            if (!lodgingCardData.m32559p().isEmpty() && (zIsVariant1 || z15)) {
                C59948n.m187317s(lodgingCardData.m32559p(), lodgingCardData.getShoppingJoinListContainer(), lodgingCardData.m32538D(), true, null, function1, function0, interfaceC3048a, 3072, 16);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249741a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f326289d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C3673l0 c3673l0) {
            super(1);
            this.f326289d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f326289d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.e1$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f326290d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f326291e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f326292f;

        /* renamed from: g */
        public final /* synthetic */ LodgingCardData f326293g;

        /* renamed from: h */
        public final /* synthetic */ boolean f326294h;

        /* renamed from: i */
        public final /* synthetic */ boolean f326295i;

        /* renamed from: j */
        public final /* synthetic */ float f326296j;

        /* renamed from: k */
        public final /* synthetic */ Function0 f326297k;

        /* renamed from: l */
        public final /* synthetic */ C29729c0 f326298l;

        /* renamed from: m */
        public final /* synthetic */ Context f326299m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f326300n;

        /* renamed from: o */
        public final /* synthetic */ Function0 f326301o;

        /* renamed from: p */
        public final /* synthetic */ Function3 f326302p;

        /* renamed from: q */
        public final /* synthetic */ Function1 f326303q;

        /* renamed from: r */
        public final /* synthetic */ int f326304r;

        /* renamed from: s */
        public final /* synthetic */ int f326305s;

        /* renamed from: t */
        public final /* synthetic */ Function0 f326306t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC2006f1 f326307u;

        /* renamed from: v */
        public final /* synthetic */ boolean f326308v;

        /* renamed from: w */
        public final /* synthetic */ boolean f326309w;

        /* renamed from: x */
        public final /* synthetic */ int f326310x;

        /* renamed from: y */
        public final /* synthetic */ Function2 f326311y;

        /* renamed from: z */
        public final /* synthetic */ boolean f326312z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, LodgingCardData lodgingCardData, boolean z14, boolean z15, float f14, Function0 function02, C29729c0 c29729c0, Context context, Modifier modifier, Function0 function03, Function3 function3, Function1 function1, int i15, int i16, Function0 function04, InterfaceC2006f1 interfaceC2006f1, boolean z16, boolean z17, int i17, Function2 function2, boolean z18) {
            super(2);
            this.f326291e = constraintLayoutScope;
            this.f326292f = function0;
            this.f326293g = lodgingCardData;
            this.f326294h = z14;
            this.f326295i = z15;
            this.f326296j = f14;
            this.f326297k = function02;
            this.f326298l = c29729c0;
            this.f326299m = context;
            this.f326300n = modifier;
            this.f326301o = function03;
            this.f326302p = function3;
            this.f326303q = function1;
            this.f326304r = i15;
            this.f326305s = i16;
            this.f326306t = function04;
            this.f326307u = interfaceC2006f1;
            this.f326308v = z16;
            this.f326309w = z17;
            this.f326310x = i17;
            this.f326311y = function2;
            this.f326312z = z18;
            this.f326290d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f326291e.getHelpersHashCode();
            this.f326291e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f326291e;
            interfaceC3048a.mo12271u(-1862400040);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a.mo12271u(-337174727);
            if (!this.f326293g.getMediaSection().getGallery().m193929e().isEmpty() || this.f326294h || !this.f326295i) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-337169566);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(this.f326296j);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new e(c3662gM15584b, this.f326296j);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                interfaceC3048a.mo12271u(-337154292);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = f.f326257d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18436j.m46011a(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-650125379, true, new g(this.f326293g, this.f326300n, this.f326301o, this.f326302p, this.f326303q, this.f326304r, this.f326305s), interfaceC3048a, 54)), C77028m.m241498f(modifierM15580o, false, (Function1) objMo12199O2, 1, null), interfaceC3048a, EGDSCardContent.f272734d, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-337113434);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new h(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O3);
            interfaceC3048a.mo12271u(-337100203);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f326297k);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new i(this.f326297k);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15580o2, false, null, null, (Function0) objMo12199O4, 7, null);
            interfaceC3048a.mo12271u(-337098086);
            boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f326298l) | interfaceC3048a.mo12268t(this.f326293g) | interfaceC3048a.mo12203Q(this.f326299m);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new j(this.f326298l, this.f326293g, this.f326299m);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(-1961702410, true, new k(this.f326298l, this.f326293g, this.f326299m, this.f326304r, this.f326297k, this.f326295i, this.f326306t, this.f326307u, this.f326308v, this.f326303q, this.f326309w, this.f326310x, this.f326311y, this.f326312z), interfaceC3048a, 54), 2, null), C3519q2.m15206a(C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O5, 1, null), "HotelCompactCardContentTag"), interfaceC3048a, EGDSCardContent.f272734d, 0);
            interfaceC3048a.mo12262r();
            if (this.f326291e.getHelpersHashCode() != helpersHashCode) {
                this.f326292f.invoke();
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f326313d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C3673l0 c3673l0) {
            super(1);
            this.f326313d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f326313d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.e1$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f326314d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f326315e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f326316f;

        /* renamed from: g */
        public final /* synthetic */ float f326317g;

        /* renamed from: h */
        public final /* synthetic */ LodgingCardData f326318h;

        /* renamed from: i */
        public final /* synthetic */ C29729c0 f326319i;

        /* renamed from: j */
        public final /* synthetic */ int f326320j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f326321k;

        /* renamed from: l */
        public final /* synthetic */ View f326322l;

        /* renamed from: m */
        public final /* synthetic */ boolean f326323m;

        /* renamed from: n */
        public final /* synthetic */ float f326324n;

        /* renamed from: o */
        public final /* synthetic */ Modifier f326325o;

        /* renamed from: p */
        public final /* synthetic */ C3143y f326326p;

        /* renamed from: q */
        public final /* synthetic */ Function0 f326327q;

        /* renamed from: r */
        public final /* synthetic */ Function0 f326328r;

        /* renamed from: s */
        public final /* synthetic */ Function1 f326329s;

        /* renamed from: t */
        public final /* synthetic */ C2789o3 f326330t;

        /* renamed from: u */
        public final /* synthetic */ Function2 f326331u;

        /* renamed from: v */
        public final /* synthetic */ int f326332v;

        /* renamed from: w */
        public final /* synthetic */ int f326333w;

        /* renamed from: x */
        public final /* synthetic */ boolean f326334x;

        /* renamed from: y */
        public final /* synthetic */ InterfaceC53449i1 f326335y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, float f14, LodgingCardData lodgingCardData, C29729c0 c29729c0, int i15, InterfaceC84103o0 interfaceC84103o0, View view, boolean z14, float f15, Modifier modifier, C3143y c3143y, Function0 function02, Function0 function03, Function1 function1, C2789o3 c2789o3, Function2 function2, int i16, int i17, boolean z15, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f326315e = constraintLayoutScope;
            this.f326316f = function0;
            this.f326317g = f14;
            this.f326318h = lodgingCardData;
            this.f326319i = c29729c0;
            this.f326320j = i15;
            this.f326321k = interfaceC84103o0;
            this.f326322l = view;
            this.f326323m = z14;
            this.f326324n = f15;
            this.f326325o = modifier;
            this.f326326p = c3143y;
            this.f326327q = function02;
            this.f326328r = function03;
            this.f326329s = function1;
            this.f326330t = c2789o3;
            this.f326331u = function2;
            this.f326332v = i16;
            this.f326333w = i17;
            this.f326334x = z15;
            this.f326335y = interfaceC53449i1;
            this.f326314d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f326315e.getHelpersHashCode();
            this.f326315e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f326315e;
            interfaceC3048a.mo12271u(-311035935);
            C3662g c3662gM15583a = constraintLayoutScope.m15582q().m15583a();
            float f14 = this.f326317g;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-702767002);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = p.f326336d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            String id4 = this.f326318h.getId();
            boolean z14 = this.f326318h.getCompareSection() != null;
            C29729c0 c29729c0 = this.f326319i;
            interfaceC3048a.mo12271u(-702754820);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f326319i) | interfaceC3048a.mo12283y(this.f326320j) | interfaceC3048a.mo12268t(this.f326318h) | interfaceC3048a.mo12203Q(this.f326321k) | interfaceC3048a.mo12203Q(this.f326322l);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new q(this.f326326p, this.f326319i, this.f326320j, this.f326318h, this.f326321k, this.f326322l);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C31853l.m94505k(f14, modifierM15580o, id4, z14, c29729c0, (Function0) objMo12199O2, this.f326323m, interfaceC3048a, 0, 0);
            LodgingCardData lodgingCardData = this.f326318h;
            C29729c0 c29729c02 = this.f326319i;
            interfaceC3048a.mo12271u(-702728071);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f326319i) | interfaceC3048a.mo12283y(this.f326320j) | interfaceC3048a.mo12268t(this.f326318h) | interfaceC3048a.mo12203Q(this.f326322l);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new s(this.f326319i, this.f326320j, this.f326318h, this.f326322l);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            List listM249718t0 = C79203e1.m249718t0(lodgingCardData, c29729c02, (Function0) objMo12199O3, interfaceC3048a, 0);
            int iM114355d = C38171b.m114355d(this.f326324n);
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C3144z.m13102a(this.f326325o, this.f326326p), false, null, 3, null), "Draggable Compact Card");
            C29729c0 c29729c03 = this.f326319i;
            int i15 = this.f326320j;
            LodgingCardData lodgingCardData2 = this.f326318h;
            interfaceC3048a.mo12271u(-702705524);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f326319i) | interfaceC3048a.mo12283y(this.f326320j) | interfaceC3048a.mo12268t(this.f326327q);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new r(this.f326319i, this.f326320j, this.f326335y, this.f326327q);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C79203e1.m249660I(c29729c03, i15, iM114355d, lodgingCardData2, modifierM15206a, (Function0) objMo12199O4, this.f326328r, this.f326329s, listM249718t0, this.f326330t, this.f326331u, this.f326332v, this.f326333w, this.f326334x, interfaceC3048a, 0, 0, 0);
            interfaceC3048a.mo12262r();
            if (this.f326315e.getHelpersHashCode() != helpersHashCode) {
                this.f326316f.invoke();
            }
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$p */
    public static final class p implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final p f326336d = new p();

        /* renamed from: a */
        public final void m249744a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m249744a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$q */
    public static final class q implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3143y f326337d;

        /* renamed from: e */
        public final /* synthetic */ C29729c0 f326338e;

        /* renamed from: f */
        public final /* synthetic */ int f326339f;

        /* renamed from: g */
        public final /* synthetic */ LodgingCardData f326340g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f326341h;

        /* renamed from: i */
        public final /* synthetic */ View f326342i;

        /* compiled from: LodgingPropertyListingCompactCard.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingPropertyListingCompactCardKt$LodgingCompactCardView$4$2$1$1", m123675f = "LodgingPropertyListingCompactCard.kt", m123676l = {237}, m123677m = "invokeSuspend")
        /* renamed from: wd2.e1$q$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f326343d;

            /* renamed from: e */
            public final /* synthetic */ View f326344e;

            /* renamed from: f */
            public final /* synthetic */ C29729c0 f326345f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, C29729c0 c29729c0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f326344e = view;
                this.f326345f = c29729c0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f326344e, this.f326345f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f326343d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    this.f326343d = 1;
                    if (C84143y0.m264760b(Constants.REVIEWS_SCREEN_LOADING_ANIMATION_DURATION, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f326344e.announceForAccessibility(this.f326345f.m88688w3());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public q(C3143y c3143y, C29729c0 c29729c0, int i14, LodgingCardData lodgingCardData, InterfaceC84103o0 interfaceC84103o0, View view) {
            this.f326337d = c3143y;
            this.f326338e = c29729c0;
            this.f326339f = i14;
            this.f326340g = lodgingCardData;
            this.f326341h = interfaceC84103o0;
            this.f326342i = view;
        }

        /* renamed from: a */
        public final void m249745a() {
            try {
                this.f326337d.m13095g();
            } catch (IllegalStateException e14) {
                e14.printStackTrace();
            }
            this.f326338e.m88661T3(this.f326339f, this.f326340g);
            C84086k.m264625d(this.f326341h, null, null, new a(this.f326342i, this.f326338e, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m249745a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$r */
    public static final class r implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C29729c0 f326346d;

        /* renamed from: e */
        public final /* synthetic */ int f326347e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326348f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f326349g;

        public r(C29729c0 c29729c0, int i14, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
            this.f326346d = c29729c0;
            this.f326347e = i14;
            this.f326348f = interfaceC53449i1;
            this.f326349g = function0;
        }

        /* renamed from: a */
        public final void m249746a() {
            this.f326346d.m88662U3(this.f326347e);
            C77701a.m243715b(0);
            this.f326348f.setValue(Boolean.FALSE);
            this.f326349g.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m249746a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$s */
    public static final class s implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C29729c0 f326350d;

        /* renamed from: e */
        public final /* synthetic */ int f326351e;

        /* renamed from: f */
        public final /* synthetic */ LodgingCardData f326352f;

        /* renamed from: g */
        public final /* synthetic */ View f326353g;

        public s(C29729c0 c29729c0, int i14, LodgingCardData lodgingCardData, View view) {
            this.f326350d = c29729c0;
            this.f326351e = i14;
            this.f326352f = lodgingCardData;
            this.f326353g = view;
        }

        /* renamed from: a */
        public final void m249747a() {
            this.f326350d.m88661T3(this.f326351e, this.f326352f);
            this.f326353g.announceForAccessibility(this.f326350d.m88688w3());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m249747a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.e1$t */
    public static final class t implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f326354d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f326355e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f326356f;

        /* renamed from: g */
        public final /* synthetic */ C29729c0 f326357g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f326358h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f326359i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326360j;

        /* renamed from: k */
        public final /* synthetic */ boolean f326361k;

        /* renamed from: l */
        public final /* synthetic */ boolean f326362l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f326363m;

        /* renamed from: n */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f326364n;

        /* renamed from: o */
        public final /* synthetic */ int f326365o;

        /* renamed from: p */
        public final /* synthetic */ boolean f326366p;

        /* renamed from: q */
        public final /* synthetic */ int f326367q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f326368r;

        /* compiled from: LodgingPropertyListingCompactCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wd2.e1$t$a */
        public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f326369d;

            /* renamed from: e */
            public final /* synthetic */ C29729c0 f326370e;

            /* renamed from: f */
            public final /* synthetic */ LodgingCardData f326371f;

            /* renamed from: g */
            public final /* synthetic */ boolean f326372g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326373h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(int i14, C29729c0 c29729c0, LodgingCardData lodgingCardData, boolean z14, Function1<? super AbstractC7918j1, Unit> function1) {
                this.f326369d = i14;
                this.f326370e = c29729c0;
                this.f326371f = lodgingCardData;
                this.f326372g = z14;
                this.f326373h = function1;
            }

            /* renamed from: a */
            public final void m249753a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
                int i15;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 6) == 0) {
                    i15 = (interfaceC3048a.mo12268t(it) ? 4 : 2) | i14;
                } else {
                    i15 = i14;
                }
                if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1205247370, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactCardView.<anonymous>.<anonymous> (LodgingPropertyListingCompactCard.kt:300)");
                }
                C79190c0.m249635u(it, this.f326369d, this.f326370e, this.f326371f, true, this.f326372g, this.f326373h, interfaceC3048a, (i15 & 14) | 24576, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m249753a(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public t(int i14, LodgingCardData lodgingCardData, Modifier modifier, C29729c0 c29729c0, Function0<Unit> function0, Function0<Unit> function02, Function1<? super AbstractC7918j1, Unit> function1, boolean z14, boolean z15, Function0<Unit> function03, Function2<? super C21061g, ? super Integer, Unit> function2, int i15, boolean z16, int i16, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f326354d = i14;
            this.f326355e = lodgingCardData;
            this.f326356f = modifier;
            this.f326357g = c29729c0;
            this.f326358h = function0;
            this.f326359i = function02;
            this.f326360j = function1;
            this.f326361k = z14;
            this.f326362l = z15;
            this.f326363m = function03;
            this.f326364n = function2;
            this.f326365o = i15;
            this.f326366p = z16;
            this.f326367q = i16;
            this.f326368r = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m249750i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m249751k(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
            C77701a.m243715b(0);
            interfaceC53449i1.setValue(Boolean.FALSE);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m249752h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(276897163, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactCardView.<anonymous> (LodgingPropertyListingCompactCard.kt:281)");
            }
            int i15 = this.f326354d;
            LodgingCardData lodgingCardData = this.f326355e;
            Modifier modifier = this.f326356f;
            C29729c0 c29729c0 = this.f326357g;
            interfaceC3048a.mo12271u(-702660292);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f326358h);
            final Function0<Unit> function0 = this.f326358h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wd2.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79203e1.t.m249750i(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-702666126);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f326359i);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f326368r;
            final Function0<Unit> function03 = this.f326359i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: wd2.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79203e1.t.m249751k(interfaceC53449i1, function03);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Function1<AbstractC7918j1, Unit> function1 = this.f326360j;
            boolean z14 = this.f326361k;
            C79203e1.m249694h0(i15, lodgingCardData, modifier, c29729c0, function02, (Function0) objMo12199O2, function1, z14, this.f326362l, this.f326363m, C76975c.m241308e(1205247370, true, new a(this.f326354d, this.f326357g, this.f326355e, z14, function1), interfaceC3048a, 54), this.f326364n, this.f326365o, this.f326366p, this.f326367q, interfaceC3048a, 0, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249752h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$u */
    public static final class u implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f326374d;

        public u(String str) {
            this.f326374d = str;
        }

        /* renamed from: a */
        public final void m249754a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1936677126, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactSRPListItem.<anonymous>.<anonymous> (LodgingPropertyListingCompactCard.kt:733)");
            }
            C18436j.m46015e(this.f326374d, C3519q2.m15206a(Modifier.INSTANCE, "CompactCardFeatureHeaderTestTag"), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249754a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$v */
    public static final class v implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCardData f326375d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f326376e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326377f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f326378g;

        /* JADX WARN: Multi-variable type inference failed */
        public v(LodgingCardData lodgingCardData, Modifier modifier, Function1<? super AbstractC7918j1, Unit> function1, Function0<Unit> function0) {
            this.f326375d = lodgingCardData;
            this.f326376e = modifier;
            this.f326377f = function1;
            this.f326378g = function0;
        }

        /* renamed from: a */
        public final void m249755a(InterfaceC2035o1 EGDSCard, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSCard, "$this$EGDSCard");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(845174601, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactSRPListItem.<anonymous> (LodgingPropertyListingCompactCard.kt:759)");
            }
            C59948n.m187317s(this.f326375d.m32559p(), this.f326375d.getShoppingJoinListContainer(), this.f326375d.m32538D(), true, this.f326376e, this.f326377f, this.f326378g, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m249755a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.e1$w */
    public static final class w implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCardData f326379d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f326380e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f326381f;

        /* renamed from: g */
        public final /* synthetic */ boolean f326382g;

        /* renamed from: h */
        public final /* synthetic */ boolean f326383h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f326384i;

        /* renamed from: j */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f326385j;

        /* renamed from: k */
        public final /* synthetic */ int f326386k;

        /* renamed from: l */
        public final /* synthetic */ C29729c0 f326387l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326388m;

        /* renamed from: n */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f326389n;

        /* renamed from: o */
        public final /* synthetic */ int f326390o;

        /* renamed from: p */
        public final /* synthetic */ boolean f326391p;

        /* renamed from: q */
        public final /* synthetic */ int f326392q;

        /* JADX WARN: Multi-variable type inference failed */
        public w(LodgingCardData lodgingCardData, Function0<Unit> function0, Function0<Unit> function02, boolean z14, boolean z15, Function0<Unit> function03, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, C29729c0 c29729c0, Function1<? super AbstractC7918j1, Unit> function1, Function2<? super C21061g, ? super Integer, Unit> function2, int i15, boolean z16, int i16) {
            this.f326379d = lodgingCardData;
            this.f326380e = function0;
            this.f326381f = function02;
            this.f326382g = z14;
            this.f326383h = z15;
            this.f326384i = function03;
            this.f326385j = function3;
            this.f326386k = i14;
            this.f326387l = c29729c0;
            this.f326388m = function1;
            this.f326389n = function2;
            this.f326390o = i15;
            this.f326391p = z16;
            this.f326392q = i16;
        }

        /* renamed from: a */
        public final void m249756a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(410918162, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LodgingCompactSRPListItem.<anonymous> (LodgingPropertyListingCompactCard.kt:740)");
            }
            C79203e1.m249672T(this.f326379d, null, this.f326380e, this.f326381f, this.f326382g, this.f326383h, this.f326384i, this.f326385j, this.f326386k, this.f326387l, this.f326388m, this.f326389n, this.f326390o, this.f326391p, this.f326392q, interfaceC3048a, 0, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m249756a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay m249645A0(LodgingCard.Action action) {
        LodgingCard.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay();
        if (onShoppingNavigateToOverlay != null) {
            return new ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay("", new ShoppingNavigateToOverlay(onShoppingNavigateToOverlay.getActionId(), new ShoppingNavigateToOverlay.Analytics("", new ClientSideAnalytics(onShoppingNavigateToOverlay.getAnalytics().getClientSideAnalytics().getLinkName(), onShoppingNavigateToOverlay.getAnalytics().getClientSideAnalytics().getReferrerId(), onShoppingNavigateToOverlay.getAnalytics().getClientSideAnalytics().getEventType())), onShoppingNavigateToOverlay.getAccessibility(), onShoppingNavigateToOverlay.getOverlayId()));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01ed A[PHI: r3
  0x01ed: PHI (r3v34 n0.i1<java.lang.Boolean>) = (r3v31 n0.i1<java.lang.Boolean>), (r3v35 n0.i1<java.lang.Boolean>) binds: [B:83:0x01eb, B:79:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021d  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function0<kotlin.Unit> m249646B(final cd2.LodgingCardData r25, final cd2.LodgingPropertyListingScrollTracking r26, final tz2.InterfaceC74590v r27, final int r28, final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r29, kotlin.InterfaceC53449i1<java.lang.Boolean> r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249646B(cd2.k, cd2.u0, tz2.v, int, kotlin.jvm.functions.Function1, n0.i1, androidx.compose.runtime.a, int, int):kotlin.jvm.functions.Function0");
    }

    /* renamed from: B0 */
    public static final ShoppingProductJoinListContainer.OnShoppingNavigateToURI m249647B0(LodgingCard.Action action) {
        LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI = action.getOnShoppingNavigateToURI();
        if (onShoppingNavigateToURI == null) {
            return null;
        }
        String accessibility = onShoppingNavigateToURI.getAccessibility();
        String actionId = onShoppingNavigateToURI.getActionId();
        ShoppingNavigateToURI.Analytics analytics = new ShoppingNavigateToURI.Analytics("", onShoppingNavigateToURI.getAnalytics().getClientSideAnalytics());
        ShoppingNavigateToURI.Resource resource = new ShoppingNavigateToURI.Resource("", onShoppingNavigateToURI.getResource().getValue(), null);
        uq4 target = onShoppingNavigateToURI.getTarget();
        LodgingCard.Event event = onShoppingNavigateToURI.getEvent();
        return new ShoppingProductJoinListContainer.OnShoppingNavigateToURI("", new ShoppingNavigateToURI(accessibility, actionId, analytics, resource, target, event != null ? m249651D0(event) : null));
    }

    /* renamed from: C */
    public static final Unit m249648C(LodgingCardData lodgingCardData, InterfaceC74590v interfaceC74590v, LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking, int i14, Function1 function1, InterfaceC53449i1 interfaceC53449i1, C72096b c72096b, String str) {
        m249714r0(lodgingCardData, interfaceC74590v, lodgingPropertyListingScrollTracking, i14, function1, ((Boolean) interfaceC53449i1.getValue()).booleanValue(), c72096b);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final ShoppingProductJoinListContainer.OnShoppingScrollsToView m249649C0(LodgingCard.Action action) {
        LodgingCard.OnShoppingScrollsToView onShoppingScrollsToView = action.getOnShoppingScrollsToView();
        if (onShoppingScrollsToView == null) {
            return null;
        }
        String actionId = onShoppingScrollsToView.getActionId();
        ShoppingScrollsToView.Analytics analytics = new ShoppingScrollsToView.Analytics("", onShoppingScrollsToView.getAnalytics().getClientSideAnalytics());
        LodgingCard.Event1 event = onShoppingScrollsToView.getEvent();
        return new ShoppingProductJoinListContainer.OnShoppingScrollsToView("", new ShoppingScrollsToView("", actionId, analytics, event != null ? m249653E0(event) : null, onShoppingScrollsToView.getTargetRef()));
    }

    /* renamed from: D */
    public static final Unit m249650D(LodgingCardData lodgingCardData, InterfaceC74590v interfaceC74590v, Function1 function1, ShoppingInvokeFunction function) {
        Intrinsics.checkNotNullParameter(function, "function");
        m249716s0(function, lodgingCardData.m32538D(), interfaceC74590v, function1);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: D0 */
    public static final ShoppingNavigateToURI.Event m249651D0(@NotNull LodgingCard.Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return new ShoppingNavigateToURI.Event("", event.getClickStreamEventFragment());
    }

    /* renamed from: E */
    public static final Unit m249652E(LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking, int i14, LodgingCardData lodgingCardData, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC53449i1 interfaceC53449i1, C72096b c72096b) {
        lodgingPropertyListingScrollTracking.m32800e(Integer.valueOf(i14));
        if (lodgingCardData.getClickActionId() != null) {
            interfaceC77835d.publish(new C21631e(lodgingCardData.getClickActionId()));
        } else {
            m249714r0(lodgingCardData, interfaceC74590v, lodgingPropertyListingScrollTracking, i14, function1, ((Boolean) interfaceC53449i1.getValue()).booleanValue(), c72096b);
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: E0 */
    public static final ShoppingScrollsToView.Event m249653E0(@NotNull LodgingCard.Event1 event1) {
        Intrinsics.checkNotNullParameter(event1, "<this>");
        return new ShoppingScrollsToView.Event("", event1.getClickStreamEventFragment());
    }

    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean, int] */
    /* renamed from: F */
    public static final void m249654F(final LodgingCardData lodgingCardData, final InterfaceC77835d interfaceC77835d, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        ?? r44;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(904948861);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(904948861, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.CardSummarySection (LodgingPropertyListingCompactCard.kt:1261)");
            }
            Iterator it4 = lodgingCardData.m32542H().iterator();
            while (it4.hasNext()) {
                SummarySection summarySection = (SummarySection) it4.next();
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i18));
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                VendorIcon vendorIcon = summarySection.getVendorIcon();
                interfaceC3048aMo12172C.mo12271u(1087933715);
                if (vendorIcon == null) {
                    it = it4;
                    i16 = i15;
                    r44 = 0;
                } else {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    it = it4;
                    r44 = 0;
                    i16 = i15;
                    C18399a0.m45666b(new AbstractC62206h.Remote(vendorIcon.getUrl(), false, null, false, 14, null), C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i18), 7, null), vendorIcon.getDescription(), new AbstractC62205g.FillMaxWidth(0.15f), null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8112);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                GuestRatingSection guestRatingSection = summarySection.getGuestRatingSection();
                interfaceC3048aMo12172C.mo12271u(1087948054);
                if (guestRatingSection == null) {
                    i17 = i16;
                } else {
                    Modifier modifierM2575N = C0801u0.m2575N(r44, interfaceC3048aMo12172C, r44, 1);
                    interfaceC3048aMo12172C.mo12271u(826158692);
                    i17 = i16;
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((i17 & 14) == 4 ? true : r44) | ((i17 & 896) != 256 ? r44 : true);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: wd2.x0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C79203e1.m249656G(interfaceC77835d, lodgingCardData, z14, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C0801u0.m2594s(guestRatingSection, null, modifierM2575N, true, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 3072, 18);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                i15 = i17;
                it4 = it;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79203e1.m249658H(lodgingCardData, interfaceC77835d, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: F0 */
    public static final ShoppingOverlay.OnEGDSSheet m249655F0(@NotNull ShoppingProductCardSheet shoppingProductCardSheet) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(shoppingProductCardSheet, "<this>");
        String closeText = shoppingProductCardSheet.getCloseText();
        String closeAccessibility = shoppingProductCardSheet.getCloseAccessibility();
        ShoppingOverlay.CloseAnalytics closeAnalytics = new ShoppingOverlay.CloseAnalytics("", new ClientSideAnalytics(shoppingProductCardSheet.getCloseAnalytics().getLinkName(), shoppingProductCardSheet.getCloseAnalytics().getReferrerId(), shoppingProductCardSheet.getCloseAnalytics().getEventType()));
        lp0 sheetType = shoppingProductCardSheet.getSheetType();
        List<ShoppingProductCardSheet.SheetType> listM183781e = shoppingProductCardSheet.m183781e();
        if (listM183781e != null) {
            List<ShoppingProductCardSheet.SheetType> list = listM183781e;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m249657G0((ShoppingProductCardSheet.SheetType) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new ShoppingOverlay.OnEGDSSheet(closeText, closeAccessibility, closeAnalytics, sheetType, arrayList);
    }

    /* renamed from: G */
    public static final Unit m249656G(InterfaceC77835d interfaceC77835d, LodgingCardData lodgingCardData, boolean z14, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC77835d.publish(new C7957s1("ShoppingJoinListOverlaysContainer_ShowDisclaimer", new ShoppingJoinListActionsData(it, lodgingCardData, true, z14)));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: G0 */
    public static final ShoppingOverlay.SheetType m249657G0(@NotNull ShoppingProductCardSheet.SheetType sheetType) {
        Intrinsics.checkNotNullParameter(sheetType, "<this>");
        return new ShoppingOverlay.SheetType(sheetType.getSheetType(), sheetType.getViewSize(), "");
    }

    /* renamed from: H */
    public static final Unit m249658H(LodgingCardData lodgingCardData, InterfaceC77835d interfaceC77835d, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249654F(lodgingCardData, interfaceC77835d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H0 */
    public static final ShoppingOverlayContainer m249659H0(@NotNull ProductCardOverLay productCardOverLay) {
        Intrinsics.checkNotNullParameter(productCardOverLay, "<this>");
        String contentId = productCardOverLay.getContentId();
        String overlayId = productCardOverLay.getOverlayId();
        ShoppingProductCardSheet shoppingProductCardSheet = productCardOverLay.getOverlay().getShoppingProductCardSheet();
        return new ShoppingOverlayContainer("", contentId, overlayId, new ShoppingOverlayContainer.Overlay("", new ShoppingOverlay("", shoppingProductCardSheet != null ? m249655F0(shoppingProductCardSheet) : null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fd  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249660I(final ge2.C29729c0 r28, final int r29, final int r30, final cd2.LodgingCardData r31, final androidx.compose.p019ui.Modifier r32, final kotlin.jvm.functions.Function0<kotlin.Unit> r33, final kotlin.jvm.functions.Function0<kotlin.Unit> r34, final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r35, final java.util.List<p659v1.CustomAccessibilityAction> r36, final androidx.compose.material.C2789o3<hd2.EnumC31842a> r37, final kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r38, final int r39, final int r40, boolean r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249660I(ge2.c0, int, int, cd2.k, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.util.List, androidx.compose.material.o3, kotlin.jvm.functions.Function2, int, int, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    @NotNull
    /* renamed from: I0 */
    public static final ShoppingProductJoinListContainer m249661I0(@NotNull LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(shoppingJoinListContainer, "<this>");
        List<LodgingCard.Action> listM183125a = shoppingJoinListContainer.m183125a();
        ArrayList arrayList2 = null;
        if (listM183125a != null) {
            List<LodgingCard.Action> list = listM183125a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (LodgingCard.Action action : list) {
                arrayList.add(new ShoppingProductJoinListContainer.Action("", m249645A0(action), m249647B0(action), m249649C0(action), m249730z0(action)));
            }
        } else {
            arrayList = null;
        }
        List<LodgingCard.Overlay> listM183126b = shoppingJoinListContainer.m183126b();
        if (listM183126b != null) {
            List<LodgingCard.Overlay> list2 = listM183126b;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(new ShoppingProductJoinListContainer.Overlay("", m249659H0(((LodgingCard.Overlay) it.next()).getProductCardOverLay())));
            }
        }
        return new ShoppingProductJoinListContainer(arrayList, arrayList2);
    }

    /* renamed from: J */
    public static final Unit m249662J(C29729c0 c29729c0, int i14) {
        c29729c0.m88664W3(i14);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m249663K(C29729c0 c29729c0, int i14) {
        c29729c0.m88663V3(i14);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m249664L(C29729c0 c29729c0, int i14, int i15, LodgingCardData lodgingCardData, Modifier modifier, Function0 function0, Function0 function02, Function1 function1, List list, C2789o3 c2789o3, Function2 function2, int i16, int i17, boolean z14, int i18, int i19, int i24, InterfaceC3048a interfaceC3048a, int i25) {
        m249660I(c29729c0, i14, i15, lodgingCardData, modifier, function0, function02, function1, list, c2789o3, function2, i16, i17, z14, interfaceC3048a, C53512x1.m167679a(i18 | 1), C53512x1.m167679a(i19), i24);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0228  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249665M(@org.jetbrains.annotations.NotNull final cd2.LodgingCardData r25, boolean r26, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249665M(cd2.k, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m249666N(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m249667O(Function2 function2, AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC9428u1.LeadPriceGloballyPositioned) {
            AbstractC9428u1.LeadPriceGloballyPositioned leadPriceGloballyPositioned = (AbstractC9428u1.LeadPriceGloballyPositioned) it;
            function2.invoke(C21061g.m61887d(leadPriceGloballyPositioned.getOffset()), Integer.valueOf(leadPriceGloballyPositioned.getHeight()));
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m249668P(LodgingCardData lodgingCardData, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249665M(lodgingCardData, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m249669Q(final LodgingLocationInfo lodgingLocationInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ArrayList arrayList;
        C18518c c18518c;
        String str;
        int i16;
        InterfaceC3070c.Companion companion;
        int i17;
        ArrayList arrayList2;
        Modifier.Companion companion2;
        EgdsGraphicText egdsGraphicText;
        EgdsGraphicText egdsGraphicText2;
        EgdsGraphicText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2053977007);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingLocationInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2053977007, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LocationInfo (LodgingPropertyListingCompactCard.kt:1212)");
            }
            LocationInfo.PrimaryText primaryText = lodgingLocationInfo.getPrimaryText();
            Icon icon = (primaryText == null || (egdsGraphicText2 = primaryText.getEgdsGraphicText()) == null || (graphic = egdsGraphicText2.getGraphic()) == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
            LocationInfo.PrimaryText primaryText2 = lodgingLocationInfo.getPrimaryText();
            String text = (primaryText2 == null || (egdsGraphicText = primaryText2.getEgdsGraphicText()) == null) ? null : egdsGraphicText.getText();
            List<String> listM273452b = lodgingLocationInfo.m273452b();
            if (listM273452b != null) {
                List<String> list = listM273452b;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add((String) it.next());
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c2.m48112A5(interfaceC3048aMo12172C, i18));
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(companion4, true, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            final C62959d c62959dM195969j = icon != null ? C62963h.m195969j(icon, null, null, 3, null) : null;
            interfaceC3048aMo12172C.mo12271u(1135869930);
            if (c62959dM195969j == null) {
                str = text;
                arrayList2 = arrayList;
                companion = companion3;
                c18518c = c18518c2;
                i17 = 0;
                i16 = i18;
                companion2 = companion4;
            } else {
                interfaceC3048aMo12172C.mo12271u(1267870380);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c62959dM195969j);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: wd2.z0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C79203e1.m249670R(c62959dM195969j, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                c18518c = c18518c2;
                str = text;
                i16 = i18;
                companion = companion3;
                i17 = 0;
                arrayList2 = arrayList;
                companion2 = companion4;
                C62963h.m195963d(C77028m.m241498f(companion4, false, (Function1) objMo12199O, 1, null), c62959dM195969j, null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion.m12808k(), interfaceC3048aMo12172C, i17);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1267881914);
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion2, "SRPCardAmenityText"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 28032, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1267893758);
            if (arrayList2 != null) {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    C18465v0.m46468a((String) it4.next(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "SRPCardAmenityText"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 28032, 32);
                }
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79203e1.m249671S(lodgingLocationInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m249670R(C62959d c62959d, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String contentDescription = c62959d.getContentDescription();
        if (contentDescription == null) {
            contentDescription = "";
        }
        C77035t.m241632d0(semantics, contentDescription);
        C77035t.m241666u0(semantics, "SRPCardAmenityIcon");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m249671S(LodgingLocationInfo lodgingLocationInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249669Q(lodgingLocationInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249672T(final cd2.LodgingCardData r33, androidx.compose.p019ui.Modifier r34, final kotlin.jvm.functions.Function0<kotlin.Unit> r35, final kotlin.jvm.functions.Function0<kotlin.Unit> r36, final boolean r37, final boolean r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, final kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, final int r41, final ge2.C29729c0 r42, final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r43, final kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r44, final int r45, boolean r46, final int r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249672T(cd2.k, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, int, ge2.c0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, int, boolean, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m249673U(LodgingCardData lodgingCardData, Modifier modifier, Function0 function0, Function0 function02, boolean z14, boolean z15, Function0 function03, Function3 function3, int i14, C29729c0 c29729c0, Function1 function1, Function2 function2, int i15, boolean z16, int i16, int i17, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m249672T(lodgingCardData, modifier, function0, function02, z14, z15, function03, function3, i14, c29729c0, function1, function2, i15, z16, i16, interfaceC3048a, C53512x1.m167679a(i17 | 1), C53512x1.m167679a(i18), i19);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* JADX WARN: Type inference failed for: r14v9, types: [androidx.compose.ui.c$c, java.lang.Object, l2.d, n0.r2] */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249674V(@org.jetbrains.annotations.NotNull final cd2.LodgingCardData r47, @org.jetbrains.annotations.NotNull final cd2.LodgingPropertyListingScrollTracking r48, androidx.compose.p019ui.Modifier r49, final int r50, final ge2.C29729c0 r51, kotlin.jvm.functions.Function0<kotlin.Unit> r52, oe2.C57401h r53, boolean r54, boolean r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r56, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r57, int r58, boolean r59, int r60, androidx.compose.runtime.InterfaceC3048a r61, final int r62, final int r63, final int r64) {
        /*
            Method dump skipped, instructions count: 1675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249674V(cd2.k, cd2.u0, androidx.compose.ui.Modifier, int, ge2.c0, kotlin.jvm.functions.Function0, oe2.h, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, int, boolean, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m249675W(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final InterfaceC2717b4 m249676X(EnumC31842a enumC31842a, EnumC31842a enumC31842a2) {
        Intrinsics.checkNotNullParameter(enumC31842a, "<unused var>");
        Intrinsics.checkNotNullParameter(enumC31842a2, "<unused var>");
        return new FractionalThreshold(0.45f);
    }

    /* renamed from: Y */
    public static final Unit m249677Y(LodgingCardData lodgingCardData, LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking, Modifier modifier, int i14, C29729c0 c29729c0, Function0 function0, C57401h c57401h, boolean z14, boolean z15, Function1 function1, Function2 function2, int i15, boolean z16, int i16, int i17, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m249674V(lodgingCardData, lodgingPropertyListingScrollTracking, modifier, i14, c29729c0, function0, c57401h, z14, z15, function1, function2, i15, z16, i16, interfaceC3048a, C53512x1.m167679a(i17 | 1), C53512x1.m167679a(i18), i19);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m249678Z(InterfaceC53449i1 interfaceC53449i1, LodgingCardData lodgingCardData, AbstractC74583o abstractC74583o, C57401h c57401h, ContextInput contextInput, int i14, Function1 function1, InterfaceC77835d interfaceC77835d, Function0 function0) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        List<Image> listM32562s = lodgingCardData.m32562s();
        if ((listM32562s != null ? listM32562s.size() : 0) > 1) {
            abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322594y0.getId());
            c57401h.m179262I3(lodgingCardData, contextInput, Integer.valueOf(i14));
            function1.invoke(new AbstractC7918j1.t(lodgingCardData));
            C30629i.m91466a(interfaceC77835d);
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m249680a0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c7  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249682b0(final cd2.LodgingCardData r27, androidx.compose.p019ui.Modifier r28, final boolean r29, final boolean r30, final kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249682b0(cd2.k, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m249684c0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m249686d0(LodgingCardData lodgingCardData, Modifier modifier, boolean z14, boolean z15, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249682b0(lodgingCardData, modifier, z14, z15, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0135  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249688e0(final int r33, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r34, androidx.compose.p019ui.Modifier r35, final ge2.C29729c0 r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r39, boolean r40, boolean r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r44, int r45, boolean r46, final int r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249688e0(int, cd2.k, androidx.compose.ui.Modifier, ge2.c0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, int, boolean, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m249690f0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m249692g0(int i14, LodgingCardData lodgingCardData, Modifier modifier, C29729c0 c29729c0, Function0 function0, Function0 function02, Function1 function1, boolean z14, boolean z15, Function0 function03, Function3 function3, Function2 function2, int i15, boolean z16, int i16, int i17, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m249688e0(i14, lodgingCardData, modifier, c29729c0, function0, function02, function1, z14, z15, function03, function3, function2, i15, z16, i16, interfaceC3048a, C53512x1.m167679a(i17 | 1), C53512x1.m167679a(i18), i19);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249694h0(final int r32, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r33, androidx.compose.p019ui.Modifier r34, final ge2.C29729c0 r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r38, boolean r39, boolean r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r43, int r44, boolean r45, final int r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79203e1.m249694h0(int, cd2.k, androidx.compose.ui.Modifier, ge2.c0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, int, boolean, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i0 */
    public static final Unit m249696i0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m249698j0(int i14, LodgingCardData lodgingCardData, Modifier modifier, C29729c0 c29729c0, Function0 function0, Function0 function02, Function1 function1, boolean z14, boolean z15, Function0 function03, Function3 function3, Function2 function2, int i15, boolean z16, int i16, int i17, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m249694h0(i14, lodgingCardData, modifier, c29729c0, function0, function02, function1, z14, z15, function03, function3, function2, i15, z16, i16, interfaceC3048a, C53512x1.m167679a(i17 | 1), C53512x1.m167679a(i18), i19);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m249700k0(final LodgingCardData lodgingCardData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-129813647);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-129813647, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.LongStayBadge (LodgingPropertyListingCompactCard.kt:1351)");
            }
            LodgingPriceSectionData priceSectionData = lodgingCardData.getPriceSectionData();
            EgdsStandardBadge standardBadge = priceSectionData != null ? priceSectionData.getStandardBadge() : null;
            if (standardBadge != null && (!z14 || !Intrinsics.m123810e(standardBadge.getEgdsElementId(), "LONG_STAY_DISCOUNT_BADGE"))) {
                C24598f.m72670d(standardBadge, null, interfaceC3048aMo12172C, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79203e1.m249702l0(lodgingCardData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m249702l0(LodgingCardData lodgingCardData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249700k0(lodgingCardData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m249714r0(LodgingCardData lodgingCardData, InterfaceC74590v interfaceC74590v, LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking, int i14, Function1<? super AbstractC7918j1, Unit> function1, boolean z14, C72096b c72096b) {
        String eventName;
        String linkName;
        String eventName2;
        String linkName2;
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        UisPrimeClientSideAnalytics intersectionAnalytics;
        UisPrimeClientSideAnalytics intersectionAnalytics2;
        UisPrimeClientSideAnalytics intersectionAnalytics3;
        UisPrimeClientSideAnalytics intersectionAnalytics4;
        CardLinkData cardLink = lodgingCardData.getCardLink();
        if (cardLink == null || (intersectionAnalytics4 = cardLink.getIntersectionAnalytics()) == null || (eventName = intersectionAnalytics4.getReferrerId()) == null) {
            eventName = c72096b.getEventName();
        }
        CardLinkData cardLink2 = lodgingCardData.getCardLink();
        if (cardLink2 == null || (intersectionAnalytics3 = cardLink2.getIntersectionAnalytics()) == null || (linkName = intersectionAnalytics3.getLinkName()) == null) {
            linkName = c72096b.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String();
        }
        function1.invoke(new AbstractC7918j1.e(lodgingCardData, null, null, i14, new C72096b(eventName, linkName, null, 4, null), C77701a.m243714a(), z14, 6, null));
        C75484a c75484a = C75484a.f305671a;
        CardLinkData cardLink3 = lodgingCardData.getCardLink();
        if (cardLink3 == null || (intersectionAnalytics2 = cardLink3.getIntersectionAnalytics()) == null || (eventName2 = intersectionAnalytics2.getReferrerId()) == null) {
            eventName2 = c72096b.getEventName();
        }
        String str = eventName2;
        CardLinkData cardLink4 = lodgingCardData.getCardLink();
        if (cardLink4 == null || (intersectionAnalytics = cardLink4.getIntersectionAnalytics()) == null || (linkName2 = intersectionAnalytics.getLinkName()) == null) {
            linkName2 = c72096b.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String();
        }
        c75484a.m236663e(interfaceC74590v, new AbstractC7918j1.e(lodgingCardData, null, null, i14, new C72096b(str, linkName2, null, 4, null), 0, false, 102, null));
        function1.invoke(new AbstractC7918j1.o(lodgingCardData.getMediaSection().getGallery().m193927c()));
        lodgingPropertyListingScrollTracking.m32799d();
        LodgingCard.Analytics2 analytics = lodgingCardData.getAnalytics();
        String linkName3 = null;
        String referrerId = (analytics == null || (clientSideAnalytics2 = analytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
        if (referrerId == null) {
            referrerId = "";
        }
        LodgingCard.Analytics2 analytics2 = lodgingCardData.getAnalytics();
        if (analytics2 != null && (clientSideAnalytics = analytics2.getClientSideAnalytics()) != null) {
            linkName3 = clientSideAnalytics.getLinkName();
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName3 == null ? "" : linkName3, null, null, 8, null);
    }

    /* renamed from: s0 */
    public static final void m249716s0(ShoppingInvokeFunction shoppingInvokeFunction, List<LodgingCard.ShoppingInvokeFunctionParam> list, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC7918j1, Unit> function1) {
        Object next;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((LodgingCard.ShoppingInvokeFunctionParam) next).getOnShoppingProductCardFunctionParametersContainers().getParamsId(), shoppingInvokeFunction.getParamsId())) {
                        break;
                    }
                }
            }
            LodgingCard.ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (LodgingCard.ShoppingInvokeFunctionParam) next;
            if (shoppingInvokeFunctionParam != null) {
                String referrerId = shoppingInvokeFunction.getAnalytics().getClientSideAnalytics().getReferrerId();
                String linkName = shoppingInvokeFunction.getAnalytics().getClientSideAnalytics().getLinkName();
                vr0 eventType = shoppingInvokeFunction.getAnalytics().getClientSideAnalytics().getEventType();
                InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
                function1.invoke(new AbstractC7918j1.q(shoppingInvokeFunction.getName(), shoppingInvokeFunctionParam.getOnShoppingProductCardFunctionParametersContainers().m183084a()));
            }
        }
    }

    /* renamed from: t0 */
    public static final List<CustomAccessibilityAction> m249718t0(LodgingCardData lodgingCardData, C29729c0 c29729c0, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-11628001);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-11628001, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.createAccessibilityCustomActionList (LodgingPropertyListingCompactCard.kt:328)");
        }
        ArrayList arrayList = new ArrayList();
        boolean zM88657P3 = c29729c0.m88657P3(lodgingCardData.getId());
        if (zM88657P3) {
            interfaceC3048a.mo12271u(-1245122945);
            strM223057b = C71330i.m223057b(C9324R.string.lodging_compare_checkbox_unselect, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1245039183);
            strM223057b = C71330i.m223057b(C9324R.string.lodging_compare, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (!c29729c0.m88665X3() || zM88657P3) {
            interfaceC3048a.mo12271u(-732890377);
            boolean z14 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function0)) || (i14 & 384) == 256;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wd2.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C79203e1.m249720u0(function0));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new CustomAccessibilityAction(strM223057b, (Function0) objMo12199O));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: u0 */
    public static final boolean m249720u0(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* renamed from: v0 */
    public static final String m249722v0(C29729c0 c29729c0, String str, Context context) throws Resources.NotFoundException {
        String strM130407J;
        String strM249724w0 = m249724w0(c29729c0, context);
        if (str != null) {
            String string = context.getResources().getString(C9324R.string.lodging_card_content_accessibility);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strM130407J = C41405k.m130407J(string, "{property_name}", str, false, 4, null);
        } else {
            strM130407J = null;
        }
        return CollectionsKt.m123302E0(C41063f.m123532s(strM130407J, strM249724w0), ", ", null, null, 0, null, null, 62, null);
    }

    /* renamed from: w0 */
    public static final String m249724w0(C29729c0 c29729c0, Context context) {
        if (c29729c0 == null || !c29729c0.getIsSwipeReveal() || c29729c0.getOnboardingController().getIsThreeDotsMenuEnabled()) {
            return null;
        }
        return context.getResources().getString(C9324R.string.a11y_swipe_to_compare);
    }

    /* renamed from: x0 */
    public static final EnumC68177b m249726x0(C29729c0 c29729c0, LodgingCardData lodgingCardData, InterfaceC3048a interfaceC3048a, int i14) {
        EnumC68177b backgroundTheme;
        interfaceC3048a.mo12271u(1899700819);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1899700819, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.getListingCardBackground (LodgingPropertyListingCompactCard.kt:1018)");
        }
        boolean zBooleanValue = ((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue();
        if (c29729c0 != null && c29729c0.m88657P3(lodgingCardData.getId()) && zBooleanValue) {
            backgroundTheme = EnumC68177b.f272714f;
        } else {
            backgroundTheme = lodgingCardData.getBackgroundTheme();
            if (backgroundTheme == null) {
                backgroundTheme = EnumC68177b.f272713e;
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return backgroundTheme;
    }

    /* renamed from: y0 */
    public static final boolean m249728y0(C29729c0 c29729c0) {
        return c29729c0.m88658Q3() && c29729c0.getOnboardingController().m88800j() && !c29729c0.getOnboardingController().getIsThreeDotsMenuEnabled();
    }

    /* renamed from: z0 */
    public static final ShoppingProductJoinListContainer.OnShoppingInvokeFunction m249730z0(LodgingCard.Action action) {
        LodgingCard.OnShoppingInvokeFunction onShoppingInvokeFunction = action.getOnShoppingInvokeFunction();
        ArrayList arrayList = null;
        if (onShoppingInvokeFunction == null) {
            return null;
        }
        String accessibility = onShoppingInvokeFunction.getAccessibility();
        ShoppingInvokeFunction.Analytics analytics = new ShoppingInvokeFunction.Analytics("", onShoppingInvokeFunction.getAnalytics().getClientSideAnalytics());
        String actionId = onShoppingInvokeFunction.getActionId();
        String paramsId = onShoppingInvokeFunction.getParamsId();
        String name = onShoppingInvokeFunction.getName();
        kb3 functionType = onShoppingInvokeFunction.getFunctionType();
        List<LodgingCard.FunctionParam> listM183062d = onShoppingInvokeFunction.m183062d();
        if (listM183062d != null) {
            List<LodgingCard.FunctionParam> list = listM183062d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (LodgingCard.FunctionParam functionParam : list) {
                arrayList.add(new ShoppingInvokeFunction.FunctionParam(functionParam.get__typename(), new FunctionParams(functionParam.getShoppingBasicFunctionParamsPair().getKey(), functionParam.getShoppingBasicFunctionParamsPair().getValue())));
            }
        }
        return new ShoppingProductJoinListContainer.OnShoppingInvokeFunction("", new ShoppingInvokeFunction(accessibility, analytics, actionId, paramsId, name, functionType, arrayList));
    }
}
