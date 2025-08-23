package gh2;

import a00.GuestImages;
import a03.C0083j;
import a03.InterfaceC0087n;
import an2.C1407h;
import an2.C1424y;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az.ReviewUpvoteMutation;
import az.ReviewsSummaryQuery;
import bh2.C6543a;
import cn2.C8417q;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import gh2.AbstractC30062p;
import gh2.C30108w3;
import hh2.AbstractC32104b;
import hh2.C32107e;
import hh2.ReviewFilterState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import jc2.C36490a;
import jh2.C36653d;
import ju3.C38171b;
import ke.ClientSideAnalytics;
import kh2.C40489h;
import kn2.C40941j;
import kotlin.AbstractC53500u1;
import kotlin.C20520z;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lh2.C44016i;
import ls2.C45147c;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.BooleanValueInput;
import md0.ContextInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.PaginationInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.u53;
import md0.vr0;
import mh2.C52260a;
import n00.ProductReviewSummaryQuery;
import nq1.C55895z;
import nq1.ImageCarouselData;
import okhttp3.HttpUrl;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p556qy.ReviewsListFilterQuery;
import p556qy.ReviewsListQuery;
import p658v0.C76975c;
import p662v4.C77246a;
import p793yz.ProductReviewDetailsQuery;
import pq1.C60875j;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EnumC68193r;
import sl2.C69265n;
import sy.NoResultsMessageFragment;
import sy.ReviewFlag;
import sy.ReviewFlagDialog;
import sy.ReviewItem;
import sy.ReviewsList;
import sy.TravelerSortAndFilter;
import sy.WriteReviewLink;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vc2.PropertyGalleryFullScreenData;
import vq1.C78226i;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zz2.C89025f;

/* compiled from: ReviewsList.kt */
@Metadata(m122959d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003\u001ar\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001ar\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u009d\u0001\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00192%\u0010\u001e\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a?\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010'\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020)0!¢\u0006\u0004\b*\u0010+\u001a°\u0001\u00109\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0014\u0010/\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-\u0018\u00010,2\u0014\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002000-\u0018\u00010,2\u0006\u00103\u001a\u0002022\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00010\r2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u0001062\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000106H\u0001¢\u0006\u0004\b9\u0010:\u001a\u0096\u0001\u0010<\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0014\u0010/\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-\u0018\u00010,2\b\u0010;\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u0002022\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00010\r2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u000106H\u0001¢\u0006\u0004\b<\u0010=\u001aJ\u0010A\u001a\u001a\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010>2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0004\bA\u0010B\u001a¼\u0001\u0010H\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00103\u001a\u0002022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r2#\u0010\u001e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\r2K\u0010G\u001aG\u0012\u0013\u0012\u00110?¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(D\u0012\u0013\u0012\u00110@¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u00010>H\u0001¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010K\u001a\u00020\u00012\u0006\u0010J\u001a\u000202H\u0003¢\u0006\u0004\bK\u0010L\u001a}\u0010]\u001a\u00020\u00012\f\u0010M\u001a\b\u0012\u0004\u0012\u00020@0!2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010S\u001a\u0004\u0018\u00010R2\u0006\u0010T\u001a\u00020\u00192\b\u0010U\u001a\u0004\u0018\u00010N2\b\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010X\u001a\u00020%2\b\u0010Y\u001a\u0004\u0018\u00010N2\b\u0010[\u001a\u0004\u0018\u00010Z2\b\u0010\\\u001a\u0004\u0018\u00010NH\u0001¢\u0006\u0004\b]\u0010^\u001a%\u0010`\u001a\u00020%2\u0006\u0010_\u001a\u00020\u00072\f\u0010M\u001a\b\u0012\u0004\u0012\u00020@0!H\u0002¢\u0006\u0004\b`\u0010a\u001a\u001d\u0010e\u001a\u00020\u00012\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0bH\u0002¢\u0006\u0004\be\u0010f\u001a5\u0010k\u001a\u00020\u00012\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u00072\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b2\u0006\u0010j\u001a\u00020iH\u0000¢\u0006\u0004\bk\u0010l\u001a'\u0010m\u001a\u00020\u00012\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u00072\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bm\u0010n\u001a\u0015\u0010p\u001a\u00020\u00012\u0006\u0010o\u001a\u00020\u0007¢\u0006\u0004\bp\u0010q\u001a%\u0010s\u001a\u00020\u00012\u0006\u0010r\u001a\u00020\u00072\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0bH\u0002¢\u0006\u0004\bs\u0010t\u001a%\u0010v\u001a\u00020\u00012\u0006\u0010u\u001a\u00020\u00072\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0bH\u0002¢\u0006\u0004\bv\u0010t\u001a\u008b\u0001\u0010\u0081\u0001\u001a\u00020\u00012\b\u0010w\u001a\u0004\u0018\u00010R2\u0006\u0010x\u001a\u00020\u00072\u0006\u0010y\u001a\u00020\u00072\u0006\u0010{\u001a\u00020z2\u0006\u0010}\u001a\u00020|2\u0006\u0010\u007f\u001a\u00020~2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r2\"\u0010\u0080\u0001\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(x\u0012\u0004\u0012\u00020\u00010\rH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001aD\u0010\u0089\u0001\u001a\u00020\u00012\u0006\u0010x\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00192\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a'\u0010\u008e\u0001\u001a\u00020\u00012\u0007\u0010D\u001a\u00030\u008b\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a&\u0010\u0093\u0001\u001a\u00020\u00012\b\u0010\u0090\u0001\u001a\u00030\u0087\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u001f\u0010\u0096\u0001\u001a\u00020\u00012\u000b\b\u0002\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0019\u0010\u0099\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020\t¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u0001*\u00030\u009b\u0001H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0017\u0010\u009f\u0001\u001a\u00030\u009b\u0001*\u00020cH\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0018\u0010¡\u0001\u001a\u0004\u0018\u00010R*\u00020cH\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a\u001e\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020@0!*\u0004\u0018\u00010cH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001\u001a\u0018\u0010¥\u0001\u001a\u00020%*\u0004\u0018\u00010cH\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001\"$\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010§\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\")\u0010¯\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0b0§\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010©\u0001\u001a\u0006\b®\u0001\u0010«\u0001\"\u0019\u0010²\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001\"9\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030´\u00010³\u00018\u0000@\u0000X\u0081.¢\u0006 \n\u0006\bµ\u0001\u0010¶\u0001\u0012\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001\"1\u0010Å\u0001\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006 \n\u0006\b¾\u0001\u0010¿\u0001\u0012\u0006\bÄ\u0001\u0010¼\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001\"(\u0010Ê\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0006\bÆ\u0001\u0010±\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0005\bÉ\u0001\u0010q\"1\u0010\u0098\u0001\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006 \n\u0006\bË\u0001\u0010Ì\u0001\u0012\u0006\bÑ\u0001\u0010¼\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001\"0\u0010Ø\u0001\u001a\u00020\u00008\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÒ\u0001\u0010Ó\u0001\u0012\u0006\b×\u0001\u0010¼\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0005\bÖ\u0001\u0010\u0003¨\u0006Ü\u0001²\u0006\u000f\u0010Ù\u0001\u001a\u00020%8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\u000f\u0010Ú\u0001\u001a\u00020%8\n@\nX\u008a\u008e\u0002²\u0006\r\u0010Û\u0001\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, m122960d2 = {"Lmd0/fm2;", "", "n1", "(Lmd0/fm2;)V", "q1", "Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "launchUrl", "Lwz2/a;", "cacheStrategy", "Lvz2/e;", "batching", "selectedId", "g0", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lwz2/a;Lvz2/e;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "reviewsToLoad", "K0", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Landroidx/compose/ui/Modifier;ILwz2/a;Lvz2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "numberOfReviewsToLoad", "launchShowAllReviews", "B0", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lwz2/a;Lvz2/e;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Laz/e$c;", "a1", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lwz2/a;Lvz2/e;Landroidx/compose/runtime/a;I)Ljava/util/List;", "", "isOverlay", "X0", "(Lmd0/w23;Z)Lmd0/w23;", "Lgh2/n;", "i1", "()Ljava/util/List;", "Ln0/d3;", "Luz2/d;", "Ln00/a$c;", "productRatingSummaryStateFlow", "Lyz/a$c;", "productReviewDetailsStateFlow", "Lhh2/a;", "reviewFilterState", "Lhh2/b;", "onFilterAction", "Lkotlin/Function0;", "clearFilterState", "retry", "e0", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ln0/d3;Ln0/d3;Lhh2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "productReviewDetailsData", "f0", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ln0/d3;Lyz/a$c;Lhh2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function3;", "Lgh2/p;", "Lsy/jv;", "s1", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function3;", "data", "interaction", "item", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "reviewInteraction", "F0", "(Laz/e$c;Landroidx/compose/ui/Modifier;Lhh2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "filterState", "T", "(Lhh2/a;Landroidx/compose/runtime/a;I)V", "list", "Lsy/jz$g;", "filters", "Lsy/h00$e;", "writeReviewData", "Lsy/nu$b;", "reportReviewData", "totalCount", "sortSections", "Lqy/u$f;", "expando", "filteredStateAndCannotLoadMore", "reviewSearchData", "Lsy/z9;", "noResultsMessageFragment", "popularMentionsData", "v1", "(Ljava/util/List;Lsy/jz$g;Lsy/h00$e;Lsy/nu$b;ILsy/jz$g;Lqy/u$f;ZLsy/jz$g;Lsy/z9;Lsy/jz$g;)V", "id", "c1", "(Ljava/lang/String;Ljava/util/List;)Z", "La03/n;", "Lqy/u$b;", "reviewListViewModel", "m1", "(La03/n;)V", "filterTypeId", "value", "Lgh2/o;", "reviewFilterType", "b1", "(Ljava/lang/String;Ljava/lang/String;La03/n;Lgh2/o;)V", "G1", "(Ljava/lang/String;Ljava/lang/String;Lgh2/o;)V", "sortOptionValue", "F1", "(Ljava/lang/String;)V", "searchString", "w1", "(Ljava/lang/String;La03/n;)V", "optionValue", "D1", "reviewFlag", "reviewId", "reviewBrand", "Lcq1/z;", "dialogHelper", "Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "coroutineScope", "reportSubmitted", "p1", "(Lsy/nu$b;Ljava/lang/String;Ljava/lang/String;Lcq1/z;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "La03/j;", "reviewUpvoteViewModel", "Lsy/jv$b;", "feedbackAnalytics", "Ltz2/v;", "trackingAnalytics", "P1", "(Ljava/lang/String;ILa03/j;Lsy/jv$b;Ltz2/v;)V", "Lgh2/p$a;", "Lsy/jv$q;", "photoSection", "Z", "(Lgh2/p$a;Lsy/jv$q;Landroidx/compose/runtime/a;I)V", "tracking", "Lke/l;", "analytics", "x1", "(Ltz2/v;Lke/l;)V", "skeletonCardsToShow", "X", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "searchCriteriaInput", "Y0", "(Lmd0/w23;)Lmd0/w23;", "Lqy/u$e;", "", "E1", "(Lqy/u$e;)D", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Lqy/u$b;)Lqy/u$e;", "o1", "(Lqy/u$b;)Lsy/nu$b;", "r1", "(Lqy/u$b;)Ljava/util/List;", "Z0", "(Lqy/u$b;)Z", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "g1", "()Ln0/u1;", "LocalReviewUpvoteViewModel", "b", "f1", "LocalReviewListViewModel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "translatePropertyId", "Ln0/i1;", "Lhh2/e;", "d", "Ln0/i1;", "j1", "()Ln0/i1;", "A1", "(Ln0/i1;)V", "getReviewsListState$annotations", "()V", "reviewsListState", "e", "Lmd0/u40;", "e1", "()Lmd0/u40;", "y1", "(Lmd0/u40;)V", "getContextInput$annotations", "contextInput", PhoneLaunchActivity.TAG, "l1", "()Ljava/lang/String;", "C1", "searchPropertyId", "g", "Lmd0/w23;", "k1", "()Lmd0/w23;", "B1", "(Lmd0/w23;)V", "getSearchCriteriaInput$annotations", "h", "Lmd0/fm2;", "h1", "()Lmd0/fm2;", "z1", "getPagination$annotations", "pagination", "shouldShowReviewsDialog", "networkUnavailable", "totalItemsInList", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh2.w3 */
/* loaded from: classes19.dex */
public final class C30108w3 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<C0083j> f112340a = C53482q.m167588d(null, new Function0() { // from class: gh2.d2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C30108w3.m89753W();
        }
    }, 1, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<InterfaceC0087n<ReviewsListQuery.Data>> f112341b = C53482q.m167588d(null, new Function0() { // from class: gh2.o2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C30108w3.m89751V();
        }
    }, 1, null);

    /* renamed from: c */
    public static String f112342c;

    /* renamed from: d */
    public static InterfaceC53449i1<C32107e> f112343d;

    /* renamed from: e */
    public static ContextInput f112344e;

    /* renamed from: f */
    public static String f112345f;

    /* renamed from: g */
    public static PropertySearchCriteriaInput f112346g;

    /* renamed from: h */
    public static PaginationInput f112347h;

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f112348d;

        public a(Integer num) {
            this.f112348d = num;
        }

        /* renamed from: a */
        public final void m89839a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(242692618, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewListLoading.<anonymous>.<anonymous> (ReviewsList.kt:1526)");
            }
            Integer num = this.f112348d;
            interfaceC3048a.mo12271u(-2079525047);
            int iM114355d = num == null ? C38171b.m114355d((float) Math.floor(BoxWithConstraints.mo7531g() / C18518c.f60317a.m48199L4(interfaceC3048a, C18518c.f60318b))) : num.intValue();
            interfaceC3048a.mo12262r();
            C60875j.m190244t(iM114355d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m89839a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$a0 */
    public static final class a0 implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC30062p f112349d;

        /* renamed from: e */
        public final /* synthetic */ ReviewItem f112350e;

        public a0(AbstractC30062p abstractC30062p, ReviewItem reviewItem) {
            this.f112349d = abstractC30062p;
            this.f112350e = reviewItem;
        }

        /* renamed from: a */
        public final void m89840a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-395587999, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.reviewsInteractionHandler.<anonymous>.<no name provided>.<anonymous> (ReviewsList.kt:967)");
            }
            C30108w3.m89759Z((AbstractC30062p.a) this.f112349d, this.f112350e.getPhotoSection(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89840a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f112351d;

        public b(float f14) {
            this.f112351d = f14;
        }

        /* renamed from: a */
        public final void m89841a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1734219908, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:673)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, this.f112351d), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89841a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductReviewDetailsQuery.Data f112352d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f112353e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ProductReviewDetailsQuery.Data cVar, Function1<? super String, Unit> function1) {
            this.f112352d = cVar;
            this.f112353e = function1;
        }

        /* renamed from: a */
        public final void m89842a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(146620044, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:684)");
            }
            C1424y.m4463A(this.f112352d, this.f112353e, interfaceC3048a, ProductReviewDetailsQuery.Data.f356522e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89842a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f112354d;

        /* renamed from: e */
        public final /* synthetic */ boolean f112355e;

        public d(boolean z14, boolean z15) {
            this.f112354d = z14;
            this.f112355e = z15;
        }

        /* renamed from: a */
        public final void m89843a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-720461693, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:690)");
            }
            if (this.f112354d && this.f112355e) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89843a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductReviewDetailsQuery.Data f112356d;

        public e(ProductReviewDetailsQuery.Data cVar) {
            this.f112356d = cVar;
        }

        /* renamed from: a */
        public final void m89844a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1380684331, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:700)");
            }
            ProductReviewDetailsQuery.ProductReviewDetails gVarM271096a = this.f112356d.getProductReviewDetails();
            C1407h.m4451h(gVarM271096a != null ? gVarM271096a.getCategories() : null, false, interfaceC3048a, ProductReviewDetailsQuery.Categories.f356518d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89844a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f112357d;

        /* renamed from: e */
        public final /* synthetic */ float f112358e;

        /* renamed from: f */
        public final /* synthetic */ ReviewFilterState f112359f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0087n<ReviewsListQuery.Data> f112360g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC32104b, Unit> f112361h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f112362i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<EnumC30050n> f112363j;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function0<Unit> function0, float f14, ReviewFilterState reviewFilterState, InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n, Function1<? super AbstractC32104b, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<EnumC30050n> interfaceC53449i12) {
            this.f112357d = function0;
            this.f112358e = f14;
            this.f112359f = reviewFilterState;
            this.f112360g = interfaceC0087n;
            this.f112361h = function1;
            this.f112362i = interfaceC53449i1;
            this.f112363j = interfaceC53449i12;
        }

        /* renamed from: h */
        public static final Unit m89846h(ReviewFilterState reviewFilterState, InterfaceC0087n interfaceC0087n, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String updatedSearchTerm) {
            Intrinsics.checkNotNullParameter(updatedSearchTerm, "updatedSearchTerm");
            if (updatedSearchTerm.length() == 0 && reviewFilterState.getSearchTerm().length() == 0) {
                return Unit.f159932a;
            }
            C30108w3.m89829w1(updatedSearchTerm, interfaceC0087n);
            function1.invoke(new AbstractC32104b.b(updatedSearchTerm));
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC53449i12.setValue(EnumC30050n.f112102g);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m89847g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1680218678, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:714)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C78226i.m245676g(Modifier.INSTANCE, "SearchKey", false, true, this.f112357d), 0.0f, this.f112358e, 0.0f, 0.0f, 13, null);
            String searchTerm = this.f112359f.getSearchTerm();
            TravelerSortAndFilter.SortAndFilter searchData = this.f112359f.getSearchData();
            interfaceC3048a.mo12271u(-1705673352);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f112359f) | interfaceC3048a.mo12203Q(this.f112360g) | interfaceC3048a.mo12268t(this.f112361h);
            final ReviewFilterState reviewFilterState = this.f112359f;
            final InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n = this.f112360g;
            final Function1<AbstractC32104b, Unit> function1 = this.f112361h;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f112362i;
            final InterfaceC53449i1<EnumC30050n> interfaceC53449i12 = this.f112363j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function12 = new Function1() { // from class: gh2.x3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30108w3.f.m89846h(reviewFilterState, interfaceC0087n, function1, interfaceC53449i1, interfaceC53449i12, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(function12);
                objMo12199O = function12;
            }
            interfaceC3048a.mo12262r();
            C44016i.m138402i(modifierM7352o, searchTerm, searchData, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89847g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f112364d;

        /* renamed from: e */
        public final /* synthetic */ ReviewFilterState f112365e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f112366f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0087n<ReviewsListQuery.Data> f112367g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC32104b, Unit> f112368h;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function0<Unit> function0, ReviewFilterState reviewFilterState, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n, Function1<? super AbstractC32104b, Unit> function1) {
            this.f112364d = function0;
            this.f112365e = reviewFilterState;
            this.f112366f = interfaceC53449i1;
            this.f112367g = interfaceC0087n;
            this.f112368h = function1;
        }

        /* renamed from: i */
        public static final Unit m89850i(InterfaceC0087n interfaceC0087n, Function1 function1, String filterTypeId, String selectedValue, EnumC30056o reviewFilterTypes) {
            Intrinsics.checkNotNullParameter(filterTypeId, "filterTypeId");
            Intrinsics.checkNotNullParameter(selectedValue, "selectedValue");
            Intrinsics.checkNotNullParameter(reviewFilterTypes, "reviewFilterTypes");
            C30108w3.m89766b1(filterTypeId, selectedValue, interfaceC0087n, reviewFilterTypes);
            function1.invoke(new AbstractC32104b.d(selectedValue));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m89851k(InterfaceC0087n interfaceC0087n, Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C30108w3.m89703D1(it, interfaceC0087n);
            function1.invoke(new AbstractC32104b.c(it));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m89852h(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-446154391, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:745)");
            }
            Modifier modifierM245676g = C78226i.m245676g(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SortAndTravelerFilter", false, true, this.f112364d);
            ReviewFilterState reviewFilterState = this.f112365e;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f112366f;
            interfaceC3048a.mo12271u(-1705613930);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f112367g) | interfaceC3048a.mo12268t(this.f112368h);
            final InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n = this.f112367g;
            final Function1<AbstractC32104b, Unit> function1 = this.f112368h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function3() { // from class: gh2.y3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C30108w3.g.m89850i(interfaceC0087n, function1, (String) obj, (String) obj2, (EnumC30056o) obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function3 function3 = (Function3) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1705593708);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f112367g) | interfaceC3048a.mo12268t(this.f112368h);
            final InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n2 = this.f112367g;
            final Function1<AbstractC32104b, Unit> function12 = this.f112368h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gh2.z3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30108w3.g.m89851k(interfaceC0087n2, function12, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C30012g5.m89576o(modifierM245676g, reviewFilterState, interfaceC53449i1, function3, (Function1) objMo12199O2, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89852h(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$h */
    public static final class h implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductReviewSummaryQuery.Data>> f112369d;

        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC53426d3<? extends AbstractC76863d<ProductReviewSummaryQuery.Data>> interfaceC53426d3) {
            this.f112369d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m89853a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(787909896, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:778)");
            }
            C40941j.m122753l(this.f112369d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89853a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewFilterState f112370d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ReviewsListQuery.Data> f112371e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC32104b, Unit> f112372f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC30050n> f112373g;

        /* JADX WARN: Multi-variable type inference failed */
        public i(ReviewFilterState reviewFilterState, InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n, Function1<? super AbstractC32104b, Unit> function1, InterfaceC53449i1<EnumC30050n> interfaceC53449i1) {
            this.f112370d = reviewFilterState;
            this.f112371e = interfaceC0087n;
            this.f112372f = function1;
            this.f112373g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m89855h(InterfaceC0087n interfaceC0087n, Function1 function1, InterfaceC53449i1 interfaceC53449i1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EnumC30056o enumC30056o = EnumC30056o.f112125h;
            C30108w3.m89766b1(enumC30056o.getId(), it, interfaceC0087n, enumC30056o);
            function1.invoke(new AbstractC32104b.a(it));
            interfaceC53449i1.setValue(EnumC30050n.f112105j);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m89856g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2021974183, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:786)");
            }
            TravelerSortAndFilter.SortAndFilter popularMentionsData = this.f112370d.getPopularMentionsData();
            interfaceC3048a.mo12271u(-1705562469);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f112371e) | interfaceC3048a.mo12268t(this.f112372f);
            final InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n = this.f112371e;
            final Function1<AbstractC32104b, Unit> function1 = this.f112372f;
            final InterfaceC53449i1<EnumC30050n> interfaceC53449i1 = this.f112373g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gh2.a4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30108w3.i.m89855h(interfaceC0087n, function1, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C36653d.m109546d(popularMentionsData, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89856g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$j */
    public static final class j implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductReviewDetailsQuery.Data f112374d;

        public j(ProductReviewDetailsQuery.Data cVar) {
            this.f112374d = cVar;
        }

        /* renamed from: a */
        public final void m89857a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            ProductReviewDetailsQuery.ProductReviewDetails gVarM271096a;
            ProductReviewDetailsQuery.Images fVarM271105c;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1038928826, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReviewsList.kt:804)");
            }
            ProductReviewDetailsQuery.Data cVar = this.f112374d;
            GuestImages guestImagesM271101a = (cVar == null || (gVarM271096a = cVar.getProductReviewDetails()) == null || (fVarM271105c = gVarM271096a.getImages()) == null) ? null : fVarM271105c.getGuestImages();
            if (guestImagesM271101a != null) {
                C8417q.m34333t(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), guestImagesM271101a, 0.0f, false, interfaceC3048a, GuestImages.f54g << 3, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m89857a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$k */
    public static final class k implements Function1<AbstractC30062p, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<AbstractC30062p, ReviewItem, Integer, Unit> f112375d;

        /* renamed from: e */
        public final /* synthetic */ ReviewItem f112376e;

        /* renamed from: f */
        public final /* synthetic */ int f112377f;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function3<? super AbstractC30062p, ? super ReviewItem, ? super Integer, Unit> function3, ReviewItem reviewItem, int i14) {
            this.f112375d = function3;
            this.f112376e = reviewItem;
            this.f112377f = i14;
        }

        /* renamed from: a */
        public final void m89858a(AbstractC30062p interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.f112375d.invoke(interaction, this.f112376e, Integer.valueOf(this.f112377f));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC30062p abstractC30062p) {
            m89858a(abstractC30062p);
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$ReviewsList$13$1", m123675f = "ReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh2.w3$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112378d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f112379e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f112380f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f112381g;

        /* compiled from: ReviewsList.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$ReviewsList$13$1$1", m123675f = "ReviewsList.kt", m123676l = {913}, m123677m = "invokeSuspend")
        /* renamed from: gh2.w3$l$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f112382d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f112383e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Integer> f112384f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyListState lazyListState, InterfaceC53449i1<Integer> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f112383e = lazyListState;
                this.f112384f = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f112383e, this.f112384f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f112382d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    LazyListState lazyListState = this.f112383e;
                    int iIntValue = this.f112384f.getValue().intValue();
                    this.f112382d = 1;
                    if (LazyListState.m7693h(lazyListState, iIntValue, 0, this, 2, null) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f112379e = interfaceC53449i1;
            this.f112380f = interfaceC84103o0;
            this.f112381g = lazyListState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f112379e, this.f112380f, this.f112381g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112378d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f112379e.getValue().intValue() != 0) {
                C84086k.m264625d(this.f112380f, null, null, new a(this.f112381g, this.f112379e, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gh2.w3$m */
    public static final class m extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f112385d;

        /* renamed from: e */
        public final /* synthetic */ List f112386e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function2 function2, List list) {
            super(1);
            this.f112385d = function2;
            this.f112386e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f112385d.invoke(Integer.valueOf(i14), this.f112386e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: gh2.w3$n */
    public static final class n extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f112387d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(List list) {
            super(1);
            this.f112387d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f112387d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: gh2.w3$o */
    public static final class o extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f112388d;

        /* renamed from: e */
        public final /* synthetic */ Function3 f112389e;

        /* renamed from: f */
        public final /* synthetic */ boolean f112390f;

        /* renamed from: g */
        public final /* synthetic */ boolean f112391g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(List list, Function3 function3, boolean z14, boolean z15) {
            super(4);
            this.f112388d = list;
            this.f112389e = function3;
            this.f112390f = z14;
            this.f112391g = z15;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            ReviewItem reviewItem = (ReviewItem) this.f112388d.get(i14);
            interfaceC3048a.mo12271u(-1821824555);
            if (C30108w3.m89790j1().getValue().m95060h().contains(reviewItem.getId())) {
                interfaceC3048a.mo12271u(-1821805584);
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1821632356);
                ReviewsListQuery.ReviewsExpando expando = C30108w3.m89790j1().getValue().getExpando();
                boolean zContains = C30108w3.m89790j1().getValue().m95065m().contains(reviewItem.getId());
                String str = C30108w3.f112342c;
                if (str == null) {
                    Intrinsics.m123828w("translatePropertyId");
                    str = null;
                }
                interfaceC3048a.mo12271u(79795343);
                boolean zMo12268t = ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32) | interfaceC3048a.mo12268t(this.f112389e) | interfaceC3048a.mo12203Q(reviewItem);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new k(this.f112389e, reviewItem, i14);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C29981c2.m89524q0(reviewItem, expando, str, zContains, true, (Function1) objMo12199O, interfaceC3048a, 24576, 0);
                if (this.f112390f) {
                    interfaceC3048a.mo12271u(-1821016975);
                    if (i14 < C30108w3.m89790j1().getValue().getTotalCount()) {
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48256S5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1820780507);
                    if (i14 < C30108w3.m89790j1().getValue().getTotalCount()) {
                        if (this.f112391g) {
                            interfaceC3048a.mo12271u(-1820663141);
                            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                            interfaceC3048a.mo12262r();
                        } else {
                            interfaceC3048a.mo12271u(-1820537901);
                            C2809s0.m11172a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0L, 0.0f, 0.0f, interfaceC3048a, 0, 14);
                            interfaceC3048a.mo12262r();
                        }
                    }
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"gh2/w3$p", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$p */
    public static final class p implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Function0 f112392a;

        public p(Function0 function0) {
            this.f112392a = function0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C30108w3.m89790j1().setValue(new C32107e(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null));
            this.f112392a.invoke();
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$ReviewsList$scrollToItem$1$1$1", m123675f = "ReviewsList.kt", m123676l = {619}, m123677m = "invokeSuspend")
    /* renamed from: gh2.w3$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112393d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<EnumC30050n> f112394e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f112395f;

        /* renamed from: g */
        public final /* synthetic */ int f112396g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(InterfaceC53449i1<EnumC30050n> interfaceC53449i1, LazyListState lazyListState, int i14, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f112394e = interfaceC53449i1;
            this.f112395f = lazyListState;
            this.f112396g = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f112394e, this.f112395f, this.f112396g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f112393d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f112394e.setValue(null);
                LazyListState lazyListState = this.f112395f;
                int i15 = this.f112396g;
                this.f112393d = 1;
                if (LazyListState.m7693h(lazyListState, i15, 0, this, 2, null) == objM68194g) {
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
            return ((q) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$ReviewsListInternal$2$1", m123675f = "ReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh2.w3$r */
    public static final class r extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112397d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ReviewsListQuery.Data> f112398e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsListQuery f112399f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f112400g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n, ReviewsListQuery c63401u, EnumC81214a enumC81214a, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f112398e = interfaceC0087n;
            this.f112399f = c63401u;
            this.f112400g = enumC81214a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new r(this.f112398e, this.f112399f, this.f112400g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112397d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f112398e, this.f112399f, this.f112400g, null, false, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$ReviewsListInternal$3$1", m123675f = "ReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh2.w3$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112401d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ReviewsListFilterQuery.Data> f112402e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsListFilterQuery f112403f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f112404g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC0087n<ReviewsListFilterQuery.Data> interfaceC0087n, ReviewsListFilterQuery c63400t, EnumC81214a enumC81214a, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f112402e = interfaceC0087n;
            this.f112403f = c63400t;
            this.f112404g = enumC81214a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.f112402e, this.f112403f, this.f112404g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112401d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f112402e, this.f112403f, this.f112404g, null, false, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$ReviewsListInternal$4$1", m123675f = "ReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh2.w3$t */
    public static final class t extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112405d;

        /* renamed from: e */
        public final /* synthetic */ C52260a f112406e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsListFilterQuery.Data f112407f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(C52260a c52260a, ReviewsListFilterQuery.Data bVar, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f112406e = c52260a;
            this.f112407f = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(this.f112406e, this.f112407f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112405d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f112406e.m164361y3(this.f112407f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((t) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$u */
    public static final class u implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f112408d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f112409e;

        /* renamed from: f */
        public final /* synthetic */ String f112410f;

        /* renamed from: g */
        public final /* synthetic */ PropertySearchCriteriaInput f112411g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f112412h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC78634e f112413i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC78634e f112414j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f112415k;

        /* renamed from: l */
        public final /* synthetic */ Function1<String, Unit> f112416l;

        /* renamed from: m */
        public final /* synthetic */ String f112417m;

        /* renamed from: n */
        public final /* synthetic */ C52260a f112418n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0087n<ReviewsListQuery.Data> f112419o;

        /* renamed from: p */
        public final /* synthetic */ ReviewsListQuery f112420p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC0087n<ReviewsListFilterQuery.Data> f112421q;

        /* renamed from: r */
        public final /* synthetic */ ReviewsListFilterQuery f112422r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53426d3<ReviewFilterState> f112423s;

        /* JADX WARN: Multi-variable type inference failed */
        public u(Function1<? super String, Unit> function1, ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, EnumC81214a enumC81214a, AbstractC78634e abstractC78634e, AbstractC78634e abstractC78634e2, Modifier modifier, Function1<? super String, Unit> function12, String str2, C52260a c52260a, InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n, ReviewsListQuery c63401u, InterfaceC0087n<ReviewsListFilterQuery.Data> interfaceC0087n2, ReviewsListFilterQuery c63400t, InterfaceC53426d3<ReviewFilterState> interfaceC53426d3) {
            this.f112408d = function1;
            this.f112409e = contextInput;
            this.f112410f = str;
            this.f112411g = propertySearchCriteriaInput;
            this.f112412h = enumC81214a;
            this.f112413i = abstractC78634e;
            this.f112414j = abstractC78634e2;
            this.f112415k = modifier;
            this.f112416l = function12;
            this.f112417m = str2;
            this.f112418n = c52260a;
            this.f112419o = interfaceC0087n;
            this.f112420p = c63401u;
            this.f112421q = interfaceC0087n2;
            this.f112422r = c63400t;
            this.f112423s = interfaceC53426d3;
        }

        /* renamed from: n */
        public static final Unit m89864n(InterfaceC0087n interfaceC0087n, ReviewsListQuery c63401u, EnumC81214a enumC81214a, InterfaceC0087n interfaceC0087n2, ReviewsListFilterQuery c63400t) {
            InterfaceC0087n.a.m243a(interfaceC0087n, c63401u, enumC81214a, null, false, 12, null);
            InterfaceC0087n.a.m243a(interfaceC0087n2, c63400t, enumC81214a, null, false, 12, null);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m89865r(Function3 function3, AbstractC30062p interaction, ReviewItem item, int i14) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            Intrinsics.checkNotNullParameter(item, "item");
            function3.invoke(interaction, item, Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final InterfaceC46510y0 m89866v(ProductIdentifierInput productIdentifierInput, ContextInput contextInput) {
            Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            return new ProductReviewDetailsQuery(productIdentifierInput, contextInput);
        }

        /* renamed from: w */
        public static final Unit m89867w(C52260a c52260a, AbstractC32104b action) {
            Intrinsics.checkNotNullParameter(action, "action");
            c52260a.m164355s3(action);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m89868x(C52260a c52260a) {
            c52260a.m164352p3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89869m(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m89869m(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1756390441, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListInternal.<anonymous> (ReviewsList.kt:368)");
            }
            if (this.f112408d != null) {
                interfaceC3048a.mo12271u(1817075373);
                List<ReviewsSummaryQuery.PropertyReviewSummary> listM89763a1 = C30108w3.m89763a1(this.f112409e, this.f112410f, this.f112411g, this.f112412h, this.f112413i, interfaceC3048a, AbstractC78634e.f322198a << 12);
                ReviewsSummaryQuery.PropertyReviewSummary cVar = listM89763a1 != null ? (ReviewsSummaryQuery.PropertyReviewSummary) CollectionsKt.firstOrNull(listM89763a1) : null;
                if (cVar != null) {
                    Function1<String, Unit> function1 = this.f112416l;
                    ReviewsSummaryQuery.PropertyReviewSummary cVar2 = cVar;
                    Modifier modifier = this.f112415k;
                    Function1<String, Unit> function12 = this.f112408d;
                    InterfaceC53426d3<ReviewFilterState> interfaceC53426d3 = this.f112423s;
                    final Function3<AbstractC30062p, ReviewItem, Integer, Unit> function3M89817s1 = C30108w3.m89817s1(function1, interfaceC3048a, 0);
                    ReviewFilterState reviewFilterStateM89702D0 = C30108w3.m89702D0(interfaceC53426d3);
                    interfaceC3048a.mo12271u(-1344640293);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function3M89817s1);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function3() { // from class: gh2.b4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C30108w3.u.m89865r(function3M89817s1, (AbstractC30062p) obj, (ReviewItem) obj2, ((Integer) obj3).intValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C30108w3.m89708F0(cVar2, modifier, reviewFilterStateM89702D0, function1, function12, (Function3) objMo12199O, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1817852822);
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion.m146518b(this.f112411g);
                String str = this.f112410f;
                AbstractC78634e abstractC78634e = this.f112414j;
                int i15 = AbstractC78634e.f322198a;
                InterfaceC53426d3<AbstractC76863d<ProductReviewSummaryQuery.Data>> interfaceC53426d3M122763v = C40941j.m122763v(presentM146518b, str, null, abstractC78634e, interfaceC3048a, i15 << 9, 4);
                AbstractC46506w0.Present presentM146518b2 = companion.m146518b(this.f112411g);
                String str2 = this.f112410f;
                AbstractC78634e abstractC78634e2 = this.f112414j;
                interfaceC3048a.mo12271u(-1603907390);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: gh2.c4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C30108w3.u.m89866v((ProductIdentifierInput) obj, (ContextInput) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                InterfaceC53426d3 interfaceC53426d3M216369a = C69265n.m216369a(presentM146518b2, str2, null, abstractC78634e2, false, (Function2) objMo12199O2, interfaceC3048a, (i15 << 9) | 196608, 20);
                Modifier modifier2 = this.f112415k;
                Function1<String, Unit> function13 = this.f112416l;
                String str3 = this.f112417m;
                ReviewFilterState reviewFilterStateM89702D02 = C30108w3.m89702D0(this.f112423s);
                interfaceC3048a.mo12271u(-1603887266);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f112418n);
                final C52260a c52260a = this.f112418n;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: gh2.d4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30108w3.u.m89867w(c52260a, (AbstractC32104b) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function1 function14 = (Function1) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1603882589);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f112418n);
                final C52260a c52260a2 = this.f112418n;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: gh2.e4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C30108w3.u.m89868x(c52260a2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function0 function0 = (Function0) objMo12199O4;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1603880152);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f112419o) | interfaceC3048a.mo12203Q(this.f112420p) | interfaceC3048a.mo12268t(this.f112412h) | interfaceC3048a.mo12203Q(this.f112421q) | interfaceC3048a.mo12203Q(this.f112422r);
                final InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n = this.f112419o;
                final ReviewsListQuery c63401u = this.f112420p;
                final EnumC81214a enumC81214a = this.f112412h;
                final InterfaceC0087n<ReviewsListFilterQuery.Data> interfaceC0087n2 = this.f112421q;
                final ReviewsListFilterQuery c63400t = this.f112422r;
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O5 == companion2.m12453a()) {
                    Object obj = new Function0() { // from class: gh2.f4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C30108w3.u.m89864n(interfaceC0087n, c63401u, enumC81214a, interfaceC0087n2, c63400t);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O5 = obj;
                }
                interfaceC3048a.mo12262r();
                C30108w3.m89774e0(modifier2, function13, str3, interfaceC53426d3M122763v, interfaceC53426d3M216369a, reviewFilterStateM89702D02, function14, function0, (Function0) objMo12199O5, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"gh2/w3$v", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$v */
    public static final class v implements InterfaceC53418c0 {
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C30108w3.m89790j1().setValue(new C32107e(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null));
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$w */
    public static final class w implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f112424d;

        /* renamed from: e */
        public final /* synthetic */ String f112425e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f112426f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f112427g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f112428h;

        /* JADX WARN: Multi-variable type inference failed */
        public w(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1<? super String, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f112424d = contextInput;
            this.f112425e = str;
            this.f112426f = propertySearchCriteriaInput;
            this.f112427g = function1;
            this.f112428h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m89870a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(859082439, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListPropertyDetails.<anonymous> (ReviewsList.kt:242)");
            }
            C30108w3.m89780g0(this.f112424d, this.f112425e, C30044m.m89657v(this.f112426f), C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), this.f112427g, null, null, C30108w3.m89741Q0(this.f112428h), interfaceC3048a, 0, 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89870a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.w3$x */
    public /* synthetic */ class x {

        /* renamed from: a */
        public static final /* synthetic */ int[] f112429a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f112430b;

        static {
            int[] iArr = new int[EnumC30050n.values().length];
            try {
                iArr[EnumC30050n.f112099d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30050n.f112100e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC30050n.f112101f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC30050n.f112102g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC30050n.f112103h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC30050n.f112104i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC30050n.f112105j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC30050n.f112106k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f112429a = iArr;
            int[] iArr2 = new int[EnumC30056o.values().length];
            try {
                iArr2[EnumC30056o.f112124g.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC30056o.f112122e.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC30056o.f112123f.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC30056o.f112125h.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            f112430b = iArr2;
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$fetchReviewSummaryData$1$1", m123675f = "ReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh2.w3$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112431d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ReviewsSummaryQuery.Data> f112432e;

        /* renamed from: f */
        public final /* synthetic */ ReviewsSummaryQuery f112433f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f112434g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(InterfaceC0087n<ReviewsSummaryQuery.Data> interfaceC0087n, ReviewsSummaryQuery c5725e, EnumC81214a enumC81214a, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f112432e = interfaceC0087n;
            this.f112433f = c5725e;
            this.f112434g = enumC81214a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.f112432e, this.f112433f, this.f112434g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112431d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f112432e, this.f112433f, this.f112434g, null, false, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w3$z */
    public static final class z implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewFlag.ReviewFlag f112435d;

        /* renamed from: e */
        public final /* synthetic */ String f112436e;

        /* renamed from: f */
        public final /* synthetic */ String f112437f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f112438g;

        /* renamed from: h */
        public final /* synthetic */ C20520z f112439h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f112440i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC84103o0 f112441j;

        /* renamed from: k */
        public final /* synthetic */ C2749h3 f112442k;

        /* compiled from: ReviewsList.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListKt$reportReview$1$2$1$1", m123675f = "ReviewsList.kt", m123676l = {1349}, m123677m = "invokeSuspend")
        /* renamed from: gh2.w3$z$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f112443d;

            /* renamed from: e */
            public final /* synthetic */ C2749h3 f112444e;

            /* renamed from: f */
            public final /* synthetic */ String f112445f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2749h3 c2749h3, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f112444e = c2749h3;
                this.f112445f = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f112444e, this.f112445f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f112443d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2749h3 c2749h3 = this.f112444e;
                    String str = this.f112445f;
                    if (str == null) {
                        str = "";
                    }
                    this.f112443d = 1;
                    if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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

        /* JADX WARN: Multi-variable type inference failed */
        public z(ReviewFlag.ReviewFlag reviewFlag, String str, String str2, Function1<? super String, Unit> function1, C20520z c20520z, Function1<? super String, Unit> function12, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3) {
            this.f112435d = reviewFlag;
            this.f112436e = str;
            this.f112437f = str2;
            this.f112438g = function1;
            this.f112439h = c20520z;
            this.f112440i = function12;
            this.f112441j = interfaceC84103o0;
            this.f112442k = c2749h3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m89873i(Function1 function1, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            function1.invoke(url);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m89874k(C20520z c20520z, Function1 function1, String str, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, String str2) {
            c20520z.m59847g();
            function1.invoke(str);
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2749h3, str2, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m89875h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(852275964, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.reportReview.<anonymous> (ReviewsList.kt:1335)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            ReviewFlag.ReviewFlag reviewFlag = this.f112435d;
            String str = this.f112436e;
            String str2 = this.f112437f;
            ContextInput contextInputM89775e1 = C30108w3.m89775e1();
            interfaceC3048a.mo12271u(-1131972618);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f112438g);
            final Function1<String, Unit> function1 = this.f112438g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gh2.g4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30108w3.z.m89873i(function1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1131968919);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f112439h) | interfaceC3048a.mo12268t(this.f112440i) | interfaceC3048a.mo12268t(this.f112436e) | interfaceC3048a.mo12203Q(this.f112441j) | interfaceC3048a.mo12268t(this.f112442k);
            final C20520z c20520z = this.f112439h;
            final Function1<String, Unit> function13 = this.f112440i;
            final String str3 = this.f112436e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f112441j;
            final C2749h3 c2749h3 = this.f112442k;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function14 = new Function1() { // from class: gh2.h4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30108w3.z.m89874k(c20520z, function13, str3, interfaceC84103o0, c2749h3, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(function14);
                objMo12199O2 = function14;
            }
            interfaceC3048a.mo12262r();
            C40489h.m121544h(modifierM7348k, reviewFlag, str, str2, contextInputM89775e1, function12, (Function1) objMo12199O2, null, interfaceC3048a, 0, 128);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89875h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final Unit m89693A0(Modifier modifier, Function1 function1, String str, InterfaceC53426d3 interfaceC53426d3, ProductReviewDetailsQuery.Data cVar, ReviewFilterState reviewFilterState, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89777f0(modifier, function1, str, interfaceC53426d3, cVar, reviewFilterState, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: A1 */
    public static final void m89694A1(@NotNull InterfaceC53449i1<C32107e> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<set-?>");
        f112343d = interfaceC53449i1;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89696B0(final md0.ContextInput r22, final java.lang.String r23, final md0.PropertySearchCriteriaInput r24, final androidx.compose.p019ui.Modifier r25, final int r26, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, final wz2.EnumC81214a r29, final vz2.AbstractC78634e r30, java.lang.String r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89696B0(md0.u40, java.lang.String, md0.w23, androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, wz2.a, vz2.e, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B1 */
    public static final void m89697B1(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<set-?>");
        f112346g = propertySearchCriteriaInput;
    }

    /* renamed from: C0 */
    public static final Unit m89699C0(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Modifier modifier, int i14, Function1 function1, Function1 function12, EnumC81214a enumC81214a, AbstractC78634e abstractC78634e, String str2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m89696B0(contextInput, str, propertySearchCriteriaInput, modifier, i14, function1, function12, enumC81214a, abstractC78634e, str2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: C1 */
    public static final void m89700C1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f112345f = str;
    }

    /* renamed from: D0 */
    public static final ReviewFilterState m89702D0(InterfaceC53426d3<ReviewFilterState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: D1 */
    public static final void m89703D1(String str, InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n) {
        if (m89790j1().getValue().getIsLoading()) {
            return;
        }
        m89709F1(str);
        m89790j1().setValue(new C32107e(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null));
        m89811q1(m89784h1());
        InterfaceC0087n.a.m243a(interfaceC0087n, new ReviewsListQuery(m89775e1(), m89796l1(), m89784h1(), m89793k1()), EnumC81214a.f335354d, null, false, 12, null);
    }

    /* renamed from: E0 */
    public static final Unit m89705E0(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Modifier modifier, int i14, Function1 function1, Function1 function12, EnumC81214a enumC81214a, AbstractC78634e abstractC78634e, String str2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m89696B0(contextInput, str, propertySearchCriteriaInput, modifier, i14, function1, function12, enumC81214a, abstractC78634e, str2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: E1 */
    public static final double m89706E1(ReviewsListQuery.ReviewInfo eVar) {
        return eVar.getReviewsList().getSummary().getTotalCount().getRaw();
    }

    /* renamed from: F0 */
    public static final void m89708F0(@NotNull final ReviewsSummaryQuery.PropertyReviewSummary data, @NotNull final Modifier modifier, @NotNull final ReviewFilterState reviewFilterState, @NotNull final Function1<? super String, Unit> launchUrl, @NotNull final Function1<? super String, Unit> launchShowAllReviews, @NotNull final Function3<? super AbstractC30062p, ? super ReviewItem, ? super Integer, Unit> reviewInteraction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        Object obj;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(reviewFilterState, "reviewFilterState");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        Intrinsics.checkNotNullParameter(launchShowAllReviews, "launchShowAllReviews");
        Intrinsics.checkNotNullParameter(reviewInteraction, "reviewInteraction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1449740649);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewFilterState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchShowAllReviews) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewInteraction) ? 131072 : 65536;
        }
        int i17 = i15;
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1449740649, i17, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsListMini (ReviewsList.kt:987)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String strM89796l1 = m89796l1();
            interfaceC3048aMo12172C.mo12271u(1403794986);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM89796l1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            Object obj2 = null;
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(new C32107e(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m89694A1((InterfaceC53449i1) objMo12199O);
            int i19 = i17 >> 6;
            m89747T(reviewFilterState, interfaceC3048aMo12172C, i19 & 14);
            boolean zM109007d = C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(1403803108);
            if (!zM109007d) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C30033k0.m89624z(data.getReviewSummary().getReviewHeader(), launchUrl, true, interfaceC3048aMo12172C, (i19 & 112) | 384, 0);
            C30080s.m89681c(data.getReviewSummary().getReviewCategories().m61502a(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1403814499);
            Iterator it4 = m89790j1().getValue().m95062j().iterator();
            final int i24 = 0;
            while (it4.hasNext()) {
                Object next = it4.next();
                int i25 = i24 + 1;
                if (i24 < 0) {
                    C41063f.m123537x();
                }
                final ReviewItem reviewItem = (ReviewItem) next;
                if (m89790j1().getValue().m95060h().contains(reviewItem.getId())) {
                    it = it4;
                    obj = obj2;
                    i16 = i17;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i26 = C18518c.f60318b;
                    C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48112A5(interfaceC3048aMo12172C, i26)), interfaceC3048aMo12172C, 0);
                    ReviewsListQuery.ReviewsExpando expando = m89790j1().getValue().getExpando();
                    it = it4;
                    boolean zContains = m89790j1().getValue().m95065m().contains(reviewItem.getId());
                    String str = f112342c;
                    if (str == null) {
                        Intrinsics.m123828w("translatePropertyId");
                        str = null;
                    }
                    interfaceC3048aMo12172C.mo12271u(291351330);
                    boolean zMo12203Q = ((458752 & i17) == 131072) | interfaceC3048aMo12172C.mo12203Q(reviewItem) | interfaceC3048aMo12172C.mo12283y(i24);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: gh2.h2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return C30108w3.m89711G0(reviewInteraction, reviewItem, i24, (AbstractC30062p) obj3);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                    i16 = i17;
                    String str2 = str;
                    obj = null;
                    C29981c2.m89524q0(reviewItem, expando, str2, zContains, false, (Function1) objMo12199O2, interfaceC3048a3, 24576, 0);
                    interfaceC3048a2 = interfaceC3048a3;
                    C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c2.m48112A5(interfaceC3048a2, i26)), interfaceC3048a2, 0);
                    C18452r.m46347a(C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048a2, 6);
                }
                i17 = i16;
                i24 = i25;
                interfaceC3048aMo12172C = interfaceC3048a2;
                it4 = it;
                obj2 = obj;
            }
            InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
            int i27 = i17;
            interfaceC3048a4.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48112A5(interfaceC3048a4, C18518c.f60318b)), interfaceC3048a4, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion3, "reviewsSeeAll");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340253g), null, data.getSeeAllReviewsCallToActionLabel(), false, false, false, null, 122, null);
            interfaceC3048a4.mo12271u(1403851118);
            boolean z14 = (i27 & 57344) == 16384;
            Object objMo12199O3 = interfaceC3048a4.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: gh2.i2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30108w3.m89714H0(launchShowAllReviews);
                    }
                };
                interfaceC3048a4.mo12187I(objMo12199O3);
            }
            interfaceC3048a4.mo12262r();
            interfaceC3048aMo12172C = interfaceC3048a4;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            interfaceC3048aMo12172C.mo12244l();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1466214599);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: gh2.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return C30108w3.m89717I0((C53423d0) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O4, interfaceC3048aMo12172C, 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C30108w3.m89720J0(data, modifier, reviewFilterState, launchUrl, launchShowAllReviews, reviewInteraction, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: F1 */
    public static final void m89709F1(@NotNull String sortOptionValue) {
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M146517a;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M146517a2;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M146517a3;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M146517a4;
        Collection collectionM123527n;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(sortOptionValue, "sortOptionValue");
        PropertySearchCriteriaInput propertySearchCriteriaInputM89793k1 = m89793k1();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = m89793k1().m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M146517a = shoppingSearchCriteriaInputM146515a.m150478c()) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0 = abstractC46506w0M146517a;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2 = m89793k1().m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a2 == null || (abstractC46506w0M146517a2 = shoppingSearchCriteriaInputM146515a2.m150479d()) == null) {
            abstractC46506w0M146517a2 = companion.m146517a();
        }
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w02 = abstractC46506w0M146517a2;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a3 = m89793k1().m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a3 == null || (abstractC46506w0M146517a3 = shoppingSearchCriteriaInputM146515a3.m150480e()) == null) {
            abstractC46506w0M146517a3 = companion.m146517a();
        }
        AbstractC46506w0<List<DateValueInput>> abstractC46506w03 = abstractC46506w0M146517a3;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a4 = m89793k1().m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a4 == null || (abstractC46506w0M146517a4 = shoppingSearchCriteriaInputM146515a4.m150481f()) == null) {
            abstractC46506w0M146517a4 = companion.m146517a();
        }
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w04 = abstractC46506w0M146517a4;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a5 = m89793k1().m161537d().m146515a();
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a5 != null ? shoppingSearchCriteriaInputM146515a5.m150482g() : null;
        ArrayList arrayList = new ArrayList();
        if (abstractC46506w0M150482g == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            collectionM123527n = C41063f.m123527n();
        } else {
            collectionM123527n = new ArrayList();
            for (Object obj : listM146515a) {
                SelectedValueInput selectedValueInput = (SelectedValueInput) obj;
                if (!Intrinsics.m123810e(selectedValueInput.getId(), Constants.HOTEL_RECENT_REVIEWS_SORT_KEY) && !Intrinsics.m123810e(selectedValueInput.getId(), EnumC30056o.f112124g.getId()) && !Intrinsics.m123810e(selectedValueInput.getId(), EnumC30056o.f112125h.getId())) {
                    collectionM123527n.add(obj);
                }
            }
        }
        arrayList.add(new SelectedValueInput(EnumC30056o.f112124g.getId(), ""));
        arrayList.add(new SelectedValueInput(EnumC30056o.f112125h.getId(), ""));
        arrayList.addAll(collectionM123527n);
        arrayList.add(new SelectedValueInput(Constants.HOTEL_RECENT_REVIEWS_SORT_KEY, sortOptionValue));
        m89697B1(PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM89793k1, null, companion.m146519c(new ShoppingSearchCriteriaInput(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, AbstractC46506w0.INSTANCE.m146519c(arrayList))), 1, null));
    }

    /* renamed from: G0 */
    public static final Unit m89711G0(Function3 function3, ReviewItem reviewItem, int i14, AbstractC30062p interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        function3.invoke(interaction, reviewItem, Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /* renamed from: G1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89712G1(java.lang.String r12, java.lang.String r13, gh2.EnumC30056o r14) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89712G1(java.lang.String, java.lang.String, gh2.o):void");
    }

    /* renamed from: H0 */
    public static final Unit m89714H0(Function1 function1) {
        function1.invoke(null);
        return Unit.f159932a;
    }

    /* renamed from: H1 */
    public static final boolean m89715H1(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC30056o.f112123f.getId()) || Intrinsics.m123810e(it.getId(), EnumC30056o.f112122e.getId()) || Intrinsics.m123810e(it.getId(), EnumC30056o.f112125h.getId());
    }

    /* renamed from: I0 */
    public static final InterfaceC53418c0 m89717I0(C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new v();
    }

    /* renamed from: I1 */
    public static final boolean m89718I1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: J0 */
    public static final Unit m89720J0(ReviewsSummaryQuery.PropertyReviewSummary cVar, Modifier modifier, ReviewFilterState reviewFilterState, Function1 function1, Function1 function12, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89708F0(cVar, modifier, reviewFilterState, function1, function12, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J1 */
    public static final boolean m89721J1(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC30056o.f112124g.getId()) || Intrinsics.m123810e(it.getId(), EnumC30056o.f112125h.getId());
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89723K0(@org.jetbrains.annotations.NotNull final md0.ContextInput r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r24, androidx.compose.p019ui.Modifier r25, int r26, wz2.EnumC81214a r27, vz2.AbstractC78634e r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89723K0(md0.u40, java.lang.String, md0.w23, androidx.compose.ui.Modifier, int, wz2.a, vz2.e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K1 */
    public static final boolean m89724K1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: L0 */
    public static final Unit m89726L0(InterfaceC53449i1 interfaceC53449i1) {
        m89738P0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: L1 */
    public static final boolean m89727L1(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC30056o.f112123f.getId()) || Intrinsics.m123810e(it.getId(), EnumC30056o.f112122e.getId()) || Intrinsics.m123810e(it.getId(), EnumC30056o.f112124g.getId());
    }

    /* renamed from: M0 */
    public static final Unit m89729M0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String str) {
        m89744R0(interfaceC53449i1, str);
        m89738P0(interfaceC53449i12, true);
        return Unit.f159932a;
    }

    /* renamed from: M1 */
    public static final boolean m89730M1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: N0 */
    public static final Unit m89732N0(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Modifier modifier, int i14, EnumC81214a enumC81214a, AbstractC78634e abstractC78634e, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m89723K0(contextInput, str, propertySearchCriteriaInput, modifier, i14, enumC81214a, abstractC78634e, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: N1 */
    public static final boolean m89733N1(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC30056o.f112124g.getId());
    }

    /* renamed from: O0 */
    public static final boolean m89735O0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O1 */
    public static final boolean m89736O1(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC30056o.f112125h.getId());
    }

    /* renamed from: P0 */
    public static final void m89738P0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P1 */
    public static final void m89739P1(@NotNull final String reviewId, final int i14, @NotNull C0083j reviewUpvoteViewModel, final ReviewItem.FeedbackAnalytics feedbackAnalytics, final InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(reviewUpvoteViewModel, "reviewUpvoteViewModel");
        Set setU1 = CollectionsKt.m123360u1(m89790j1().getValue().m95065m());
        setU1.add(reviewId);
        InterfaceC53449i1<C32107e> interfaceC53449i1M89790j1 = m89790j1();
        C32107e value = m89790j1().getValue();
        interfaceC53449i1M89790j1.setValue(value.m95056c((32703 & 1) != 0 ? value.reviewsList : null, (32703 & 2) != 0 ? value.filters : null, (32703 & 4) != 0 ? value.writeReviewData : null, (32703 & 8) != 0 ? value.reportReviewData : null, (32703 & 16) != 0 ? value.totalCount : 0, (32703 & 32) != 0 ? value.removedReviewIds : null, (32703 & 64) != 0 ? value.upvotedReviewIds : setU1, (32703 & 128) != 0 ? value.isLoading : false, (32703 & 256) != 0 ? value.sortSections : null, (32703 & 512) != 0 ? value.expando : null, (32703 & 1024) != 0 ? value.filteredStateAndCannotLoadMore : false, (32703 & 2048) != 0 ? value.searchData : null, (32703 & 4096) != 0 ? value.noResultsMessageFragment : null, (32703 & Segment.SIZE) != 0 ? value.isNewlyLoadedReviewListEmpty : false, (32703 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? value.popularMentionsData : null));
        C0083j.m233s3(reviewUpvoteViewModel, new ReviewUpvoteMutation(m89775e1(), reviewId, i14), null, new Function1() { // from class: gh2.g3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30108w3.m89742Q1(i14, feedbackAnalytics, reviewId, interfaceC74590v, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: Q0 */
    public static final String m89741Q0(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: Q1 */
    public static final Unit m89742Q1(int i14, ReviewItem.FeedbackAnalytics feedbackAnalytics, String str, InterfaceC74590v interfaceC74590v, AbstractC76863d result) {
        ReviewItem.ReviewInteractionSection reviewInteractionSection;
        Collection collectionM123527n;
        ClientSideAnalytics clientSideAnalytics;
        Object next;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof AbstractC76863d.Success)) {
            return Unit.f159932a;
        }
        C32107e value = m89790j1().getValue();
        ReviewItem reviewItem = (ReviewItem) CollectionsKt.m123365x0(value.m95062j(), i14);
        if (reviewItem == null) {
            return Unit.f159932a;
        }
        List<ReviewItem.ReviewInteractionSection> listM220471n = reviewItem.m220471n();
        if (listM220471n != null) {
            Iterator<T> it = listM220471n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ReviewItem.ReviewInteractionSection) next).getReviewInteractionType() == u53.f202039g) {
                    break;
                }
            }
            reviewInteractionSection = (ReviewItem.ReviewInteractionSection) next;
        } else {
            reviewInteractionSection = null;
        }
        List<ReviewItem.ReviewInteractionSection> listM220471n2 = reviewItem.m220471n();
        if (listM220471n2 != null) {
            collectionM123527n = new ArrayList();
            for (Object obj : listM220471n2) {
                if (((ReviewItem.ReviewInteractionSection) obj).getReviewInteractionType() != u53.f202039g) {
                    collectionM123527n.add(obj);
                }
            }
        } else {
            collectionM123527n = C41063f.m123527n();
        }
        AbstractC76863d.Success success = (AbstractC76863d.Success) result;
        String strM26037b = ((ReviewUpvoteMutation.Data) success.mo240752a()).getUpvotePropertyReviewWithAccessibility().getPrimaryDisplayString();
        String strM26036a = ((ReviewUpvoteMutation.Data) success.mo240752a()).getUpvotePropertyReviewWithAccessibility().getAccessibilityLabel();
        if (feedbackAnalytics != null && (clientSideAnalytics = feedbackAnalytics.getClientSideAnalytics()) != null && interfaceC74590v != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        if (reviewInteractionSection == null || !Intrinsics.m123810e(str, reviewItem.getId())) {
            return Unit.f159932a;
        }
        ReviewItem reviewItemM220458b = ReviewItem.m220458b(reviewItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt.m123319V0(C41062e.m123518e(new ReviewItem.ReviewInteractionSection(strM26037b, strM26036a, u53.f202039g, reviewInteractionSection.getIcon(), feedbackAnalytics)), collectionM123527n), null, null, null, null, 507903, null);
        List<ReviewItem> listM95062j = value.m95062j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM95062j, 10));
        for (ReviewItem reviewItem2 : listM95062j) {
            if (Intrinsics.m123810e(reviewItem2.getId(), str)) {
                reviewItem2 = reviewItemM220458b;
            }
            arrayList.add(reviewItem2);
        }
        m89790j1().setValue(value.m95056c((32703 & 1) != 0 ? value.reviewsList : arrayList, (32703 & 2) != 0 ? value.filters : null, (32703 & 4) != 0 ? value.writeReviewData : null, (32703 & 8) != 0 ? value.reportReviewData : null, (32703 & 16) != 0 ? value.totalCount : 0, (32703 & 32) != 0 ? value.removedReviewIds : null, (32703 & 64) != 0 ? value.upvotedReviewIds : null, (32703 & 128) != 0 ? value.isLoading : false, (32703 & 256) != 0 ? value.sortSections : null, (32703 & 512) != 0 ? value.expando : null, (32703 & 1024) != 0 ? value.filteredStateAndCannotLoadMore : false, (32703 & 2048) != 0 ? value.searchData : null, (32703 & 4096) != 0 ? value.noResultsMessageFragment : null, (32703 & Segment.SIZE) != 0 ? value.isNewlyLoadedReviewListEmpty : false, (32703 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? value.popularMentionsData : null));
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final void m89744R0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0189  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89747T(final hh2.ReviewFilterState r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89747T(hh2.a, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: U */
    public static final Unit m89749U(ReviewFilterState reviewFilterState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89747T(reviewFilterState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final InterfaceC0087n m89751V() {
        throw new IllegalStateException("no ReviewListViewModel provider available");
    }

    /* renamed from: W */
    public static final C0083j m89753W() {
        throw new IllegalStateException("no SharedUIMutationsViewModel provider available");
    }

    /* renamed from: X */
    public static final void m89755X(final Integer num, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        float fM48112A5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-72257690);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(num) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                num = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-72257690, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewListLoading (ReviewsList.kt:1511)");
            }
            if (C36490a.m109008e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(-382981899);
                fM48112A5 = C6543a.m28548a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-382931586);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), fM48112A5, 0.0f, 2, null), "ReviewListLoading");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C2027m.m7517a(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, C76975c.m241308e(242692618, true, new a(num), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3078, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.a3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30108w3.m89757Y(num, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: X0 */
    public static final PropertySearchCriteriaInput m89756X0(@NotNull PropertySearchCriteriaInput searchCriteria, boolean z14) {
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M146517a;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M146517a2;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M146517a3;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M146517a4;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        List<BooleanValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        List listM123533t = C41063f.m123533t(new BooleanValueInput(z14 ? "isFilteredSummary" : "isReviewsSummary", true));
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a != null && (abstractC46506w0M150478c = shoppingSearchCriteriaInputM146515a.m150478c()) != null && (listM146515a = abstractC46506w0M150478c.m146515a()) != null) {
            listM123533t.addAll(listM146515a);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(listM123533t);
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2 = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a2 == null || (abstractC46506w0M146517a = shoppingSearchCriteriaInputM146515a2.m150479d()) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0 = abstractC46506w0M146517a;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a3 = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a3 == null || (abstractC46506w0M146517a2 = shoppingSearchCriteriaInputM146515a3.m150480e()) == null) {
            abstractC46506w0M146517a2 = companion.m146517a();
        }
        AbstractC46506w0<List<DateValueInput>> abstractC46506w02 = abstractC46506w0M146517a2;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a4 = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a4 == null || (abstractC46506w0M146517a3 = shoppingSearchCriteriaInputM146515a4.m150481f()) == null) {
            abstractC46506w0M146517a3 = companion.m146517a();
        }
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w03 = abstractC46506w0M146517a3;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a5 = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a5 == null || (abstractC46506w0M146517a4 = shoppingSearchCriteriaInputM146515a5.m150482g()) == null) {
            abstractC46506w0M146517a4 = companion.m146517a();
        }
        return PropertySearchCriteriaInput.m161534b(searchCriteria, null, companion.m146519c(new ShoppingSearchCriteriaInput(presentM146518b, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w0M146517a4)), 1, null);
    }

    /* renamed from: Y */
    public static final Unit m89757Y(Integer num, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89755X(num, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: Y0 */
    public static final PropertySearchCriteriaInput m89758Y0(@NotNull PropertySearchCriteriaInput searchCriteriaInput) {
        SelectedValueInput selectedValueInput;
        SelectedValueInput selectedValueInput2;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M146517a;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M146517a2;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M146517a3;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M146517a4;
        List<SelectedValueInput> listM146515a;
        Object next;
        Object next2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = searchCriteriaInput.m161537d().m146515a();
        List<SelectedValueInput> listM146515a2 = (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null) ? null : abstractC46506w0M150482g.m146515a();
        if (listM146515a2 != null) {
            Iterator<T> it = listM146515a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (Intrinsics.m123810e(((SelectedValueInput) next2).getId(), EnumC30056o.f112124g.getId())) {
                    break;
                }
            }
            selectedValueInput = (SelectedValueInput) next2;
        } else {
            selectedValueInput = null;
        }
        if (listM146515a2 != null) {
            Iterator<T> it4 = listM146515a2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), EnumC30056o.f112125h.getId())) {
                    break;
                }
            }
            selectedValueInput2 = (SelectedValueInput) next;
        } else {
            selectedValueInput2 = null;
        }
        if (selectedValueInput != null && selectedValueInput2 != null) {
            return searchCriteriaInput;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2 = searchCriteriaInput.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a2 == null || (abstractC46506w0M146517a = shoppingSearchCriteriaInputM146515a2.m150478c()) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0 = abstractC46506w0M146517a;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a3 = searchCriteriaInput.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a3 == null || (abstractC46506w0M146517a2 = shoppingSearchCriteriaInputM146515a3.m150479d()) == null) {
            abstractC46506w0M146517a2 = companion.m146517a();
        }
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w02 = abstractC46506w0M146517a2;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a4 = searchCriteriaInput.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a4 == null || (abstractC46506w0M146517a3 = shoppingSearchCriteriaInputM146515a4.m150480e()) == null) {
            abstractC46506w0M146517a3 = companion.m146517a();
        }
        AbstractC46506w0<List<DateValueInput>> abstractC46506w03 = abstractC46506w0M146517a3;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a5 = searchCriteriaInput.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a5 == null || (abstractC46506w0M146517a4 = shoppingSearchCriteriaInputM146515a5.m150481f()) == null) {
            abstractC46506w0M146517a4 = companion.m146517a();
        }
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w04 = abstractC46506w0M146517a4;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a6 = searchCriteriaInput.m161537d().m146515a();
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2 = shoppingSearchCriteriaInputM146515a6 != null ? shoppingSearchCriteriaInputM146515a6.m150482g() : null;
        ArrayList arrayList = new ArrayList();
        if (abstractC46506w0M150482g2 != null && (listM146515a = abstractC46506w0M150482g2.m146515a()) != null) {
            arrayList.addAll(listM146515a);
        }
        if (selectedValueInput == null) {
            arrayList.add(new SelectedValueInput(EnumC30056o.f112124g.getId(), ""));
        }
        if (selectedValueInput2 == null) {
            arrayList.add(new SelectedValueInput(EnumC30056o.f112125h.getId(), ""));
        }
        return PropertySearchCriteriaInput.m161534b(searchCriteriaInput, null, companion.m146519c(new ShoppingSearchCriteriaInput(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, companion.m146519c(arrayList))), 1, null);
    }

    /* renamed from: Z */
    public static final void m89759Z(@NotNull final AbstractC30062p.a interaction, final ReviewItem.PhotoSection photoSection, InterfaceC3048a interfaceC3048a, final int i14) {
        ReviewItem.NavClickAnalytics navClickAnalytics;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-931656554);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(interaction) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(photoSection) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-931656554, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewPhotoGallery (ReviewsList.kt:1433)");
            }
            interfaceC3048aMo12172C.mo12271u(1189204399);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(interaction.getIndex());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1189206752);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(-1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final ClientSideAnalytics clientSideAnalytics = (photoSection == null || (navClickAnalytics = photoSection.getNavClickAnalytics()) == null) ? null : navClickAnalytics.getClientSideAnalytics();
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC3048aMo12172C.mo12271u(1189221814);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(photoSection) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: gh2.c3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30108w3.m89762a0(photoSection, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245676g = C78226i.m245676g(modifierM7571f, string, false, true, (Function0) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(1189230892);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(photoSection) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: gh2.d3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30108w3.m89765b0(photoSection, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM142520b = C45147c.m142520b(modifierM245676g, (Function0) objMo12199O4);
            int index = interaction.getIndex();
            List<ReviewItem.Photo> listM89663b = interaction.m89663b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM89663b, 10));
            for (ReviewItem.Photo photo : listM89663b) {
                arrayList.add(new ImageCarouselData(photo.getUrl(), photo.getDescription(), null, null, null, null, null, null, null, null, 1020, null));
            }
            PropertyGalleryFullScreenData propertyGalleryFullScreenData = new PropertyGalleryFullScreenData(null, arrayList);
            interfaceC3048aMo12172C.mo12271u(1189254121);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: gh2.e3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30108w3.m89768c0(interfaceC53434f1, interfaceC53434f12, clientSideAnalytics, interfaceC74590vM234673a, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C55895z.m174336G(modifierM142520b, propertyGalleryFullScreenData, index, "ReviewsTravellerImageCarousel", false, false, (Function1) objMo12199O5, interfaceC3048aMo12172C, 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.f3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30108w3.m89771d0(interaction, photoSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z0 */
    public static final boolean m89760Z0(ReviewsListQuery.Data bVar) {
        ReviewsListQuery.PropertyInfo dVarM197426a;
        ReviewsListQuery.ReviewInfo eVarM197429b;
        ReviewsListQuery.Summary gVarM197434e;
        return ((bVar == null || (dVarM197426a = bVar.getPropertyInfo()) == null || (eVarM197429b = dVarM197426a.getReviewInfo()) == null || (gVarM197434e = eVarM197429b.getSummary()) == null) ? null : gVarM197434e.getPaginateAction()) != null;
    }

    /* renamed from: a0 */
    public static final Unit m89762a0(ReviewItem.PhotoSection photoSection, InterfaceC74590v interfaceC74590v) {
        ReviewItem.IntersectionAnalytics intersectionAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        if (photoSection != null && (intersectionAnalytics = photoSection.getIntersectionAnalytics()) != null && (clientSideAnalytics = intersectionAnalytics.getClientSideAnalytics()) != null) {
            m89832x1(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final List<ReviewsSummaryQuery.PropertyReviewSummary> m89763a1(@NotNull ContextInput context, @NotNull String propertyId, @NotNull PropertySearchCriteriaInput searchCriteria, @NotNull EnumC81214a cacheStrategy, @NotNull AbstractC78634e batching, InterfaceC3048a interfaceC3048a, int i14) {
        List<ReviewsSummaryQuery.PropertyReviewSummary> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        interfaceC3048a.mo12271u(424885948);
        if (C3049b.m12463J()) {
            C3049b.m12472S(424885948, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.fetchReviewSummaryData (ReviewsList.kt:437)");
        }
        interfaceC3048a.mo12271u(435858407);
        boolean z14 = true;
        boolean zMo12268t = interfaceC3048a.mo12268t(context) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(propertyId)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new ReviewsSummaryQuery(context, propertyId, searchCriteria, false);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        ReviewsSummaryQuery c5725e = (ReviewsSummaryQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(c5725e, batching, false, false, interfaceC3048a, (AbstractC78634e.f322198a << 3) | ((i14 >> 9) & 112), 12);
        Object[] objArr = {c5725e, cacheStrategy};
        interfaceC3048a.mo12271u(435870965);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209699x) | interfaceC3048a.mo12203Q(c5725e);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(cacheStrategy)) && (i14 & 3072) != 2048) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new y(interfaceC0087nM209699x, c5725e, cacheStrategy, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167428h(objArr, (Function2) objMo12199O2, interfaceC3048a, 0);
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209699x.getState(), null, null, null, interfaceC3048a, 0, 7);
        ReviewsSummaryQuery.Data bVar = (ReviewsSummaryQuery.Data) ((AbstractC76863d) interfaceC53426d3M242495c.getValue()).mo240752a();
        List<ReviewsSummaryQuery.PropertyReviewSummary> listM26043a = bVar != null ? bVar.m26043a() : null;
        if (!(interfaceC53426d3M242495c.getValue() instanceof AbstractC76863d.Success) || ((list = listM26043a) != null && !list.isEmpty())) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return listM26043a;
        }
        C89025f.m279683f("ReviewsList", "No ReviewSummaries data found for propertyId: " + propertyId, C41077t.m123594n(TuplesKt.m122991a("ReviewSummaries", listM26043a == null ? "null" : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI), TuplesKt.m122991a("LoB", "Lodging")), null, interfaceC3048a, 6, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return null;
    }

    /* renamed from: b0 */
    public static final Unit m89765b0(ReviewItem.PhotoSection photoSection, InterfaceC74590v interfaceC74590v) {
        ReviewItem.ExitAnalytics exitAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        if (photoSection != null && (exitAnalytics = photoSection.getExitAnalytics()) != null && (clientSideAnalytics = exitAnalytics.getClientSideAnalytics()) != null) {
            m89832x1(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final void m89766b1(@NotNull String filterTypeId, @NotNull String value, @NotNull InterfaceC0087n<ReviewsListQuery.Data> reviewListViewModel, @NotNull EnumC30056o reviewFilterType) {
        Intrinsics.checkNotNullParameter(filterTypeId, "filterTypeId");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(reviewListViewModel, "reviewListViewModel");
        Intrinsics.checkNotNullParameter(reviewFilterType, "reviewFilterType");
        if (m89790j1().getValue().getIsLoading()) {
            return;
        }
        m89712G1(filterTypeId, value, reviewFilterType);
        m89790j1().setValue(new C32107e(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null));
        InterfaceC0087n.a.m243a(reviewListViewModel, new ReviewsListQuery(m89775e1(), m89796l1(), m89784h1(), m89793k1()), EnumC81214a.f335354d, null, false, 12, null);
    }

    /* renamed from: c0 */
    public static final Unit m89768c0(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, int i14) {
        if (interfaceC53434f1.getIntValue() != i14) {
            interfaceC53434f12.setIntValue(interfaceC53434f1.getIntValue());
            interfaceC53434f1.setIntValue(i14);
            boolean z14 = i14 > interfaceC53434f12.getIntValue();
            if (clientSideAnalytics != null) {
                String str = clientSideAnalytics.getReferrerId() + (z14 ? ".ReviewsOverlay.MediaGallery.clickRight" : ".ReviewsOverlay.MediaGallery.clickLeft");
                String linkName = clientSideAnalytics.getLinkName();
                vr0 eventType = clientSideAnalytics.getEventType();
                InterfaceC74590v.a.m234672f(interfaceC74590v, linkName, str, eventType != null ? eventType.getRawValue() : null, null, 8, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final boolean m89769c1(String str, List<ReviewItem> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(((ReviewItem) it.next()).getId(), str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public static final Unit m89771d0(AbstractC30062p.a aVar, ReviewItem.PhotoSection photoSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89759Z(aVar, photoSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final ReviewsListQuery.ReviewInfo m89772d1(ReviewsListQuery.Data bVar) {
        return bVar.getPropertyInfo().getReviewInfo();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89774e0(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, java.lang.String r22, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<n00.ProductReviewSummaryQuery.Data>> r23, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p793yz.ProductReviewDetailsQuery.Data>> r24, @org.jetbrains.annotations.NotNull final hh2.ReviewFilterState r25, kotlin.jvm.functions.Function1<? super hh2.AbstractC32104b, kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89774e0(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, java.lang.String, n0.d3, n0.d3, hh2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: e1 */
    public static final ContextInput m89775e1() {
        ContextInput contextInput = f112344e;
        if (contextInput != null) {
            return contextInput;
        }
        Intrinsics.m123828w("contextInput");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89777f0(androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r47, java.lang.String r48, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<n00.ProductReviewSummaryQuery.Data>> r49, final p793yz.ProductReviewDetailsQuery.Data r50, @org.jetbrains.annotations.NotNull final hh2.ReviewFilterState r51, kotlin.jvm.functions.Function1<? super hh2.AbstractC32104b, kotlin.Unit> r52, kotlin.jvm.functions.Function0<kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89777f0(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, java.lang.String, n0.d3, yz.a$c, hh2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: f1 */
    public static final AbstractC53500u1<InterfaceC0087n<ReviewsListQuery.Data>> m89778f1() {
        return f112341b;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89780g0(@org.jetbrains.annotations.NotNull final md0.ContextInput r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r20, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, wz2.EnumC81214a r23, vz2.AbstractC78634e r24, java.lang.String r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30108w3.m89780g0(md0.u40, java.lang.String, md0.w23, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, wz2.a, vz2.e, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: g1 */
    public static final AbstractC53500u1<C0083j> m89781g1() {
        return f112340a;
    }

    /* renamed from: h0 */
    public static final Unit m89783h0(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Modifier modifier, Function1 function1, EnumC81214a enumC81214a, AbstractC78634e abstractC78634e, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89780g0(contextInput, str, propertySearchCriteriaInput, modifier, function1, enumC81214a, abstractC78634e, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h1 */
    public static final PaginationInput m89784h1() {
        PaginationInput paginationInput = f112347h;
        if (paginationInput != null) {
            return paginationInput;
        }
        Intrinsics.m123828w("pagination");
        return null;
    }

    /* renamed from: i0 */
    public static final Unit m89786i0(AbstractC32104b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: i1 */
    public static final List<EnumC30050n> m89787i1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(EnumC30050n.f112099d);
        arrayList.add(EnumC30050n.f112100e);
        arrayList.add(EnumC30050n.f112104i);
        arrayList.add(EnumC30050n.f112101f);
        arrayList.add(EnumC30050n.f112106k);
        arrayList.add(EnumC30050n.f112102g);
        arrayList.add(EnumC30050n.f112105j);
        arrayList.add(EnumC30050n.f112103h);
        return arrayList;
    }

    /* renamed from: j0 */
    public static final Unit m89789j0() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: j1 */
    public static final InterfaceC53449i1<C32107e> m89790j1() {
        InterfaceC53449i1<C32107e> interfaceC53449i1 = f112343d;
        if (interfaceC53449i1 != null) {
            return interfaceC53449i1;
        }
        Intrinsics.m123828w("reviewsListState");
        return null;
    }

    /* renamed from: k0 */
    public static final boolean m89792k0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    @NotNull
    /* renamed from: k1 */
    public static final PropertySearchCriteriaInput m89793k1() {
        PropertySearchCriteriaInput propertySearchCriteriaInput = f112346g;
        if (propertySearchCriteriaInput != null) {
            return propertySearchCriteriaInput;
        }
        Intrinsics.m123828w("searchCriteriaInput");
        return null;
    }

    /* renamed from: l0 */
    public static final void m89795l0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: l1 */
    public static final String m89796l1() {
        String str = f112345f;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("searchPropertyId");
        return null;
    }

    /* renamed from: m0 */
    public static final Unit m89798m0(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m89795l0(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m1 */
    public static final void m89799m1(InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n) {
        if (m89790j1().getValue().getIsLoading()) {
            return;
        }
        InterfaceC53449i1<C32107e> interfaceC53449i1M89790j1 = m89790j1();
        C32107e value = m89790j1().getValue();
        interfaceC53449i1M89790j1.setValue(value.m95056c((32703 & 1) != 0 ? value.reviewsList : null, (32703 & 2) != 0 ? value.filters : null, (32703 & 4) != 0 ? value.writeReviewData : null, (32703 & 8) != 0 ? value.reportReviewData : null, (32703 & 16) != 0 ? value.totalCount : 0, (32703 & 32) != 0 ? value.removedReviewIds : null, (32703 & 64) != 0 ? value.upvotedReviewIds : null, (32703 & 128) != 0 ? value.isLoading : true, (32703 & 256) != 0 ? value.sortSections : null, (32703 & 512) != 0 ? value.expando : null, (32703 & 1024) != 0 ? value.filteredStateAndCannotLoadMore : false, (32703 & 2048) != 0 ? value.searchData : null, (32703 & 4096) != 0 ? value.noResultsMessageFragment : null, (32703 & Segment.SIZE) != 0 ? value.isNewlyLoadedReviewListEmpty : false, (32703 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? value.popularMentionsData : null));
        m89802n1(m89784h1());
        m89697B1(m89758Y0(m89793k1()));
        InterfaceC0087n.a.m243a(interfaceC0087n, new ReviewsListQuery(m89775e1(), m89796l1(), m89784h1(), m89793k1()), EnumC81214a.f335354d, null, false, 12, null);
    }

    /* renamed from: n0 */
    public static final Unit m89801n0(InterfaceC53449i1 interfaceC53449i1) {
        m89795l0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: n1 */
    public static final void m89802n1(PaginationInput paginationInput) {
        AbstractC46506w0.Present present = new AbstractC46506w0.Present(10);
        Integer numM146515a = paginationInput.m150057b().m146515a();
        m89838z1(new PaginationInput(present, new AbstractC46506w0.Present(Integer.valueOf((numM146515a != null ? numM146515a.intValue() : 0) + 10))));
    }

    /* renamed from: o0 */
    public static final Unit m89804o0(Modifier modifier, Function1 function1, String str, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, ReviewFilterState reviewFilterState, Function1 function12, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89774e0(modifier, function1, str, interfaceC53426d3, interfaceC53426d32, reviewFilterState, function12, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o1 */
    public static final ReviewFlag.ReviewFlag m89805o1(ReviewsListQuery.Data bVar) {
        ReviewFlag.ReviewFlag reviewFlag = m89772d1(bVar).getReviewFlag().getReviewFlag();
        if (reviewFlag != null) {
            ReviewFlag.ReviewFlagDialog reviewFlagDialog = reviewFlag.getReviewFlagDialog();
            if ((reviewFlagDialog != null ? reviewFlagDialog.getReviewFlagDialog() : null) != null) {
                return reviewFlag;
            }
        }
        return null;
    }

    /* renamed from: p0 */
    public static final Unit m89807p0(AbstractC32104b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p1 */
    public static final void m89808p1(ReviewFlag.ReviewFlag reviewFlag, String str, String str2, C20520z c20520z, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        ReviewFlag.ReviewFlag reviewFlagM121552p;
        ReviewFlagDialog reviewFlagDialog;
        ReviewFlagDialog.Toolbar toolbar;
        if (reviewFlag == null || (reviewFlagM121552p = C40489h.m121552p(reviewFlag)) == null) {
            return;
        }
        ReviewFlag.ReviewFlagDialog reviewFlagDialog2 = reviewFlagM121552p.getReviewFlagDialog();
        String title = (reviewFlagDialog2 == null || (reviewFlagDialog = reviewFlagDialog2.getReviewFlagDialog()) == null || (toolbar = reviewFlagDialog.getToolbar()) == null) ? null : toolbar.getTitle();
        if (title == null) {
            title = "";
        }
        c20520z.m59848h(new FullScreenDialogData(title, null, null, null, null, null, C76975c.m241306c(852275964, true, new z(reviewFlagM121552p, str, str2, function1, c20520z, function12, interfaceC84103o0, c2749h3)), 0, null, 446, null));
    }

    /* renamed from: q0 */
    public static final Unit m89810q0() {
        return Unit.f159932a;
    }

    /* renamed from: q1 */
    public static final void m89811q1(PaginationInput paginationInput) {
        m89838z1(new PaginationInput(paginationInput.m150056a(), new AbstractC46506w0.Present(0)));
    }

    /* renamed from: r0 */
    public static final Unit m89813r0(Modifier modifier, Function1 function1, String str, InterfaceC53426d3 interfaceC53426d3, ProductReviewDetailsQuery.Data cVar, ReviewFilterState reviewFilterState, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89777f0(modifier, function1, str, interfaceC53426d3, cVar, reviewFilterState, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r1 */
    public static final List<ReviewItem> m89814r1(ReviewsListQuery.Data bVar) {
        ArrayList arrayList;
        ReviewsListQuery.ReviewInfo eVarM89772d1;
        ReviewsList reviewsListM197433d;
        List<ReviewsList.Review> listM220798b;
        if (bVar == null || (eVarM89772d1 = m89772d1(bVar)) == null || (reviewsListM197433d = eVarM89772d1.getReviewsList()) == null || (listM220798b = reviewsListM197433d.m220798b()) == null) {
            arrayList = null;
        } else {
            List<ReviewsList.Review> list = listM220798b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ReviewsList.Review) it.next()).getReviewItem());
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: s0 */
    public static final int m89816s0(LazyListState lazyListState) {
        return lazyListState.m7718t().getTotalItemsCount();
    }

    @NotNull
    /* renamed from: s1 */
    public static final Function3<AbstractC30062p, ReviewItem, Integer, Unit> m89817s1(@NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        interfaceC3048a.mo12271u(1501305664);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1501305664, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.reviewsInteractionHandler (ReviewsList.kt:922)");
        }
        interfaceC3048a.mo12271u(53909759);
        final C20520z c20520z = new C20520z();
        c20520z.m59846d(interfaceC3048a, C20520z.f70476c);
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(53911277);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C2749h3();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final C2749h3 c2749h3 = (C2749h3) objMo12199O;
        interfaceC3048a.mo12262r();
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O2 = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        final C0083j c0083j = (C0083j) interfaceC3048a.mo12231e(f112340a);
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        C18467w0.m46480b(null, c2749h3, EnumC68193r.f272842d, interfaceC3048a, 432, 1);
        interfaceC3048a.mo12271u(53924836);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c0083j) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12203Q(c20520z) | interfaceC3048a.mo12203Q(coroutineScope) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(launchUrl)) || (i14 & 6) == 4);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            Object obj = new Function3() { // from class: gh2.l2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return C30108w3.m89820t1(c0083j, interfaceC74590vM234673a, c20520z, c2749h3, coroutineScope, launchUrl, (AbstractC30062p) obj2, (ReviewItem) obj3, ((Integer) obj4).intValue());
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O3 = obj;
        }
        Function3<AbstractC30062p, ReviewItem, Integer, Unit> function3 = (Function3) objMo12199O3;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function3;
    }

    /* renamed from: t0 */
    public static final int m89819t0(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: t1 */
    public static final Unit m89820t1(C0083j c0083j, InterfaceC74590v interfaceC74590v, C20520z c20520z, C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, Function1<? super String, Unit> function1, AbstractC30062p abstractC30062p, ReviewItem reviewItem, int i14) {
        ReviewItem.ReviewInteractionSection reviewInteractionSection;
        if (abstractC30062p instanceof AbstractC30062p.c) {
            String id4 = reviewItem.getId();
            List<ReviewItem.ReviewInteractionSection> listM220471n = reviewItem.m220471n();
            m89739P1(id4, i14, c0083j, (listM220471n == null || (reviewInteractionSection = (ReviewItem.ReviewInteractionSection) CollectionsKt.m123361v0(listM220471n)) == null) ? null : reviewInteractionSection.getFeedbackAnalytics(), interfaceC74590v);
        } else if (abstractC30062p instanceof AbstractC30062p.b) {
            ReviewFlag.ReviewFlag reportReviewData = m89790j1().getValue().getReportReviewData();
            String id5 = reviewItem.getId();
            String brandType = reviewItem.getBrandType();
            if (brandType == null) {
                brandType = "";
            }
            m89808p1(reportReviewData, id5, brandType, c20520z, c2749h3, interfaceC84103o0, function1, new Function1() { // from class: gh2.x2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C30108w3.m89823u1((String) obj);
                }
            });
        } else {
            if (!(abstractC30062p instanceof AbstractC30062p.a)) {
                throw new NoWhenBranchMatchedException();
            }
            c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(-395587999, true, new a0(abstractC30062p, reviewItem)), 0, null, 447, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m89822u0(int i14, InterfaceC53449i1 interfaceC53449i1, ReviewFilterState reviewFilterState, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d3, LazyListState lazyListState) {
        boolean z14 = false;
        boolean z15 = i14 != -1 && i14 < m89819t0(interfaceC53426d3);
        if (interfaceC53449i1.getValue() == EnumC30050n.f112102g) {
            if (z15 && reviewFilterState.getSearchTerm().length() > 0) {
                z14 = true;
            }
            z15 = z14;
        }
        if (z15) {
            C84086k.m264625d(interfaceC84103o0, null, null, new q(interfaceC53449i1, lazyListState, i14, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: u1 */
    public static final Unit m89823u1(String reviewId) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Set setU1 = CollectionsKt.m123360u1(m89790j1().getValue().m95060h());
        setU1.add(reviewId);
        List<ReviewItem> listM95062j = m89790j1().getValue().m95062j();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM95062j) {
            if (!Intrinsics.m123810e(((ReviewItem) obj).getId(), reviewId)) {
                arrayList.add(obj);
            }
        }
        List listT1 = CollectionsKt.m123358t1(arrayList);
        InterfaceC53449i1<C32107e> interfaceC53449i1M89790j1 = m89790j1();
        C32107e value = m89790j1().getValue();
        interfaceC53449i1M89790j1.setValue(value.m95056c((32703 & 1) != 0 ? value.reviewsList : listT1, (32703 & 2) != 0 ? value.filters : null, (32703 & 4) != 0 ? value.writeReviewData : null, (32703 & 8) != 0 ? value.reportReviewData : null, (32703 & 16) != 0 ? value.totalCount : 0, (32703 & 32) != 0 ? value.removedReviewIds : setU1, (32703 & 64) != 0 ? value.upvotedReviewIds : null, (32703 & 128) != 0 ? value.isLoading : false, (32703 & 256) != 0 ? value.sortSections : null, (32703 & 512) != 0 ? value.expando : null, (32703 & 1024) != 0 ? value.filteredStateAndCannotLoadMore : false, (32703 & 2048) != 0 ? value.searchData : null, (32703 & 4096) != 0 ? value.noResultsMessageFragment : null, (32703 & Segment.SIZE) != 0 ? value.isNewlyLoadedReviewListEmpty : false, (32703 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? value.popularMentionsData : null));
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m89825v0(List list, InterfaceC53449i1 interfaceC53449i1, String str, float f14, boolean z14, boolean z15, boolean z16, ProductReviewDetailsQuery.Data cVar, Function1 function1, Function0 function0, float f15, ReviewFilterState reviewFilterState, InterfaceC0087n interfaceC0087n, Function1 function12, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53426d3 interfaceC53426d3, Function3 function3, InterfaceC2252x LazyColumn) {
        InterfaceC2252x interfaceC2252x;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1734219908, true, new b(f14)), 3, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            switch (x.f112429a[((EnumC30050n) it.next()).ordinal()]) {
                case 1:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C29971b.f111852a.m89413a(), 3, null);
                    continue;
                case 2:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(146620044, true, new c(cVar, function1)), 3, null);
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-720461693, true, new d(z15, z16)), 3, null);
                    continue;
                case 3:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1380684331, true, new e(cVar)), 3, null);
                    if (!z14 && z15 && z16) {
                        InterfaceC2252x.m8447f(LazyColumn, null, null, C29971b.f111852a.m89414b(), 3, null);
                        break;
                    }
                    break;
                case 4:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1680218678, true, new f(function0, f15, reviewFilterState, interfaceC0087n, function12, interfaceC53449i12, interfaceC53449i13)), 3, null);
                    break;
                case 5:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-446154391, true, new g(function0, reviewFilterState, interfaceC53449i12, interfaceC0087n, function12)), 3, null);
                    break;
                case 6:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(787909896, true, new h(interfaceC53426d3)), 3, null);
                    break;
                case 7:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(2021974183, true, new i(reviewFilterState, interfaceC0087n, function12, interfaceC53449i13)), 3, null);
                    break;
                case 8:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1038928826, true, new j(cVar)), 3, null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (m89790j1().getValue().getNoResultsMessageFragment() == null || !m89790j1().getValue().m95062j().isEmpty()) {
            interfaceC2252x = LazyColumn;
        } else {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C29971b.f111852a.m89415c(), 3, null);
            interfaceC2252x = LazyColumn;
        }
        if (((Number) interfaceC53449i1.getValue()).intValue() == 0 && str != null) {
            Iterator<ReviewItem> it4 = m89790j1().getValue().m95062j().iterator();
            int i14 = 0;
            while (true) {
                if (!it4.hasNext()) {
                    i14 = -1;
                } else if (!Intrinsics.m123810e(it4.next().getId(), str)) {
                    i14++;
                }
            }
            if (i14 != -1) {
                interfaceC53449i1.setValue(Integer.valueOf(list.size() + i14));
            }
        }
        List<ReviewItem> listM95062j = m89790j1().getValue().m95062j();
        interfaceC2252x.mo7967j(listM95062j.size(), new m(new Function2() { // from class: gh2.b3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C30108w3.m89828w0(((Integer) obj).intValue(), (ReviewItem) obj2);
            }
        }, listM95062j), new n(listM95062j), C76975c.m241306c(-1091073711, true, new o(listM95062j, function3, z16, z14)));
        if (m89790j1().getValue().getShouldShowFooter()) {
            C29971b c29971b = C29971b.f111852a;
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, c29971b.m89416d(), 3, null);
            InterfaceC2252x.m8447f(LazyColumn, null, null, c29971b.m89417e(), 3, null);
            InterfaceC2252x.m8447f(LazyColumn, null, null, c29971b.m89418f(), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: v1 */
    public static final void m89826v1(@NotNull List<ReviewItem> list, TravelerSortAndFilter.SortAndFilter sortAndFilter, WriteReviewLink.WriteReviewLink writeReviewLink, ReviewFlag.ReviewFlag reviewFlag, int i14, TravelerSortAndFilter.SortAndFilter sortAndFilter2, ReviewsListQuery.ReviewsExpando fVar, boolean z14, TravelerSortAndFilter.SortAndFilter sortAndFilter3, NoResultsMessageFragment noResultsMessageFragment, TravelerSortAndFilter.SortAndFilter sortAndFilter4) {
        List listM123527n;
        List listM123527n2;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!m89769c1(((ReviewItem) obj).getId(), m89790j1().getValue().m95062j())) {
                arrayList.add(obj);
            }
        }
        List listT1 = CollectionsKt.m123358t1(arrayList);
        if (!listT1.isEmpty() || (list.isEmpty() && noResultsMessageFragment != null)) {
            List listT12 = CollectionsKt.m123358t1(m89790j1().getValue().m95062j());
            listT12.addAll(listT1);
            if (sortAndFilter == null || (listM123527n = C41062e.m123518e(sortAndFilter)) == null) {
                listM123527n = C41063f.m123527n();
            }
            List list2 = listM123527n;
            Set<String> setM95060h = m89790j1().getValue().m95060h();
            if (sortAndFilter2 == null || (listM123527n2 = C41062e.m123518e(sortAndFilter2)) == null) {
                listM123527n2 = C41063f.m123527n();
            }
            m89790j1().setValue(new C32107e(listT12, list2, writeReviewLink, reviewFlag, i14, setM95060h, null, false, listM123527n2, fVar, z14, sortAndFilter3, noResultsMessageFragment, list.isEmpty(), sortAndFilter4, 64, null));
        }
    }

    /* renamed from: w0 */
    public static final Object m89828w0(int i14, ReviewItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getId();
    }

    /* renamed from: w1 */
    public static final void m89829w1(String str, InterfaceC0087n<ReviewsListQuery.Data> interfaceC0087n) {
        EnumC30056o enumC30056o = EnumC30056o.f112124g;
        m89766b1(enumC30056o.getId(), str, interfaceC0087n, enumC30056o);
    }

    /* renamed from: x0 */
    public static final boolean m89831x0() {
        return m89790j1().getValue().getCanLoadMore();
    }

    /* renamed from: x1 */
    public static final void m89832x1(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        String linkName = clientSideAnalytics.getLinkName();
        String referrerId = clientSideAnalytics.getReferrerId();
        vr0 eventType = clientSideAnalytics.getEventType();
        InterfaceC74590v.a.m234672f(interfaceC74590v, linkName, referrerId, eventType != null ? eventType.getRawValue() : null, null, 8, null);
    }

    /* renamed from: y0 */
    public static final Unit m89834y0(InterfaceC0087n interfaceC0087n) {
        m89799m1(interfaceC0087n);
        return Unit.f159932a;
    }

    /* renamed from: y1 */
    public static final void m89835y1(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "<set-?>");
        f112344e = contextInput;
    }

    /* renamed from: z0 */
    public static final InterfaceC53418c0 m89837z0(Function0 function0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new p(function0);
    }

    /* renamed from: z1 */
    public static final void m89838z1(@NotNull PaginationInput paginationInput) {
        Intrinsics.checkNotNullParameter(paginationInput, "<set-?>");
        f112347h = paginationInput;
    }
}
