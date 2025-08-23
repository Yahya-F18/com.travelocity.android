package xg2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.C9064R;
import db3.C21571b;
import du3.C23268a;
import eb3.C24469a;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import ge.EgdsStandardMessagingCard;
import gq1.C30572q;
import hq1.C32718a;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.Mark;
import kotlin.C20520z;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma3.EnumC46542e;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.uh1;
import md0.vr0;
import md0.x82;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import mr1.C53095d;
import nd3.EnumC54975x;
import ni2.C55186f;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import nq1.ImageCarouselData;
import org.jetbrains.annotations.NotNull;
import p396l2.C42773v;
import p469o9.C57178i;
import p497oy.LodgingGalleryCarousel;
import p497oy.LodgingHeader;
import p497oy.LodgingLinkMessage;
import p497oy.LodgingMediaItem;
import p509p9.EnumC59715h;
import p556qy.PropertyContentQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import rb2.C64031b;
import rf2.C65352a0;
import rf2.PropertyDetailsOpenUrlSignal;
import rz2.C66903q;
import s72.C68042r;
import sc2.C68226j0;
import sf2.C68654a;
import sy.AboutThisHost;
import sy.AboutThisProperty;
import sy.Amenities;
import sy.ImportantInfo;
import sy.Policies;
import sy.PropertyContent;
import sy.PropertyContentExpando;
import sy.PropertyContentItemGraphics;
import sy.PropertyContentItemImages;
import sy.PropertyContentItemMarkup;
import sy.PropertyContentItemText;
import sy.PropertyContentItemTexts;
import sy.PropertyContentLeadingGraphic;
import sy.PropertyContentSectionAction;
import sy.PropertyContentSectionDetailedDialog;
import sy.PropertyContentSectionDialog;
import sy.PropertyContentSectionGroup;
import sy.PropertyContentSectionHeader;
import sy.PropertyContentSectionListTypeDialog;
import sy.PropertyContentText;
import sy.SpecialFeatures;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xg2.AbstractC82828c;
import xg2.C82835d2;
import xl2.C83221g;
import xl2.ProductBottomSheetAttributes;
import xv3.InterfaceC84103o0;
import za2.C86982b;

/* compiled from: PropertyContent.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aU\u0010\r\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0083\u0001\u0010\u0019\u001a\u00020\f2\u001a\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001am\u0010\u001c\u001a\u00020\f2\u001a\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f2\u0006\u0010\u001b\u001a\u00020\u00132\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010!\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"\u001a?\u0010&\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b&\u0010'\u001ag\u00100\u001a\u00020\f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000f2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*2\u0006\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b0\u00101\u001a\u008d\u0001\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u00103\u001a\u00020\u00132\b\b\u0002\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*2\b\b\u0002\u00104\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b5\u00106\u001a\u0089\u0001\u00107\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00102\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u00132\b\b\u0002\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*2\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b7\u00108\u001a\u0089\u0001\u00109\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00102\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u00132\b\b\u0002\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*2\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b9\u00108\u001a\u0085\u0001\u0010:\u001a\u00020\f2\u0006\u00102\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\u0006\u0010\u0015\u001a\u00020\u00132\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*2\b\b\u0002\u00104\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b:\u00106\u001a/\u0010>\u001a\u00020=2\u0006\u00103\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u0013H\u0003¢\u0006\u0004\b>\u0010?\u001a!\u0010B\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bB\u0010C\u001a9\u0010G\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\u001e2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bG\u0010H\u001aO\u0010M\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u000f2\b\u0010L\u001a\u0004\u0018\u00010K2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0003¢\u0006\u0004\bM\u0010N\u001a\u0019\u0010O\u001a\u00020\u00132\b\u0010L\u001a\u0004\u0018\u00010KH\u0003¢\u0006\u0004\bO\u0010P\u001a\u0017\u0010Q\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0011H\u0003¢\u0006\u0004\bQ\u0010R\u001aw\u0010V\u001a\u00020\f2\u0006\u0010S\u001a\u00020I2\u0006\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010T\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u00020\u0013H\u0003¢\u0006\u0004\bV\u0010W\u001ae\u0010[\u001a\u00020\f2\u0006\u0010Y\u001a\u00020X2\b\b\u0002\u0010Z\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b[\u0010\\\u001ag\u0010a\u001a\u00020\f2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010`\u001a\u0004\u0018\u00010_2\b\b\u0002\u0010Z\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\ba\u0010b\u001ae\u0010h\u001a\u00020\f2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u000f2\u0006\u0010e\u001a\u00020\u001e2\u0006\u0010f\u001a\u00020_2\u0006\u0010g\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\bh\u0010i\u001a/\u0010j\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u0013H\u0003¢\u0006\u0004\bj\u0010k\u001a\u0019\u0010m\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010lH\u0003¢\u0006\u0004\bm\u0010n\u001a\u0019\u0010p\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010oH\u0003¢\u0006\u0004\bp\u0010q\u001a)\u0010s\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010r2\u0006\u0010f\u001a\u00020_2\u0006\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\bs\u0010t\u001a\u0019\u0010v\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010uH\u0003¢\u0006\u0004\bv\u0010w\u001a\u0019\u0010y\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010xH\u0003¢\u0006\u0004\by\u0010z\u001a[\u0010\u0083\u0001\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010{\u001a\u0004\u0018\u00010E2\b\u0010|\u001a\u0004\u0018\u00010E2\b\u0010~\u001a\u0004\u0018\u00010}2\n\b\u0002\u0010\u007f\u001a\u0004\u0018\u00010E2\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u0013H\u0003¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001aK\u0010\u0088\u0001\u001a\u00020\f*\u00030\u0085\u00012\b\u0010{\u001a\u0004\u0018\u00010E2\b\u0010|\u001a\u0004\u0018\u00010E2\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u00132\t\b\u0002\u0010\u0087\u0001\u001a\u00020_H\u0003¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a,\u0010\u008a\u0001\u001a\u00020\f*\u00030\u0085\u00012\b\u0010\u007f\u001a\u0004\u0018\u00010E2\t\b\u0002\u0010\u0087\u0001\u001a\u00020_H\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a2\u0010\u008e\u0001\u001a\u00020\f2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-H\u0003¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a3\u0010\u0092\u0001\u001a\u00020\f2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0090\u00012\u0013\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0-H\u0003¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u001e\u0010\u0096\u0001\u001a\u00020\f2\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0003¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a@\u0010\u009c\u0001\u001a\u00020\f2\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00012\u0010\b\u0002\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u009a\u00012\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*H\u0003¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u001e\u0010 \u0001\u001a\u00020\f2\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u0001H\u0003¢\u0006\u0006\b \u0001\u0010¡\u0001\u001a>\u0010£\u0001\u001a\u00020\f2\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010¢\u00012\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*2\u000e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u009a\u0001H\u0003¢\u0006\u0006\b£\u0001\u0010¤\u0001\u001a\u001e\u0010¦\u0001\u001a\u00020\f2\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0003¢\u0006\u0006\b¦\u0001\u0010§\u0001\u001a\u001e\u0010ª\u0001\u001a\u00020\f2\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0003¢\u0006\u0006\bª\u0001\u0010«\u0001\u001a8\u0010¯\u0001\u001a\u00020\f2\t\b\u0002\u0010¬\u0001\u001a\u00020\u00132\u0019\u0010^\u001a\u0015\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\f0-¢\u0006\u0003\b®\u0001H\u0003¢\u0006\u0006\b¯\u0001\u0010°\u0001\u001a+\u0010²\u0001\u001a\u00020\f2\t\b\u0002\u0010±\u0001\u001a\u00020=2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\f0*H\u0003¢\u0006\u0006\b²\u0001\u0010³\u0001\u001an\u0010»\u0001\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\t\b\u0002\u0010´\u0001\u001a\u00020\u00132\n\b\u0002\u0010¶\u0001\u001a\u00030µ\u00012\n\b\u0002\u0010¸\u0001\u001a\u00030·\u00012\b\b\u0002\u0010e\u001a\u00020\u001e2#\u0010^\u001a\u001f\u0012\u0015\u0012\u00130\u0013¢\u0006\u000e\b¹\u0001\u0012\t\bº\u0001\u0012\u0004\b\b(`\u0012\u0004\u0012\u00020\f0-H\u0003¢\u0006\u0006\b»\u0001\u0010¼\u0001\u001a+\u0010¾\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f*\u00030½\u0001H\u0000¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001a\u0019\u0010Á\u0001\u001a\u00020\u0013*\u0005\u0018\u00010À\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0019\u0010Ã\u0001\u001a\u00020\u0013*\u0005\u0018\u00010À\u0001H\u0002¢\u0006\u0006\bÃ\u0001\u0010Â\u0001\u001a\u0019\u0010Å\u0001\u001a\u00020\u0013*\u0005\u0018\u00010Ä\u0001H\u0002¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0019\u0010È\u0001\u001a\u00020\u0013*\u0005\u0018\u00010Ç\u0001H\u0002¢\u0006\u0006\bÈ\u0001\u0010É\u0001\u001a\u0018\u0010Ê\u0001\u001a\u00020\u0013*\u0004\u0018\u00010KH\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0019\u0010Í\u0001\u001a\u00020\u0013*\u0005\u0018\u00010Ì\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0018\u0010Ï\u0001\u001a\u00020\u0013*\u0004\u0018\u00010KH\u0002¢\u0006\u0006\bÏ\u0001\u0010Ë\u0001\u001a\u0018\u0010Ð\u0001\u001a\u00020\u0013*\u0004\u0018\u00010IH\u0002¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0018\u0010Ô\u0001\u001a\u00030Ó\u0001*\u00030Ò\u0001H\u0002¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ó\u0001*\u0005\u0018\u00010Ö\u0001H\u0002¢\u0006\u0006\b×\u0001\u0010Ø\u0001\u001a\u0019\u0010Ú\u0001\u001a\u00020\u0013*\u0005\u0018\u00010Ù\u0001H\u0002¢\u0006\u0006\bÚ\u0001\u0010Û\u0001\u001a\u0012\u0010Ü\u0001\u001a\u00020\u0013H\u0003¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001\u001a2\u0010Þ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020_0\u00102\b\u0010e\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u00104\u001a\u00020\u0013H\u0002¢\u0006\u0006\bÞ\u0001\u0010ß\u0001\u001a5\u0010á\u0001\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\t\u0010à\u0001\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0006\bá\u0001\u0010â\u0001\u001a/\u0010ä\u0001\u001a\u00020\u00132\n\u0010à\u0001\u001a\u0005\u0018\u00010Ù\u00012\u0007\u0010ã\u0001\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0006\bä\u0001\u0010å\u0001\"\u0019\u0010è\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001¨\u0006é\u0001"}, m122960d2 = {"Luz2/d;", "Lqy/i$c;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "P0", "(Luz2/d;Landroidx/compose/ui/Modifier;Liz2/c;Lma/w0;Lma/w0;Landroidx/compose/runtime/a;II)V", "", "Lkotlin/Pair;", "Lsy/hh;", "data", "", "showBeginningSpacer", "showEndingDivider", "Lqy/i$a;", "cancellationPolicyInfo", "showCardContent", "O0", "(Ljava/util/List;Landroidx/compose/ui/Modifier;ZZLma/w0;Lma/w0;Lqy/i$a;ZLandroidx/compose/runtime/a;II)V", "showEndingDividerLine", "Z1", "(Ljava/util/List;ZLma/w0;Lma/w0;Lqy/i$a;ZLandroidx/compose/runtime/a;II)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "lastIndex", "k2", "(ZIILandroidx/compose/runtime/a;I)V", "sectionGroup", "detailedSection", "showBulletedListContent", "R1", "(Lsy/hh;Lsy/hh;ZZZLandroidx/compose/runtime/a;II)V", "Lsy/hh$p;", "sections", "Lkotlin/Function0;", "detailDialogContent", "isSectionCollapsed", "Lkotlin/Function1;", "Lxg2/c;", "onActionIntent", "B1", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;ZZZLandroidx/compose/runtime/a;II)V", "section", "isAppShellFeatureGateEnabled", "isTablet", "m2", "(Lsy/hh$p;Ljava/util/List;IZZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;ZZZLandroidx/compose/runtime/a;III)V", "K2", "(Landroidx/compose/ui/Modifier;Lsy/hh$p;Ljava/util/List;IZZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;ZZLandroidx/compose/runtime/a;III)V", "M0", "A0", "validSize", "isDialogShown", "Ll2/h;", "s3", "(ZZZZLandroidx/compose/runtime/a;I)F", "Lsy/hh$a;", "sectionAction", "w3", "(ZLsy/hh$a;)Z", "sectionsLastIndex", "", "headerText", "v3", "(ZZIILjava/lang/String;)Z", "Lsy/hh$d;", "bodySubSection", "Lsy/hh$i;", "expando", "Y0", "(Ljava/util/List;Lsy/hh$i;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;II)V", "t3", "(Lsy/hh$i;Landroidx/compose/runtime/a;I)Z", "f3", "(Lsy/hh;Landroidx/compose/runtime/a;I)Z", "subSection", "isFirstIndex", "isLastIndex", "U0", "(Lsy/hh$d;ZLkotlin/jvm/functions/Function1;ZZZZZZZLandroidx/compose/runtime/a;II)V", "Lsy/hh$f;", "elementV2", "existsProgressiveDisclosure", "e1", "(Lsy/hh$f;ZZLkotlin/jvm/functions/Function1;ZZZZLandroidx/compose/runtime/a;II)V", "Lsy/te;", "content", "", "accompanistFillWeight", "E0", "(Lsy/te;Ljava/lang/Float;ZZLkotlin/jvm/functions/Function1;ZZZLandroidx/compose/runtime/a;II)V", "Lsy/te$d;", "items", "maxColumns", "fillWeight", "headerHasIcon", "y1", "(Ljava/util/List;IFZZZZZZLandroidx/compose/runtime/a;II)V", "r3", "(ZZZZLandroidx/compose/runtime/a;I)Z", "Lsy/of;", "j1", "(Lsy/of;Landroidx/compose/runtime/a;I)V", "Lsy/sf;", "m1", "(Lsy/sf;Landroidx/compose/runtime/a;I)V", "Lsy/vf;", "s1", "(Lsy/vf;FZLandroidx/compose/runtime/a;I)V", "Lsy/yf;", "v1", "(Lsy/yf;Landroidx/compose/runtime/a;I)V", "Lsy/kf;", "g1", "(Lsy/kf;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "headerImageUrl", "Lmd3/e;", "headerStyle", "verticalHeaderTextLayout", "p2", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Lmd3/e;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/o1;", "verticalOrientation", TextElement.JSON_PROPERTY_WEIGHT, "w2", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;Ljava/lang/String;Lmd3/e;ZFLandroidx/compose/runtime/a;II)V", "s2", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;FLandroidx/compose/runtime/a;II)V", "Lsy/te$e;", "leadingGraphic", "y2", "(Lsy/te$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsy/bg;", "onImageClick", "A2", "(Lsy/bg;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Loy/v7;", "lodgingGalleryCarousel", "F2", "(Loy/v7;Landroidx/compose/runtime/a;I)V", "Lsy/og;", "action", "Ln0/i1;", "detailDialogShowState", "D1", "(Lsy/og;Ln0/i1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lsy/zg;", "dialog", "L1", "(Lsy/zg;Landroidx/compose/runtime/a;I)V", "Lsy/ug;", "G1", "(Lsy/ug;Lkotlin/jvm/functions/Function2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lsy/ei;", "f2", "(Lsy/ei;Landroidx/compose/runtime/a;I)V", "Loy/i8;", "linkMessage", "b2", "(Loy/i8;Landroidx/compose/runtime/a;I)V", "isAppShellEnableInPdpEnabled", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "c1", "(ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "collapsedContentHeight", "C0", "(FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "useAccompanist", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Lkotlin/ParameterName;", "name", "K0", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/g$m;ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lqy/i$d;", "c3", "(Lqy/i$d;)Ljava/util/List;", "Lsy/ue;", "l3", "(Lsy/ue;)Z", "h3", "Lsy/hh$g;", "m3", "(Lsy/hh$g;)Z", "Lsy/hh$h;", "n3", "(Lsy/hh$h;)Z", "o3", "(Lsy/hh$i;)Z", "Lsy/te$a;", "k3", "(Lsy/te$a;)Z", "i3", "q3", "(Lsy/hh$d;)Z", "Lsy/ki$d;", "Lni2/e;", "x3", "(Lsy/ki$d;)Lni2/e;", "Lsy/ki$e;", "y3", "(Lsy/ki$e;)Lni2/e;", "Lsy/ai;", "p3", "(Lsy/ai;)Z", "j3", "(Landroidx/compose/runtime/a;I)Z", "d3", "(Ljava/lang/Integer;Z)Lkotlin/Pair;", "header", "g3", "(ZZZLjava/lang/String;)Z", "contentItemsNotEmpty", "u3", "(Lsy/ai;ZZ)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "propertyId", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg2.d2 */
/* loaded from: classes19.dex */
public final class C82835d2 {

    /* renamed from: a */
    @NotNull
    public static String f341670a = "";

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContent f341671d;

        /* renamed from: e */
        public final /* synthetic */ PropertyContentSectionHeader f341672e;

        /* renamed from: f */
        public final /* synthetic */ int f341673f;

        /* renamed from: g */
        public final /* synthetic */ float f341674g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341675h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341676i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341677j;

        /* renamed from: k */
        public final /* synthetic */ boolean f341678k;

        /* renamed from: l */
        public final /* synthetic */ boolean f341679l;

        /* compiled from: PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xg2.d2$a$a, reason: collision with other inner class name */
        public static final class C90305a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyContent f341680d;

            /* renamed from: e */
            public final /* synthetic */ PropertyContentSectionHeader f341681e;

            /* renamed from: f */
            public final /* synthetic */ int f341682f;

            /* renamed from: g */
            public final /* synthetic */ float f341683g;

            /* renamed from: h */
            public final /* synthetic */ boolean f341684h;

            /* renamed from: i */
            public final /* synthetic */ boolean f341685i;

            /* renamed from: j */
            public final /* synthetic */ boolean f341686j;

            /* renamed from: k */
            public final /* synthetic */ boolean f341687k;

            /* renamed from: l */
            public final /* synthetic */ boolean f341688l;

            public C90305a(PropertyContent propertyContent, PropertyContentSectionHeader propertyContentSectionHeader, int i14, float f14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
                this.f341680d = propertyContent;
                this.f341681e = propertyContentSectionHeader;
                this.f341682f = i14;
                this.f341683g = f14;
                this.f341684h = z14;
                this.f341685i = z15;
                this.f341686j = z16;
                this.f341687k = z17;
                this.f341688l = z18;
            }

            /* renamed from: a */
            public final void m261685a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-498883659, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.ElementPropertyContent.<anonymous>.<anonymous>.<anonymous> (PropertyContent.kt:1209)");
                }
                C82835d2.m261472F0(this.f341680d, this.f341681e, this.f341682f, this.f341683g, this.f341684h, this.f341685i, this.f341686j, this.f341687k, this.f341688l, false, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m261685a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(PropertyContent propertyContent, PropertyContentSectionHeader propertyContentSectionHeader, int i14, float f14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
            this.f341671d = propertyContent;
            this.f341672e = propertyContentSectionHeader;
            this.f341673f = i14;
            this.f341674g = f14;
            this.f341675h = z14;
            this.f341676i = z15;
            this.f341677j = z16;
            this.f341678k = z17;
            this.f341679l = z18;
        }

        /* renamed from: a */
        public final void m261684a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1019299338, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.ElementPropertyContent.<anonymous>.<anonymous> (PropertyContent.kt:1209)");
            }
            C82835d2.m261460C0(0.0f, C76975c.m241308e(-498883659, true, new C90305a(this.f341671d, this.f341672e, this.f341673f, this.f341674g, this.f341675h, this.f341676i, this.f341677j, this.f341678k, this.f341679l), interfaceC3048a, 54), interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261684a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContent f341689d;

        /* renamed from: e */
        public final /* synthetic */ PropertyContentSectionHeader f341690e;

        /* renamed from: f */
        public final /* synthetic */ int f341691f;

        /* renamed from: g */
        public final /* synthetic */ float f341692g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341693h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341694i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341695j;

        /* renamed from: k */
        public final /* synthetic */ boolean f341696k;

        /* renamed from: l */
        public final /* synthetic */ boolean f341697l;

        public b(PropertyContent propertyContent, PropertyContentSectionHeader propertyContentSectionHeader, int i14, float f14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
            this.f341689d = propertyContent;
            this.f341690e = propertyContentSectionHeader;
            this.f341691f = i14;
            this.f341692g = f14;
            this.f341693h = z14;
            this.f341694i = z15;
            this.f341695j = z16;
            this.f341696k = z17;
            this.f341697l = z18;
        }

        /* renamed from: a */
        public final void m261686a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(360233257, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.ElementPropertyContent.<anonymous>.<anonymous> (PropertyContent.kt:1210)");
            }
            C82835d2.m261472F0(this.f341689d, this.f341690e, this.f341691f, this.f341692g, this.f341693h, this.f341694i, this.f341695j, this.f341696k, this.f341697l, false, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261686a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f341698d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f341698d = function3;
        }

        /* renamed from: a */
        public final void m261687a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1448108750, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.FlowRowpper.<anonymous> (PropertyContent.kt:1967)");
            }
            this.f341698d.invoke(Boolean.TRUE, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261687a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$d */
    public static final class d implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f341699d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f341699d = function3;
        }

        /* renamed from: a */
        public final void m261688a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1526332121, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.FlowRowpper.<anonymous> (PropertyContent.kt:1984)");
            }
            this.f341699d.invoke(Boolean.FALSE, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m261688a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: xg2.d2$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f341700d;

        /* renamed from: e */
        public /* synthetic */ Object f341701e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f341702f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f341703g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f341704h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f341705i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f341702f = interfaceC77835d;
            this.f341703g = coroutineContext;
            this.f341704h = function1;
            this.f341705i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f341702f, this.f341703g, this.f341704h, this.f341705i, continuation);
            eVar.f341701e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f341700d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f341701e;
            this.f341702f.subscribe(Reflection.m123839c(C53095d.class), interfaceC84103o0, this.f341703g, this.f341704h, this.f341705i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f341706d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341707e;

        /* renamed from: f */
        public final /* synthetic */ List<Pair<PropertyContentSectionGroup, PropertyContentSectionGroup>> f341708f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341709g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f341710h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<ShoppingContextInput> f341711i;

        /* renamed from: j */
        public final /* synthetic */ PropertyContentQuery.CancellationPolicyInfo f341712j;

        /* renamed from: k */
        public final /* synthetic */ boolean f341713k;

        public f(Modifier modifier, boolean z14, List<Pair<PropertyContentSectionGroup, PropertyContentSectionGroup>> list, boolean z15, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ShoppingContextInput> abstractC46506w02, PropertyContentQuery.CancellationPolicyInfo cancellationPolicyInfo, boolean z16) {
            this.f341706d = modifier;
            this.f341707e = z14;
            this.f341708f = list;
            this.f341709g = z15;
            this.f341710h = abstractC46506w0;
            this.f341711i = abstractC46506w02;
            this.f341712j = cancellationPolicyInfo;
            this.f341713k = z16;
        }

        /* renamed from: a */
        public final void m261689a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(276589251, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContent.<anonymous> (PropertyContent.kt:244)");
            }
            Modifier modifier = this.f341706d;
            boolean z14 = this.f341707e;
            List<Pair<PropertyContentSectionGroup, PropertyContentSectionGroup>> list = this.f341708f;
            boolean z15 = this.f341709g;
            AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.f341710h;
            AbstractC46506w0<ShoppingContextInput> abstractC46506w02 = this.f341711i;
            PropertyContentQuery.CancellationPolicyInfo cancellationPolicyInfo = this.f341712j;
            boolean z16 = this.f341713k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1083474016);
            if (z14) {
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b)), "propertyContentBeginningDivider"), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C82835d2.m261553Z1(list, z15, abstractC46506w0, abstractC46506w02, cancellationPolicyInfo, z16, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m261689a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.BodySubSection f341714d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341715e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341716f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341717g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341718h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341719i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341720j;

        /* compiled from: PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xg2.d2$g$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyContentSectionGroup.BodySubSection f341721d;

            /* renamed from: e */
            public final /* synthetic */ boolean f341722e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC82828c, Unit> f341723f;

            /* renamed from: g */
            public final /* synthetic */ boolean f341724g;

            /* renamed from: h */
            public final /* synthetic */ boolean f341725h;

            /* renamed from: i */
            public final /* synthetic */ boolean f341726i;

            /* renamed from: j */
            public final /* synthetic */ boolean f341727j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(PropertyContentSectionGroup.BodySubSection bodySubSection, boolean z14, Function1<? super AbstractC82828c, Unit> function1, boolean z15, boolean z16, boolean z17, boolean z18) {
                this.f341721d = bodySubSection;
                this.f341722e = z14;
                this.f341723f = function1;
                this.f341724g = z15;
                this.f341725h = z16;
                this.f341726i = z17;
                this.f341727j = z18;
            }

            /* renamed from: a */
            public final void m261691a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(260322051, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSection.<anonymous>.<anonymous> (PropertyContent.kt:1041)");
                }
                C82835d2.m261536V0(this.f341721d, this.f341722e, this.f341723f, this.f341724g, this.f341725h, this.f341726i, this.f341727j, false, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m261691a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(PropertyContentSectionGroup.BodySubSection bodySubSection, boolean z14, Function1<? super AbstractC82828c, Unit> function1, boolean z15, boolean z16, boolean z17, boolean z18) {
            this.f341714d = bodySubSection;
            this.f341715e = z14;
            this.f341716f = function1;
            this.f341717g = z15;
            this.f341718h = z16;
            this.f341719i = z17;
            this.f341720j = z18;
        }

        /* renamed from: a */
        public final void m261690a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1283184616, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSection.<anonymous> (PropertyContent.kt:1041)");
            }
            C82835d2.m261460C0(0.0f, C76975c.m241308e(260322051, true, new a(this.f341714d, this.f341715e, this.f341716f, this.f341717g, this.f341718h, this.f341719i, this.f341720j), interfaceC3048a, 54), interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261690a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.BodySubSection f341728d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341729e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341730f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341731g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341732h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341733i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341734j;

        /* JADX WARN: Multi-variable type inference failed */
        public h(PropertyContentSectionGroup.BodySubSection bodySubSection, boolean z14, Function1<? super AbstractC82828c, Unit> function1, boolean z15, boolean z16, boolean z17, boolean z18) {
            this.f341728d = bodySubSection;
            this.f341729e = z14;
            this.f341730f = function1;
            this.f341731g = z15;
            this.f341732h = z16;
            this.f341733i = z17;
            this.f341734j = z18;
        }

        /* renamed from: a */
        public final void m261692a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1419211913, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSection.<anonymous> (PropertyContent.kt:1042)");
            }
            C82835d2.m261536V0(this.f341728d, this.f341729e, this.f341730f, this.f341731g, this.f341732h, this.f341733i, this.f341734j, false, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261692a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$i */
    public static final class i implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.BodySubSection f341735d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341736e;

        /* renamed from: f */
        public final /* synthetic */ boolean f341737f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341738g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341739h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341740i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341741j;

        /* renamed from: k */
        public final /* synthetic */ boolean f341742k;

        /* JADX WARN: Multi-variable type inference failed */
        public i(PropertyContentSectionGroup.BodySubSection bodySubSection, boolean z14, boolean z15, Function1<? super AbstractC82828c, Unit> function1, boolean z16, boolean z17, boolean z18, boolean z19) {
            this.f341735d = bodySubSection;
            this.f341736e = z14;
            this.f341737f = z15;
            this.f341738g = function1;
            this.f341739h = z16;
            this.f341740i = z17;
            this.f341741j = z18;
            this.f341742k = z19;
        }

        /* renamed from: a */
        public final void m261693a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(96526193, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSection.PCSSReusable.<anonymous> (PropertyContent.kt:998)");
            }
            List listI1 = CollectionsKt.m123336i1(this.f341735d.m220128b(), this.f341736e ? 5 : Integer.MAX_VALUE);
            boolean z15 = this.f341737f;
            Function1<AbstractC82828c, Unit> function1 = this.f341738g;
            boolean z16 = this.f341739h;
            boolean z17 = this.f341740i;
            boolean z18 = this.f341741j;
            boolean z19 = this.f341742k;
            Iterator it = listI1.iterator();
            while (it.hasNext()) {
                C82835d2.m261577e1((PropertyContentSectionGroup.ElementsV2) it.next(), false, z15, function1, z16, z17, z18, z19, interfaceC3048a, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m261693a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$j */
    public static final class j implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentExpando f341743d;

        /* renamed from: e */
        public final /* synthetic */ List<PropertyContentSectionGroup.BodySubSection> f341744e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341745f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341746g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341747h;

        /* JADX WARN: Multi-variable type inference failed */
        public j(PropertyContentExpando propertyContentExpando, List<PropertyContentSectionGroup.BodySubSection> list, Function1<? super AbstractC82828c, Unit> function1, boolean z14, boolean z15) {
            this.f341743d = propertyContentExpando;
            this.f341744e = list;
            this.f341745f = function1;
            this.f341746g = z14;
            this.f341747h = z15;
        }

        /* renamed from: a */
        public final void m261694a(InterfaceC3048a interfaceC3048a, int i14) {
            Integer items;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2004550873, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSectionDisclosure.<anonymous> (PropertyContent.kt:924)");
            }
            List<PropertyContentSectionGroup.BodySubSection> list = this.f341744e;
            Function1<AbstractC82828c, Unit> function1 = this.f341745f;
            boolean z14 = this.f341746g;
            boolean z15 = this.f341747h;
            PropertyContentExpando propertyContentExpando = this.f341743d;
            C82835d2.m261552Z0(list, function1, z14, z15, true, (propertyContentExpando == null || (items = propertyContentExpando.getItems()) == null) ? Integer.MAX_VALUE : items.intValue(), interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261694a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$k */
    public static final class k implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyContentSectionGroup.BodySubSection> f341748d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341749e;

        /* renamed from: f */
        public final /* synthetic */ boolean f341750f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341751g;

        /* JADX WARN: Multi-variable type inference failed */
        public k(List<PropertyContentSectionGroup.BodySubSection> list, Function1<? super AbstractC82828c, Unit> function1, boolean z14, boolean z15) {
            this.f341748d = list;
            this.f341749e = function1;
            this.f341750f = z14;
            this.f341751g = z15;
        }

        /* renamed from: a */
        public final void m261695a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-786271256, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSectionDisclosure.<anonymous> (PropertyContent.kt:925)");
            }
            C82835d2.m261552Z0(this.f341748d, this.f341749e, this.f341750f, this.f341751g, false, 0, interfaceC3048a, 0, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261695a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$l */
    public static final class l implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyContentSectionGroup.BodySubSection> f341752d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341753e;

        /* renamed from: f */
        public final /* synthetic */ int f341754f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341755g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341756h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341757i;

        /* JADX WARN: Multi-variable type inference failed */
        public l(List<PropertyContentSectionGroup.BodySubSection> list, boolean z14, int i14, Function1<? super AbstractC82828c, Unit> function1, boolean z15, boolean z16) {
            this.f341752d = list;
            this.f341753e = z14;
            this.f341754f = i14;
            this.f341755g = function1;
            this.f341756h = z15;
            this.f341757i = z16;
        }

        /* renamed from: a */
        public final void m261696a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1217516321, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSectionDisclosure.PCSSReusablePD.<anonymous> (PropertyContent.kt:875)");
            }
            List listI1 = CollectionsKt.m123336i1(this.f341752d, this.f341753e ? this.f341754f : Integer.MAX_VALUE);
            List<PropertyContentSectionGroup.BodySubSection> list = this.f341752d;
            Function1<AbstractC82828c, Unit> function1 = this.f341755g;
            boolean z15 = this.f341756h;
            boolean z16 = this.f341757i;
            int i15 = 0;
            for (Object obj : listI1) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                PropertyContentSectionGroup.BodySubSection bodySubSection = (PropertyContentSectionGroup.BodySubSection) obj;
                boolean z17 = i15 == C41063f.m123529p(list);
                interfaceC3048a2.mo12271u(883428413);
                Iterator<T> it = bodySubSection.m220128b().iterator();
                while (it.hasNext()) {
                    Function1<AbstractC82828c, Unit> function12 = function1;
                    C82835d2.m261577e1((PropertyContentSectionGroup.ElementsV2) it.next(), true, false, function12, z15, z17, z16, false, interfaceC3048a, 432, 128);
                    interfaceC3048a2 = interfaceC3048a;
                    function1 = function12;
                    z16 = z16;
                }
                boolean z18 = z15;
                boolean z19 = z16;
                Function1<AbstractC82828c, Unit> function13 = function1;
                interfaceC3048a2.mo12262r();
                List<PropertyContentSectionGroup.Action> listM220127a = bodySubSection.m220127a();
                interfaceC3048a2.mo12271u(883445468);
                if (listM220127a != null) {
                    Iterator<T> it4 = listM220127a.iterator();
                    while (it4.hasNext()) {
                        C82835d2.m261465D1(((PropertyContentSectionGroup.Action) it4.next()).getPropertyContentSectionAction(), null, null, interfaceC3048a2, 384, 2);
                        interfaceC3048a2 = interfaceC3048a;
                    }
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
                function1 = function13;
                z15 = z18;
                z16 = z19;
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m261696a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$m */
    public static final class m implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.ElementsV2 f341758d;

        /* renamed from: e */
        public final /* synthetic */ float f341759e;

        /* renamed from: f */
        public final /* synthetic */ boolean f341760f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341761g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC82828c, Unit> f341762h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341763i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341764j;

        /* renamed from: k */
        public final /* synthetic */ boolean f341765k;

        /* renamed from: l */
        public final /* synthetic */ boolean f341766l;

        /* JADX WARN: Multi-variable type inference failed */
        public m(PropertyContentSectionGroup.ElementsV2 elementsV2, float f14, boolean z14, boolean z15, Function1<? super AbstractC82828c, Unit> function1, boolean z16, boolean z17, boolean z18, boolean z19) {
            this.f341758d = elementsV2;
            this.f341759e = f14;
            this.f341760f = z14;
            this.f341761g = z15;
            this.f341762h = function1;
            this.f341763i = z16;
            this.f341764j = z17;
            this.f341765k = z18;
            this.f341766l = z19;
        }

        /* renamed from: a */
        public final void m261697a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1821722631, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentElementGroup.<anonymous> (PropertyContent.kt:1080)");
            }
            List<PropertyContentSectionGroup.Element> listM220135a = this.f341758d.m220135a();
            float f14 = this.f341759e;
            boolean z15 = this.f341760f;
            boolean z16 = this.f341761g;
            Function1<AbstractC82828c, Unit> function1 = this.f341762h;
            boolean z17 = this.f341763i;
            boolean z18 = this.f341764j;
            boolean z19 = this.f341765k;
            boolean z24 = this.f341766l;
            for (PropertyContentSectionGroup.Element element : listM220135a) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C82835d2.m261468E0(element.getPropertyContent(), Float.valueOf(f14), z15, z16, function1, z17, z18, z19, interfaceC3048a2, 0, 0);
                EgdsStandardMessagingCard egdsStandardMessagingCard = element.getEgdsStandardMessagingCard();
                interfaceC3048a2.mo12271u(1159327500);
                if (egdsStandardMessagingCard != null) {
                    interfaceC3048a2.mo12271u(173399702);
                    if (!z24) {
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    C82891r2.m261738d(egdsStandardMessagingCard, Modifier.INSTANCE, interfaceC3048a2, 48, 0);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m261697a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$n */
    public static final class n implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentItemImages f341767d;

        public n(PropertyContentItemImages propertyContentItemImages) {
            this.f341767d = propertyContentItemImages;
        }

        /* renamed from: h */
        public static final Unit m261699h(C57178i.a svgRememberAsyncImagePainter) {
            Intrinsics.checkNotNullParameter(svgRememberAsyncImagePainter, "$this$svgRememberAsyncImagePainter");
            svgRememberAsyncImagePainter.m178254c(true);
            svgRememberAsyncImagePainter.m178273v(EnumC59715h.FIT);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m261700g(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM15206a;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1142434656, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentItemImages.<anonymous> (PropertyContent.kt:1299)");
            }
            for (PropertyContentItemImages.Content content : this.f341767d.m221310a()) {
                String strM120543g = content.getImage().getImage().m120543g();
                interfaceC3048a2.mo12271u(1879055864);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xg2.e2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C82835d2.n.m261699h((C57178i.a) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                AsyncImagePainter asyncImagePainterM96929c = C32718a.m96929c(strM120543g, (Function1) objMo12199O, interfaceC3048a2, 48);
                if (((Boolean) interfaceC3048a2.mo12231e(C3518q1.m15205a())).booleanValue()) {
                    interfaceC3048a2.mo12271u(-1878622436);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    modifierM15206a = C1882e.m6778d(C2043r1.m7574i(C2043r1.m7557A(companion, c18518c.m48468t4(interfaceC3048a2, i15)), c18518c.m48309Z4(interfaceC3048a2, i15)), Color.INSTANCE.m13134d(), null, 2, null);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-1878339375);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7576k(C2043r1.m7559C(companion2, c18518c2.m48468t4(interfaceC3048a2, i16), 0.0f, 2, null), c18518c2.m48309Z4(interfaceC3048a2, i16), 0.0f, 2, null), Color.INSTANCE.m13139i(), null, 2, null), "propertyContentContentItemImage");
                    interfaceC3048a2.mo12262r();
                }
                ImageKt.m6659a(asyncImagePainterM96929c, content.getImage().getImage().m120541e(), modifierM15206a, null, null, 0.0f, null, interfaceC3048a2, 0, Constants.SWIPE_MIN_DISTANCE);
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m261700g(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$o */
    public static final class o implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyContent.Item> f341768d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341769e;

        /* renamed from: f */
        public final /* synthetic */ float f341770f;

        /* renamed from: g */
        public final /* synthetic */ boolean f341771g;

        public o(List<PropertyContent.Item> list, boolean z14, float f14, boolean z15) {
            this.f341768d = list;
            this.f341769e = z14;
            this.f341770f = f14;
            this.f341771g = z15;
        }

        /* renamed from: a */
        public final void m261701a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1637595083, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentItems.<anonymous>.<anonymous> (PropertyContent.kt:1243)");
            }
            List<PropertyContent.Item> list = this.f341768d;
            boolean z15 = this.f341769e;
            float f14 = this.f341770f;
            boolean z16 = this.f341771g;
            for (PropertyContent.Item item : list) {
                interfaceC3048a.mo12271u(35879556);
                if (!z15) {
                    C82835d2.m261602j1(item.getPropertyContentItemImages(), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                C82835d2.m261617m1(item.getPropertyContentItemMarkup(), interfaceC3048a, 0);
                C82835d2.m261647s1(item.getPropertyContentItemText(), f14, z16, interfaceC3048a, 0);
                C82835d2.m261662v1(item.getPropertyContentItemTexts(), interfaceC3048a, 0);
                C82835d2.m261587g1(item.getPropertyContentItemGraphics(), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m261701a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$p */
    public static final class p implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f341772d;

        /* JADX WARN: Multi-variable type inference failed */
        public p(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f341772d = function2;
        }

        /* renamed from: a */
        public final void m261702a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2134364332, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionDetailedDialog.<anonymous> (PropertyContent.kt:1803)");
            }
            this.f341772d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261702a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$q */
    public static final class q implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup f341773d;

        /* renamed from: e */
        public final /* synthetic */ PropertyContentSectionGroup f341774e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f341775f;

        /* renamed from: g */
        public final /* synthetic */ Ref.BooleanRef f341776g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341777h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341778i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341779j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f341780k;

        /* compiled from: PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xg2.d2$q$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyContentSectionGroup f341781d;

            /* renamed from: e */
            public final /* synthetic */ PropertyContentSectionGroup f341782e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f341783f;

            /* renamed from: g */
            public final /* synthetic */ Ref.BooleanRef f341784g;

            /* renamed from: h */
            public final /* synthetic */ boolean f341785h;

            /* renamed from: i */
            public final /* synthetic */ boolean f341786i;

            /* renamed from: j */
            public final /* synthetic */ boolean f341787j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f341788k;

            /* JADX WARN: Multi-variable type inference failed */
            public a(PropertyContentSectionGroup propertyContentSectionGroup, PropertyContentSectionGroup propertyContentSectionGroup2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Ref.BooleanRef booleanRef, boolean z14, boolean z15, boolean z16, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f341781d = propertyContentSectionGroup;
                this.f341782e = propertyContentSectionGroup2;
                this.f341783f = function2;
                this.f341784g = booleanRef;
                this.f341785h = z14;
                this.f341786i = z15;
                this.f341787j = z16;
                this.f341788k = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m261704a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(731705826, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionGroup.<anonymous>.<anonymous>.<anonymous> (PropertyContent.kt:492)");
                }
                C82835d2.m261525S1(this.f341781d, this.f341782e, this.f341783f, this.f341784g, this.f341785h, this.f341786i, this.f341787j, this.f341788k, false, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m261704a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public q(PropertyContentSectionGroup propertyContentSectionGroup, PropertyContentSectionGroup propertyContentSectionGroup2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Ref.BooleanRef booleanRef, boolean z14, boolean z15, boolean z16, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f341773d = propertyContentSectionGroup;
            this.f341774e = propertyContentSectionGroup2;
            this.f341775f = function2;
            this.f341776g = booleanRef;
            this.f341777h = z14;
            this.f341778i = z15;
            this.f341779j = z16;
            this.f341780k = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m261703a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1235351661, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionGroup.<anonymous>.<anonymous> (PropertyContent.kt:492)");
            }
            C82835d2.m261460C0(0.0f, C76975c.m241308e(731705826, true, new a(this.f341773d, this.f341774e, this.f341775f, this.f341776g, this.f341777h, this.f341778i, this.f341779j, this.f341780k), interfaceC3048a, 54), interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261703a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$r */
    public static final class r implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup f341789d;

        /* renamed from: e */
        public final /* synthetic */ PropertyContentSectionGroup f341790e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f341791f;

        /* renamed from: g */
        public final /* synthetic */ Ref.BooleanRef f341792g;

        /* renamed from: h */
        public final /* synthetic */ boolean f341793h;

        /* renamed from: i */
        public final /* synthetic */ boolean f341794i;

        /* renamed from: j */
        public final /* synthetic */ boolean f341795j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f341796k;

        /* JADX WARN: Multi-variable type inference failed */
        public r(PropertyContentSectionGroup propertyContentSectionGroup, PropertyContentSectionGroup propertyContentSectionGroup2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Ref.BooleanRef booleanRef, boolean z14, boolean z15, boolean z16, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f341789d = propertyContentSectionGroup;
            this.f341790e = propertyContentSectionGroup2;
            this.f341791f = function2;
            this.f341792g = booleanRef;
            this.f341793h = z14;
            this.f341794i = z15;
            this.f341795j = z16;
            this.f341796k = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m261705a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1683467246, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionGroup.<anonymous>.<anonymous> (PropertyContent.kt:493)");
            }
            C82835d2.m261525S1(this.f341789d, this.f341790e, this.f341791f, this.f341792g, this.f341793h, this.f341794i, this.f341795j, this.f341796k, false, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m261705a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$s */
    public static final class s implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup f341797d;

        /* renamed from: e */
        public final /* synthetic */ boolean f341798e;

        /* renamed from: f */
        public final /* synthetic */ boolean f341799f;

        /* compiled from: PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xg2.d2$s$a */
        public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyContentSectionGroup f341800d;

            /* renamed from: e */
            public final /* synthetic */ boolean f341801e;

            public a(PropertyContentSectionGroup propertyContentSectionGroup, boolean z14) {
                this.f341800d = propertyContentSectionGroup;
                this.f341801e = z14;
            }

            /* renamed from: a */
            public final void m261707a(InterfaceC2039q PropertyContentDetailDialogContainer, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(PropertyContentDetailDialogContainer, "$this$PropertyContentDetailDialogContainer");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1222537580, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionGroup.<anonymous>.<anonymous>.<anonymous> (PropertyContent.kt:397)");
                }
                C82835d2.m261521R1(this.f341800d, null, false, false, this.f341801e, interfaceC3048a, 48, 12);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m261707a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public s(PropertyContentSectionGroup propertyContentSectionGroup, boolean z14, boolean z15) {
            this.f341797d = propertyContentSectionGroup;
            this.f341798e = z14;
            this.f341799f = z15;
        }

        /* renamed from: a */
        public final void m261706a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(986391399, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionGroup.<anonymous> (PropertyContent.kt:395)");
            }
            PropertyContentSectionGroup propertyContentSectionGroup = this.f341797d;
            if (propertyContentSectionGroup != null) {
                C82835d2.m261567c1(this.f341798e, C76975c.m241308e(1222537580, true, new a(propertyContentSectionGroup, this.f341799f), interfaceC3048a, 54), interfaceC3048a, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261706a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"xg2/d2$t", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$t */
    public static final class t implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1 f341802a;

        public t(InterfaceC53449i1 interfaceC53449i1) {
            this.f341802a = interfaceC53449i1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f341802a.setValue(Boolean.FALSE);
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$u */
    public static final class u implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionListTypeDialog f341803d;

        /* compiled from: PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xg2.d2$u$a */
        public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyContentSectionListTypeDialog f341804d;

            public a(PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog) {
                this.f341804d = propertyContentSectionListTypeDialog;
            }

            /* renamed from: a */
            public final void m261709a(InterfaceC2039q PropertyContentDetailDialogContainer, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(PropertyContentDetailDialogContainer, "$this$PropertyContentDetailDialogContainer");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1902132623, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionListDialog.<anonymous>.<anonymous> (PropertyContent.kt:1838)");
                }
                C82875n2.m261728m(null, this.f341804d.m219723b(), interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                m261709a(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public u(PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog) {
            this.f341803d = propertyContentSectionListTypeDialog;
        }

        /* renamed from: a */
        public final void m261708a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(657462035, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionListDialog.<anonymous> (PropertyContent.kt:1837)");
            }
            C82835d2.m261567c1(false, C76975c.m241308e(-1902132623, true, new a(this.f341803d), interfaceC3048a, 54), interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261708a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$v */
    public static final class v implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f341805d;

        /* renamed from: e */
        public final /* synthetic */ String f341806e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC52077e f341807f;

        public v(String str, String str2, AbstractC52077e abstractC52077e) {
            this.f341805d = str;
            this.f341806e = str2;
            this.f341807f = abstractC52077e;
        }

        /* renamed from: a */
        public final void m261710a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2134377738, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionHeaderText.<anonymous> (PropertyContent.kt:1500)");
            }
            String str = this.f341805d;
            interfaceC3048a.mo12271u(-2033402503);
            if (str != null) {
                AbstractC52077e abstractC52077e = this.f341807f;
                C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "propertyContentSectionHeaderText"), 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), abstractC52077e, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f208154a << 6), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            String str2 = this.f341806e;
            if (str2 != null) {
                C18465v0.m46468a(str2, new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "propertyContentSectionHeaderSubtext"), 0, 0, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261710a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg2.d2$w */
    public static final class w implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f341808d;

        /* renamed from: e */
        public final /* synthetic */ LodgingGalleryCarousel f341809e;

        /* renamed from: f */
        public final /* synthetic */ C20520z f341810f;

        /* compiled from: PropertyContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: xg2.d2$w$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f341811d;

            /* renamed from: e */
            public final /* synthetic */ LodgingGalleryCarousel f341812e;

            /* renamed from: f */
            public final /* synthetic */ C20520z f341813f;

            public a(PagerState pagerState, LodgingGalleryCarousel lodgingGalleryCarousel, C20520z c20520z) {
                this.f341811d = pagerState;
                this.f341812e = lodgingGalleryCarousel;
                this.f341813f = c20520z;
            }

            /* renamed from: h */
            public static final Unit m261713h(C20520z c20520z, int i14) {
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m261714g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1226943588, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionLodgingGalleryCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PropertyContent.kt:1652)");
                }
                int currentPage = this.f341811d.getCurrentPage();
                List<LodgingGalleryCarousel.Medium> listM184238f = this.f341812e.m184238f();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM184238f, 10));
                Iterator<T> it = listM184238f.iterator();
                while (it.hasNext()) {
                    LodgingMediaItem.OnImage onImage = ((LodgingGalleryCarousel.Medium) it.next()).getLodgingMediaItem().getMedia().getOnImage();
                    String strM120541e = null;
                    Image image = onImage != null ? onImage.getImage() : null;
                    String strM120543g = image != null ? image.m120543g() : null;
                    if (image != null) {
                        strM120541e = image.m120541e();
                    }
                    arrayList.add(new ImageCarouselData(strM120543g, strM120541e, null, null, null, null, null, null, null, null, 1020, null));
                }
                EnumC54975x enumC54975x = EnumC54975x.f217499h;
                interfaceC3048a.mo12271u(1776701009);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f341813f);
                final C20520z c20520z = this.f341813f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xg2.f2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C82835d2.w.a.m261713h(c20520z, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C68226j0.m214068z(null, null, null, arrayList, currentPage, false, false, null, null, (Function1) objMo12199O, enumC54975x, null, null, interfaceC3048a, 0, 6, 6631);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m261714g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public w(PagerState pagerState, LodgingGalleryCarousel lodgingGalleryCarousel, C20520z c20520z) {
            this.f341808d = pagerState;
            this.f341809e = lodgingGalleryCarousel;
            this.f341810f = c20520z;
        }

        /* renamed from: a */
        public final void m261711a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1733182077, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionLodgingGalleryCarousel.<anonymous>.<anonymous>.<anonymous> (PropertyContent.kt:1651)");
            }
            C24469a.m72288b(C21571b.m63344a(interfaceC3048a, 0), null, false, C76975c.m241308e(1226943588, true, new a(this.f341808d, this.f341809e, this.f341810f), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m261711a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xg2.d2$x */
    public static final class x implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingGalleryCarousel f341814d;

        public x(LodgingGalleryCarousel lodgingGalleryCarousel) {
            this.f341814d = lodgingGalleryCarousel;
        }

        /* renamed from: a */
        public final void m261715a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            String strM120543g;
            String strM120541e;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2064043401, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionLodgingGalleryCarousel.<anonymous> (PropertyContent.kt:1674)");
            }
            LodgingMediaItem.OnImage onImage = this.f341814d.m184238f().get(i14).getLodgingMediaItem().getMedia().getOnImage();
            Image image = onImage != null ? onImage.getImage() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7548c = C2044s.f10280a.mo7548c(companion, companion2.m12804g());
            String str = "";
            if (image == null || (strM120543g = image.m120543g()) == null) {
                strM120543g = "";
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null);
            EnumC62199a enumC62199a = EnumC62199a.f247569f;
            if (image != null && (strM120541e = image.m120541e()) != null) {
                str = strM120541e;
            }
            C18399a0.m45666b(remote, modifierMo7548c, str, null, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a, 24576, 0, 8168);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m261715a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261452A0(final sy.PropertyContentSectionGroup.Section r21, final java.util.List<sy.PropertyContentSectionGroup.Section> r22, final int r23, boolean r24, final boolean r25, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r26, final boolean r27, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, boolean r29, boolean r30, final boolean r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34, final int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261452A0(sy.hh$p, java.util.List, int, boolean, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: A1 */
    public static final Unit m261453A1(List list, int i14, float f14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261677y1(list, i14, f14, z14, z15, z16, z17, z18, z19, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: A2 */
    public static final void m261454A2(final PropertyContentLeadingGraphic propertyContentLeadingGraphic, final Function1<? super AbstractC82828c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1843429418);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentLeadingGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1843429418, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionLeadingGraphicImage (PropertyContent.kt:1596)");
            }
            if (propertyContentLeadingGraphic == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261458B2(propertyContentLeadingGraphic, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7561E(companion, null, false, 3, null), 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12810m(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Modifier modifierM15206a = C3519q2.m15206a(companion, "propertyContentLeadingGraphicImage");
            interfaceC3048aMo12172C.mo12271u(799901970);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: xg2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C82835d2.m261462C2((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(799903239);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(propertyContentLeadingGraphic) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xg2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82835d2.m261466D2(propertyContentLeadingGraphic, interfaceC74590vM234673a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM241495c, false, null, null, (Function0) objMo12199O2, 7, null);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(propertyContentLeadingGraphic.getImage().getUrl(), false, null, false, 14, null), modifierM8471d, propertyContentLeadingGraphic.getImage().getDescription(), null, EnumC62199a.f247569f, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), null, 0, false, null, null, null, null, interfaceC3048a2, 221184, 0, 8136);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261470E2(propertyContentLeadingGraphic, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B0 */
    public static final Unit m261456B0(PropertyContentSectionGroup.Section section, List list, int i14, boolean z14, boolean z15, Function1 function1, boolean z16, Function2 function2, boolean z17, boolean z18, boolean z19, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m261452A0(section, list, i14, z14, z15, function1, z16, function2, z17, z18, z19, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    /* renamed from: B1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261457B1(final java.util.List<sy.PropertyContentSectionGroup.Section> r20, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, final boolean r22, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r23, boolean r24, boolean r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261457B1(java.util.List, kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B2 */
    public static final Unit m261458B2(PropertyContentLeadingGraphic propertyContentLeadingGraphic, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261454A2(propertyContentLeadingGraphic, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261460C0(final float r8, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r9, androidx.compose.runtime.InterfaceC3048a r10, final int r11, final int r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261460C0(float, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C1 */
    public static final Unit m261461C1(List list, Function2 function2, boolean z14, Function1 function1, boolean z15, boolean z16, boolean z17, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m261457B1(list, function2, z14, function1, z15, z16, z17, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C2 */
    public static final Unit m261462C2(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m261464D0(float f14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261460C0(f14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D1 */
    public static final void m261465D1(final PropertyContentSectionAction propertyContentSectionAction, InterfaceC53449i1<Boolean> interfaceC53449i1, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC53449i1<Boolean> interfaceC53449i12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1130352537);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(propertyContentSectionAction) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53449i12 = interfaceC53449i1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-259066346);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC53449i12 = interfaceC53449i1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1130352537, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionAction (PropertyContent.kt:1695)");
            }
            if (propertyContentSectionAction == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final InterfaceC53449i1<Boolean> interfaceC53449i13 = interfaceC53449i12;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.x0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261469E1(propertyContentSectionAction, interfaceC53449i13, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            PropertyContentSectionAction.OnPropertyContentSectionDialog onPropertyContentSectionDialog = propertyContentSectionAction.getOnPropertyContentSectionDialog();
            PropertyContentSectionDialog propertyContentSectionDialog = onPropertyContentSectionDialog != null ? onPropertyContentSectionDialog.getPropertyContentSectionDialog() : null;
            PropertyContentSectionAction.OnPropertyContentSectionDetailedDialog onPropertyContentSectionDetailedDialog = propertyContentSectionAction.getOnPropertyContentSectionDetailedDialog();
            PropertyContentSectionDetailedDialog propertyContentSectionDetailedDialog = onPropertyContentSectionDetailedDialog != null ? onPropertyContentSectionDetailedDialog.getPropertyContentSectionDetailedDialog() : null;
            PropertyContentSectionAction.OnPropertyContentSectionListTypeDialog onPropertyContentSectionListTypeDialog = propertyContentSectionAction.getOnPropertyContentSectionListTypeDialog();
            PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog = onPropertyContentSectionListTypeDialog != null ? onPropertyContentSectionListTypeDialog.getPropertyContentSectionListTypeDialog() : null;
            PropertyContentSectionAction.OnLodgingLinkMessage onLodgingLinkMessage = propertyContentSectionAction.getOnLodgingLinkMessage();
            LodgingLinkMessage lodgingLinkMessage = onLodgingLinkMessage != null ? onLodgingLinkMessage.getLodgingLinkMessage() : null;
            m261497L1(propertyContentSectionDialog, interfaceC3048aMo12172C, 0);
            m261477G1(propertyContentSectionDetailedDialog, function2, interfaceC53449i12, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | ((i16 << 3) & 896));
            m261583f2(propertyContentSectionListTypeDialog, interfaceC3048aMo12172C, 0);
            m261563b2(lodgingLinkMessage, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final InterfaceC53449i1<Boolean> interfaceC53449i14 = interfaceC53449i12;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261473F1(propertyContentSectionAction, interfaceC53449i14, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D2 */
    public static final Unit m261466D2(PropertyContentLeadingGraphic propertyContentLeadingGraphic, InterfaceC74590v interfaceC74590v, Function1 function1) {
        PropertyContentLeadingGraphic.OnPropertyImageDetailDialogAction onPropertyImageDetailDialogAction;
        PropertyContentLeadingGraphic.OnClickAction onClickAction = propertyContentLeadingGraphic.getOnClickAction();
        if (onClickAction != null && (onPropertyImageDetailDialogAction = onClickAction.getOnPropertyImageDetailDialogAction()) != null) {
            C68042r.m213549l(interfaceC74590v, onPropertyImageDetailDialogAction.getTrigger().getAnalytics().getClientSideAnalytics());
            function1.invoke(AbstractC82828c.a.f341649a);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261468E0(final sy.PropertyContent r31, final java.lang.Float r32, boolean r33, final boolean r34, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r35, boolean r36, boolean r37, boolean r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261468E0(sy.te, java.lang.Float, boolean, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E1 */
    public static final Unit m261469E1(PropertyContentSectionAction propertyContentSectionAction, InterfaceC53449i1 interfaceC53449i1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m261465D1(propertyContentSectionAction, interfaceC53449i1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E2 */
    public static final Unit m261470E2(PropertyContentLeadingGraphic propertyContentLeadingGraphic, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261454A2(propertyContentLeadingGraphic, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final void m261472F0(PropertyContent propertyContent, PropertyContentSectionHeader propertyContentSectionHeader, int i14, float f14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        PropertyContentSectionHeader.Icon icon;
        interfaceC3048a.mo12271u(-100915782);
        boolean z24 = (i16 & 1) != 0 ? false : z19;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-100915782, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.ElementPropertyContent.PCReusable (PropertyContent.kt:1126)");
        }
        m261677y1(CollectionsKt.m123336i1(propertyContent.m222021d(), z24 ? 5 : Integer.MAX_VALUE), i14, f14, ((propertyContentSectionHeader == null || (icon = propertyContentSectionHeader.getIcon()) == null) ? null : icon.getIcon()) != null, z14, z15, z16, z17, z18, interfaceC3048a, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: F1 */
    public static final Unit m261473F1(PropertyContentSectionAction propertyContentSectionAction, InterfaceC53449i1 interfaceC53449i1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m261465D1(propertyContentSectionAction, interfaceC53449i1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F2 */
    public static final void m261474F2(final LodgingGalleryCarousel lodgingGalleryCarousel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1665499986);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingGalleryCarousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1665499986, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionLodgingGalleryCarousel (PropertyContent.kt:1631)");
            }
            if (lodgingGalleryCarousel == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261478G2(lodgingGalleryCarousel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(1978483184);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1978485967);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingGalleryCarousel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xg2.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C82835d2.m261482H2(lodgingGalleryCarousel));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final PagerState pagerStateM8532k = C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 2);
            Modifier modifierM7561E = C2043r1.m7561E(C3519q2.m15206a(Modifier.INSTANCE, "propertyContentLodgingGalleryCarousel"), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7561E, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
            interfaceC3048aMo12172C.mo12271u(1978496395);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12268t(pagerStateM8532k) | interfaceC3048aMo12172C.mo12203Q(lodgingGalleryCarousel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xg2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82835d2.m261486I2(c20520z, pagerStateM8532k, lodgingGalleryCarousel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C30572q.m91250d(pagerStateM8532k, C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O2, 7, null), C2329e.m8720d(c18518c.m48361g1(interfaceC3048aMo12172C, i16)), false, false, false, false, null, null, null, null, C76975c.m241308e(2064043401, true, new x(lodgingGalleryCarousel), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 0, 48, 2040);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261490J2(lodgingGalleryCarousel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G0 */
    public static final Unit m261476G0(PropertyContent propertyContent, Float f14, boolean z14, boolean z15, Function1 function1, boolean z16, boolean z17, boolean z18, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261468E0(propertyContent, f14, z14, z15, function1, z16, z17, z18, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G1 */
    public static final void m261477G1(final PropertyContentSectionDetailedDialog propertyContentSectionDetailedDialog, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        EgdsFullScreenDialog.Toolbar toolbar2;
        EgdsDialogToolbar egdsDialogToolbar2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1566075003);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentSectionDetailedDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1566075003, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionDetailedDialog (PropertyContent.kt:1773)");
            }
            if (propertyContentSectionDetailedDialog == null || function2 == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.i1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261481H1(propertyContentSectionDetailedDialog, function2, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC72106j.d dVar = new AbstractC72106j.d(propertyContentSectionDetailedDialog.getTrigger().getMessage(), EnumC72105i.f289076g, false, false, C18515R.drawable.icon__chevron_right, null, EnumC72099c.f289051e, 44, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "propertyContentSectionDetailDialogLink");
            interfaceC3048aMo12172C.mo12271u(256727641);
            int i16 = i15 & 896;
            boolean zMo12203Q = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(propertyContentSectionDetailedDialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xg2.j1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82835d2.m261485I1(interfaceC53449i1, tracking, propertyContentSectionDetailedDialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l | 48, 8);
            if (interfaceC53449i1.getValue().booleanValue()) {
                EgdsFullScreenDialog egdsFullScreenDialog = propertyContentSectionDetailedDialog.getDialog().getEgdsFullScreenDialog();
                String closeText = null;
                String title = (egdsFullScreenDialog == null || (toolbar2 = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar2 = toolbar2.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar2.getTitle();
                EgdsFullScreenDialog egdsFullScreenDialog2 = propertyContentSectionDetailedDialog.getDialog().getEgdsFullScreenDialog();
                if (egdsFullScreenDialog2 != null && (toolbar = egdsFullScreenDialog2.getToolbar()) != null && (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) != null) {
                    closeText = egdsDialogToolbar.getCloseText();
                }
                if (closeText == null) {
                    closeText = "";
                }
                ProductBottomSheetAttributes productBottomSheetAttributes = new ProductBottomSheetAttributes(false, title, null, closeText, null, false, 0.0f, 117, null);
                interfaceC3048aMo12172C.mo12271u(256745120);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(propertyContentSectionDetailedDialog);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: xg2.k1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C82835d2.m261489J1(interfaceC53449i1, tracking, propertyContentSectionDetailedDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C83221g.m262565e(productBottomSheetAttributes, false, (Function0) objMo12199O2, C76975c.m241308e(2134364332, true, new p(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ProductBottomSheetAttributes.f343398h | 3072, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261493K1(propertyContentSectionDetailedDialog, function2, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G2 */
    public static final Unit m261478G2(LodgingGalleryCarousel lodgingGalleryCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261474F2(lodgingGalleryCarousel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m261480H0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: H1 */
    public static final Unit m261481H1(PropertyContentSectionDetailedDialog propertyContentSectionDetailedDialog, Function2 function2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261477G1(propertyContentSectionDetailedDialog, function2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H2 */
    public static final int m261482H2(LodgingGalleryCarousel lodgingGalleryCarousel) {
        return lodgingGalleryCarousel.m184238f().size();
    }

    /* renamed from: I0 */
    public static final Unit m261484I0(PropertyContent propertyContent, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, String str2, PropertyContentSectionHeader propertyContentSectionHeader, boolean z14) {
        PropertyContentExpando propertyContentExpando;
        Pair<ClientSideAnalytics, ClientSideAnalytics> pairM214630b;
        PropertyContent.Expando expando = propertyContent.getExpando();
        if (expando != null && (propertyContentExpando = expando.getPropertyContentExpando()) != null && (pairM214630b = C68654a.m214630b(propertyContentExpando)) != null) {
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            Pair pairM122991a = TuplesKt.m122991a("Expando labels", str + " " + str2);
            String text = propertyContentSectionHeader != null ? propertyContentSectionHeader.getText() : null;
            if (text == null) {
                text = "";
            }
            C65352a0.m204465a(pairM214630b, zBooleanValue, interfaceC74590v, interfaceC74589u, "PropertyContentElement", C41077t.m123594n(pairM122991a, TuplesKt.m122991a("Element header", text)));
        }
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: I1 */
    public static final Unit m261485I1(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, PropertyContentSectionDetailedDialog propertyContentSectionDetailedDialog) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        C68042r.m213549l(interfaceC74590v, propertyContentSectionDetailedDialog.getTrigger().getAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: I2 */
    public static final Unit m261486I2(C20520z c20520z, PagerState pagerState, LodgingGalleryCarousel lodgingGalleryCarousel) {
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(1733182077, true, new w(pagerState, lodgingGalleryCarousel, c20520z)), 0, null, 439, null));
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m261488J0(PropertyContent propertyContent, Float f14, boolean z14, boolean z15, Function1 function1, boolean z16, boolean z17, boolean z18, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261468E0(propertyContent, f14, z14, z15, function1, z16, z17, z18, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J1 */
    public static final Unit m261489J1(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, PropertyContentSectionDetailedDialog propertyContentSectionDetailedDialog) {
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        interfaceC53449i1.setValue(Boolean.FALSE);
        EgdsFullScreenDialog egdsFullScreenDialog = propertyContentSectionDetailedDialog.getDialog().getEgdsFullScreenDialog();
        C68042r.m213549l(interfaceC74590v, (egdsFullScreenDialog == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: J2 */
    public static final Unit m261490J2(LodgingGalleryCarousel lodgingGalleryCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261474F2(lodgingGalleryCarousel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261492K0(androidx.compose.p019ui.Modifier r19, boolean r20, androidx.compose.foundation.layout.C2008g.e r21, androidx.compose.foundation.layout.C2008g.m r22, int r23, final kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261492K0(androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.layout.g$e, androidx.compose.foundation.layout.g$m, int, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K1 */
    public static final Unit m261493K1(PropertyContentSectionDetailedDialog propertyContentSectionDetailedDialog, Function2 function2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261477G1(propertyContentSectionDetailedDialog, function2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* renamed from: K2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261494K2(final androidx.compose.p019ui.Modifier r32, final sy.PropertyContentSectionGroup.Section r33, final java.util.List<sy.PropertyContentSectionGroup.Section> r34, final int r35, final boolean r36, boolean r37, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r38, boolean r39, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, boolean r41, boolean r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45, final int r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261494K2(androidx.compose.ui.Modifier, sy.hh$p, java.util.List, int, boolean, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: L0 */
    public static final Unit m261496L0(Modifier modifier, boolean z14, C2008g.e eVar, C2008g.m mVar, int i14, Function3 function3, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261492K0(modifier, z14, eVar, mVar, i14, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: L1 */
    public static final void m261497L1(final PropertyContentSectionDialog propertyContentSectionDialog, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        PropertyContentSectionDialog.OnEGDSText onEGDSText;
        EgdsFullScreenDialog.Toolbar toolbar;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1955531529);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentSectionDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1955531529, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionDialog (PropertyContent.kt:1720)");
            }
            if (propertyContentSectionDialog == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.q1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261501M1(propertyContentSectionDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(1163303912);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.d dVar = new AbstractC72106j.d(propertyContentSectionDialog.getTrigger().getMessage(), EnumC72105i.f289076g, false, false, C18515R.drawable.icon__chevron_right, null, EnumC72099c.f289051e, 44, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "propertyContentSectionDialogLink");
            interfaceC3048aMo12172C.mo12271u(1163317385);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(propertyContentSectionDialog);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xg2.s1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82835d2.m261505N1(interfaceC53449i1, interfaceC74590vM234673a, propertyContentSectionDialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l | 48, 8);
            EgdsFullScreenDialog egdsFullScreenDialog = propertyContentSectionDialog.getDialog().getEgdsFullScreenDialog();
            EgdsDialogToolbar egdsDialogToolbar = (egdsFullScreenDialog == null || (toolbar = egdsFullScreenDialog.getToolbar()) == null) ? null : toolbar.getEgdsDialogToolbar();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                String title = egdsDialogToolbar != null ? egdsDialogToolbar.getTitle() : null;
                if (title == null) {
                    title = "";
                }
                PropertyContentSectionDialog.InlineContent inlineContent = (PropertyContentSectionDialog.InlineContent) CollectionsKt.firstOrNull(propertyContentSectionDialog.getContent().m222697a());
                String text = (inlineContent == null || (onEGDSText = inlineContent.getOnEGDSText()) == null) ? null : onEGDSText.getText();
                String str = text != null ? text : "";
                EnumC46643c enumC46643c = EnumC46643c.f187443d;
                String closeText = egdsDialogToolbar != null ? egdsDialogToolbar.getCloseText() : null;
                interfaceC3048aMo12172C.mo12271u(1163338017);
                if (closeText == null) {
                    closeText = C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1163342116);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(propertyContentSectionDialog);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: xg2.t1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C82835d2.m261509O1(interfaceC53449i1, interfaceC74590vM234673a, propertyContentSectionDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(closeText, false, (Function0) objMo12199O3)};
                interfaceC3048aMo12172C.mo12271u(1163350845);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: xg2.u1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C82835d2.m261513P1(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(title, str, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O4, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.v1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261517Q1(propertyContentSectionDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L2 */
    public static final Unit m261498L2(Modifier modifier, PropertyContentSectionGroup.Section section, List list, int i14, boolean z14, boolean z15, Function1 function1, boolean z16, Function2 function2, boolean z17, boolean z18, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m261494K2(modifier, section, list, i14, z14, z15, function1, z16, function2, z17, z18, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f0  */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261500M0(final androidx.compose.p019ui.Modifier r27, final sy.PropertyContentSectionGroup.Section r28, final java.util.List<sy.PropertyContentSectionGroup.Section> r29, final int r30, final boolean r31, boolean r32, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r33, boolean r34, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, boolean r36, boolean r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40, final int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261500M0(androidx.compose.ui.Modifier, sy.hh$p, java.util.List, int, boolean, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: M1 */
    public static final Unit m261501M1(PropertyContentSectionDialog propertyContentSectionDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m261497L1(propertyContentSectionDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m261504N0(Modifier modifier, PropertyContentSectionGroup.Section section, List list, int i14, boolean z14, boolean z15, Function1 function1, boolean z16, Function2 function2, boolean z17, boolean z18, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m261500M0(modifier, section, list, i14, z14, z15, function1, z16, function2, z17, z18, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: N1 */
    public static final Unit m261505N1(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, PropertyContentSectionDialog propertyContentSectionDialog) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        InterfaceC74590v.a.m234672f(interfaceC74590v, propertyContentSectionDialog.getTrigger().getAnalytics().getReferrerId(), propertyContentSectionDialog.getTrigger().getAnalytics().getLinkName(), null, null, 12, null);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261508O0(@org.jetbrains.annotations.NotNull final java.util.List<kotlin.Pair<sy.PropertyContentSectionGroup, sy.PropertyContentSectionGroup>> r27, androidx.compose.p019ui.Modifier r28, boolean r29, boolean r30, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r31, ma.AbstractC46506w0<md0.ShoppingContextInput> r32, p556qy.PropertyContentQuery.CancellationPolicyInfo r33, boolean r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261508O0(java.util.List, androidx.compose.ui.Modifier, boolean, boolean, ma.w0, ma.w0, qy.i$a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O1 */
    public static final Unit m261509O1(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, PropertyContentSectionDialog propertyContentSectionDialog) {
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        interfaceC53449i1.setValue(Boolean.FALSE);
        EgdsFullScreenDialog egdsFullScreenDialog = propertyContentSectionDialog.getDialog().getEgdsFullScreenDialog();
        C68042r.m213549l(interfaceC74590v, (egdsFullScreenDialog == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261512P0(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p556qy.PropertyContentQuery.Data> r22, androidx.compose.p019ui.Modifier r23, iz2.InterfaceC35841c r24, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r25, ma.AbstractC46506w0<md0.ShoppingContextInput> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261512P0(uz2.d, androidx.compose.ui.Modifier, iz2.c, ma.w0, ma.w0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P1 */
    public static final Unit m261513P1(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: Q0 */
    public static final Unit m261516Q0(InterfaceC35841c interfaceC35841c, C53095d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q1 */
    public static final Unit m261517Q1(PropertyContentSectionDialog propertyContentSectionDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m261497L1(propertyContentSectionDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m261520R0(AbstractC76863d abstractC76863d, Modifier modifier, InterfaceC35841c interfaceC35841c, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261512P0(abstractC76863d, modifier, interfaceC35841c, abstractC46506w0, abstractC46506w02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ee  */
    /* renamed from: R1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261521R1(final sy.PropertyContentSectionGroup r29, final sy.PropertyContentSectionGroup r30, boolean r31, boolean r32, boolean r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261521R1(sy.hh, sy.hh, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S0 */
    public static final Unit m261524S0(List list, Modifier modifier, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, PropertyContentQuery.CancellationPolicyInfo cancellationPolicyInfo, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261508O0(list, modifier, z14, z15, abstractC46506w0, abstractC46506w02, cancellationPolicyInfo, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S1 */
    public static final void m261525S1(PropertyContentSectionGroup propertyContentSectionGroup, PropertyContentSectionGroup propertyContentSectionGroup2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Ref.BooleanRef booleanRef, boolean z14, boolean z15, boolean z16, final InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z17, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1914501287);
        boolean z18 = (i15 & 1) != 0 ? false : z17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1914501287, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionGroup.PCSGReusable (PropertyContent.kt:406)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        List listI1 = CollectionsKt.m123336i1(propertyContentSectionGroup.m220119i(), z18 ? 5 : Integer.MAX_VALUE);
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function22 = propertyContentSectionGroup2 != null ? function2 : null;
        boolean z19 = booleanRef.f160321d;
        interfaceC3048a.mo12271u(246210292);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: xg2.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C82835d2.m261529T1(interfaceC53449i1, (AbstractC82828c) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        m261457B1(listI1, function22, z19, (Function1) objMo12199O, z14, z15, z16, interfaceC3048a, 3072, 0);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: T0 */
    public static final Unit m261528T0(List list, Modifier modifier, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, PropertyContentQuery.CancellationPolicyInfo cancellationPolicyInfo, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261508O0(list, modifier, z14, z15, abstractC46506w0, abstractC46506w02, cancellationPolicyInfo, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T1 */
    public static final Unit m261529T1(InterfaceC53449i1 interfaceC53449i1, AbstractC82828c actionIntent) {
        Intrinsics.checkNotNullParameter(actionIntent, "actionIntent");
        if (!Intrinsics.m123810e(actionIntent, AbstractC82828c.a.f341649a)) {
            throw new NoWhenBranchMatchedException();
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0110  */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261532U0(final sy.PropertyContentSectionGroup.BodySubSection r32, final boolean r33, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r34, boolean r35, boolean r36, boolean r37, final boolean r38, boolean r39, boolean r40, boolean r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261532U0(sy.hh$d, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, boolean, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U1 */
    public static final InterfaceC53418c0 m261533U1(InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new t(interfaceC53449i1);
    }

    /* renamed from: V0 */
    public static final void m261536V0(PropertyContentSectionGroup.BodySubSection bodySubSection, boolean z14, Function1<? super AbstractC82828c, Unit> function1, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-378964330);
        boolean z24 = (i15 & 1) != 0 ? false : z19;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-378964330, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSection.PCSSReusable (PropertyContent.kt:991)");
        }
        m261492K0(C3519q2.m15206a(Modifier.INSTANCE, "propertyContentBodySubSectionElementRow"), true, null, null, ((Number) m261579e3(Integer.valueOf(bodySubSection.getMaxColumns()), false, 2, null).m122967a()).intValue(), C76975c.m241308e(96526193, true, new i(bodySubSection, z24, z14, function1, z15, z16, z17, z18), interfaceC3048a, 54), interfaceC3048a, 196662, 12);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: V1 */
    public static final Unit m261537V1(InterfaceC53449i1 interfaceC53449i1, PropertyContentSectionGroup propertyContentSectionGroup, InterfaceC74590v interfaceC74590v) {
        PropertyContentSectionGroup.ImpressionAnalytics1 impressionAnalytics;
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue() && (impressionAnalytics = propertyContentSectionGroup.getImpressionAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, C86982b.m272981b(impressionAnalytics.getClientSideImpressionEventAnalytics(), vr0.f205001h));
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: W0 */
    public static final Unit m261540W0(PropertyContentSectionGroup.BodySubSection bodySubSection, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, String str2, boolean z14) {
        PropertyContentExpando propertyContentExpando;
        Pair<ClientSideAnalytics, ClientSideAnalytics> pairM214630b;
        PropertyContentSectionGroup.Expando expando = bodySubSection.getExpando();
        if (expando != null && (propertyContentExpando = expando.getPropertyContentExpando()) != null && (pairM214630b = C68654a.m214630b(propertyContentExpando)) != null) {
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            Pair pairM122991a = TuplesKt.m122991a("Expando labels", str + " " + str2);
            PropertyContentSectionGroup.Header1 header = bodySubSection.getHeader();
            String text = header != null ? header.getText() : null;
            if (text == null) {
                text = "";
            }
            C65352a0.m204465a(pairM214630b, zBooleanValue, interfaceC74590v, interfaceC74589u, "PropertyContentBodySubsection", C41077t.m123594n(pairM122991a, TuplesKt.m122991a("Subsection header", text)));
        }
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: W1 */
    public static final Unit m261541W1(PropertyContentSectionGroup propertyContentSectionGroup, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, String str2, boolean z14) {
        PropertyContentExpando propertyContentExpando;
        Pair<ClientSideAnalytics, ClientSideAnalytics> pairM214630b;
        PropertyContentSectionGroup.Expando1 expando = propertyContentSectionGroup.getExpando();
        if (expando != null && (propertyContentExpando = expando.getPropertyContentExpando()) != null && (pairM214630b = C68654a.m214630b(propertyContentExpando)) != null) {
            C65352a0.m204465a(pairM214630b, ((Boolean) interfaceC53449i1.getValue()).booleanValue(), interfaceC74590v, interfaceC74589u, "PropertyContentSectionGroup", C41077t.m123594n(TuplesKt.m122991a("Expando labels", str + " " + str2), TuplesKt.m122991a("Section headers", CollectionsKt.m123302E0(propertyContentSectionGroup.m220119i(), null, null, null, 0, null, new Function1() { // from class: xg2.c1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C82835d2.m261545X1((PropertyContentSectionGroup.Section) obj);
                }
            }, 31, null))));
        }
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final Unit m261544X0(PropertyContentSectionGroup.BodySubSection bodySubSection, boolean z14, Function1 function1, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m261532U0(bodySubSection, z14, function1, z15, z16, z17, z18, z19, z24, z25, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X1 */
    public static final CharSequence m261545X1(PropertyContentSectionGroup.Section it) {
        LodgingHeader lodgingHeader;
        Intrinsics.checkNotNullParameter(it, "it");
        PropertyContentSectionGroup.Header header = it.getHeader();
        String text = (header == null || (lodgingHeader = header.getLodgingHeader()) == null) ? null : lodgingHeader.getText();
        return text == null ? "" : text;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261548Y0(java.util.List<sy.PropertyContentSectionGroup.BodySubSection> r24, final sy.PropertyContentSectionGroup.ExpandoBodySubSections r25, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r26, boolean r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261548Y0(java.util.List, sy.hh$i, kotlin.jvm.functions.Function1, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y1 */
    public static final Unit m261549Y1(PropertyContentSectionGroup propertyContentSectionGroup, PropertyContentSectionGroup propertyContentSectionGroup2, boolean z14, boolean z15, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m261521R1(propertyContentSectionGroup, propertyContentSectionGroup2, z14, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final void m261552Z0(List<PropertyContentSectionGroup.BodySubSection> list, Function1<? super AbstractC82828c, Unit> function1, boolean z14, boolean z15, boolean z16, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(-2034275300);
        boolean z17 = (i16 & 1) != 0 ? false : z16;
        int i17 = (i16 & 2) != 0 ? 0 : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2034275300, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentBodySubSectionDisclosure.PCSSReusablePD (PropertyContent.kt:866)");
        }
        PropertyContentSectionGroup.BodySubSection bodySubSection = (PropertyContentSectionGroup.BodySubSection) CollectionsKt.firstOrNull(list);
        m261492K0(C3519q2.m15206a(Modifier.INSTANCE, "propertyContentBodySubSectionElementRow"), true, null, null, ((Number) m261579e3(bodySubSection != null ? Integer.valueOf(bodySubSection.getMaxColumns()) : null, false, 2, null).m122967a()).intValue(), C76975c.m241308e(1217516321, true, new l(list, z17, i17, function1, z14, z15), interfaceC3048a, 54), interfaceC3048a, 196662, 12);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* renamed from: Z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261553Z1(final java.util.List<kotlin.Pair<sy.PropertyContentSectionGroup, sy.PropertyContentSectionGroup>> r34, final boolean r35, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r36, ma.AbstractC46506w0<md0.ShoppingContextInput> r37, p556qy.PropertyContentQuery.CancellationPolicyInfo r38, boolean r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261553Z1(java.util.List, boolean, ma.w0, ma.w0, qy.i$a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a1 */
    public static final Unit m261557a1(PropertyContentExpando propertyContentExpando, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, String str2, boolean z14) {
        C65352a0.m204465a(C68654a.m214630b(propertyContentExpando), ((Boolean) interfaceC53449i1.getValue()).booleanValue(), interfaceC74590v, interfaceC74589u, "PropertyContentBodySubsection", C41076s.m123584f(TuplesKt.m122991a("Expando labels", str + " " + str2)));
        interfaceC53449i1.setValue(Boolean.valueOf(((Boolean) interfaceC53449i1.getValue()).booleanValue() ^ true));
        return Unit.f159932a;
    }

    /* renamed from: a2 */
    public static final Unit m261558a2(List list, boolean z14, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, PropertyContentQuery.CancellationPolicyInfo cancellationPolicyInfo, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m261553Z1(list, z14, abstractC46506w0, abstractC46506w02, cancellationPolicyInfo, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final Unit m261562b1(List list, PropertyContentSectionGroup.ExpandoBodySubSections expandoBodySubSections, Function1 function1, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261548Y0(list, expandoBodySubSections, function1, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: b2 */
    public static final void m261563b2(final LodgingLinkMessage lodgingLinkMessage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1557482168);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingLinkMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1557482168, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionLinkMessage (PropertyContent.kt:1858)");
            }
            if (lodgingLinkMessage == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.d1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261568c2(lodgingLinkMessage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(1365356632);
                fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1365357464);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48461s5;
            String value = lodgingLinkMessage.getValue();
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            LodgingLinkMessage.Icon icon2 = lodgingLinkMessage.getIcon();
            AbstractC72106j.d dVar = new AbstractC72106j.d(value, enumC72105i, false, false, C62963h.m195970k((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken(), null, C18515R.drawable.icon__chevron_right, interfaceC3048aMo12172C, 0, 1), null, 44, null);
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "propertyContentSectionDialogLinkMessage"), 0.0f, f14, 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(1365372635);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(lodgingLinkMessage) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xg2.e1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82835d2.m261573d2(interfaceC74590vM234673a, lodgingLinkMessage, interfaceC77835d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261578e2(lodgingLinkMessage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c1 */
    public static final void m261567c1(boolean z14, final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final boolean z15;
        int i16;
        Modifier modifierM7348k;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-818977679);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            z15 = z14;
        } else if ((i14 & 6) == 0) {
            z15 = z14;
            i16 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z15 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-818977679, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentDetailDialogContainer (PropertyContent.kt:1895)");
            }
            if (m261604j3(interfaceC3048aMo12172C, 0) && z15) {
                interfaceC3048aMo12172C.mo12271u(-1780497655);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                modifierM7348k = C1998d1.m7351n(companion, c18518c.m48493w5(interfaceC3048aMo12172C, i18), c18518c.m48152F5(interfaceC3048aMo12172C, i18), c18518c.m48493w5(interfaceC3048aMo12172C, i18), c18518c.m48152F5(interfaceC3048aMo12172C, i18));
                interfaceC3048aMo12172C.mo12262r();
            } else if (z15) {
                interfaceC3048aMo12172C.mo12271u(1328045252);
                modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1328047204);
                modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C2043r1.m7569d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null).then(modifierM7348k), "propertyContentSectionGroupDetailedDialogContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            function3.invoke(C2044s.f10280a, interfaceC3048aMo12172C, Integer.valueOf((i16 & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261572d1(z15, function3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c2 */
    public static final Unit m261568c2(LodgingLinkMessage lodgingLinkMessage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261563b2(lodgingLinkMessage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: c3 */
    public static final List<Pair<PropertyContentSectionGroup, PropertyContentSectionGroup>> m261569c3(@NotNull PropertyContentQuery.PropertyInfo propertyInfo) {
        PropertyContentSectionGroup propertyContentSectionGroup;
        PropertyContentSectionGroup propertyContentSectionGroup2;
        PropertyContentSectionGroup propertyContentSectionGroup3;
        PropertyContentSectionGroup propertyContentSectionGroup4;
        PropertyContentSectionGroup propertyContentSectionGroup5;
        PropertyContentSectionGroup propertyContentSectionGroup6;
        Intrinsics.checkNotNullParameter(propertyInfo, "<this>");
        ArrayList arrayList = new ArrayList();
        AboutThisProperty.AboutThisProperty aboutThisProperty = propertyInfo.getAboutThisProperty().getPropertyContentSectionGroups().getAboutThisProperty();
        if (aboutThisProperty != null && (propertyContentSectionGroup6 = aboutThisProperty.getPropertyContentSectionGroup()) != null) {
            arrayList.add(TuplesKt.m122991a(propertyContentSectionGroup6, null));
        }
        AboutThisHost.AboutThisHost aboutThisHost = propertyInfo.getAboutThisHost().getPropertyContentSectionGroups().getAboutThisHost();
        if (aboutThisHost != null && (propertyContentSectionGroup5 = aboutThisHost.getPropertyContentSectionGroup()) != null) {
            arrayList.add(TuplesKt.m122991a(propertyContentSectionGroup5, null));
        }
        Amenities.Amenities amenities = propertyInfo.getAmenities().getAmenitiesSummary().getAmenities();
        if (amenities != null && (propertyContentSectionGroup4 = amenities.getPropertyContentSectionGroup()) != null) {
            Amenities.Amenities1 amenities2 = propertyInfo.getAmenities().getDetailedAmenitiesContent().getAmenities();
            arrayList.add(TuplesKt.m122991a(propertyContentSectionGroup4, amenities2 != null ? amenities2.getPropertyContentSectionGroup() : null));
        }
        Policies.Policies policies = propertyInfo.getPolicies().getPropertyContentSectionGroups().getPolicies();
        if (policies != null && (propertyContentSectionGroup3 = policies.getPropertyContentSectionGroup()) != null) {
            arrayList.add(TuplesKt.m122991a(propertyContentSectionGroup3, null));
        }
        ImportantInfo.ImportantInfo importantInfo = propertyInfo.getImportantInfo().getPropertyContentSectionGroups().getImportantInfo();
        if (importantInfo != null && (propertyContentSectionGroup2 = importantInfo.getPropertyContentSectionGroup()) != null) {
            arrayList.add(TuplesKt.m122991a(propertyContentSectionGroup2, null));
        }
        SpecialFeatures.SpecialFeatures specialFeatures = propertyInfo.getSpecialFeatures().getPropertyContentSectionGroups().getSpecialFeatures();
        if (specialFeatures != null && (propertyContentSectionGroup = specialFeatures.getPropertyContentSectionGroup()) != null) {
            arrayList.add(TuplesKt.m122991a(propertyContentSectionGroup, null));
        }
        return arrayList;
    }

    /* renamed from: d1 */
    public static final Unit m261572d1(boolean z14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261567c1(z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d2 */
    public static final Unit m261573d2(InterfaceC74590v interfaceC74590v, LodgingLinkMessage lodgingLinkMessage, InterfaceC77835d interfaceC77835d) {
        LodgingLinkMessage.ClientSideAnalytics clientSideAnalytics = lodgingLinkMessage.getLink().getClientSideAnalytics();
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics != null ? clientSideAnalytics.getClientSideAnalytics() : null);
        interfaceC77835d.publish(new PropertyDetailsOpenUrlSignal(null, lodgingLinkMessage.getLink().getUri().getValue(), 1, null));
        return Unit.f159932a;
    }

    /* renamed from: d3 */
    public static final Pair<Integer, Float> m261574d3(Integer num, boolean z14) {
        if (!z14) {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 1;
        return TuplesKt.m122991a(Integer.valueOf(iIntValue), Float.valueOf(iIntValue > 1 ? 0.999999f / iIntValue : 1.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110  */
    /* renamed from: e1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261577e1(final sy.PropertyContentSectionGroup.ElementsV2 r21, boolean r22, final boolean r23, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r24, boolean r25, boolean r26, boolean r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261577e1(sy.hh$f, boolean, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e2 */
    public static final Unit m261578e2(LodgingLinkMessage lodgingLinkMessage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261563b2(lodgingLinkMessage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e3 */
    public static /* synthetic */ Pair m261579e3(Integer num, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m261574d3(num, z14);
    }

    /* renamed from: f1 */
    public static final Unit m261582f1(PropertyContentSectionGroup.ElementsV2 elementsV2, boolean z14, boolean z15, Function1 function1, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261577e1(elementsV2, z14, z15, function1, z16, z17, z18, z19, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f2 */
    public static final void m261583f2(final PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1222434897);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentSectionListTypeDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1222434897, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentSectionListDialog (PropertyContent.kt:1812)");
            }
            if (propertyContentSectionListTypeDialog == null || propertyContentSectionListTypeDialog.m219723b().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.m1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261588g2(propertyContentSectionListTypeDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1873476218);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            String title = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1873473578);
            C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.d dVar = new AbstractC72106j.d(propertyContentSectionListTypeDialog.getTrigger().getMessage(), EnumC72105i.f289076g, false, false, C18515R.drawable.icon__chevron_right, null, EnumC72099c.f289051e, 44, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "propertyContentSectionListDialogLink");
            interfaceC3048aMo12172C.mo12271u(-1873460573);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(propertyContentSectionListTypeDialog);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xg2.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82835d2.m261593h2(interfaceC53449i1, tracking, propertyContentSectionListTypeDialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l | 48, 8);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                EgdsFullScreenDialog egdsFullScreenDialog = propertyContentSectionListTypeDialog.getDialog().getEgdsFullScreenDialog();
                if (egdsFullScreenDialog != null && (toolbar = egdsFullScreenDialog.getToolbar()) != null && (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) != null) {
                    title = egdsDialogToolbar.getTitle();
                }
                String str = title;
                interfaceC3048aMo12172C.mo12271u(-1873441726);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(propertyContentSectionListTypeDialog);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: xg2.o1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C82835d2.m261598i2(interfaceC53449i1, tracking, propertyContentSectionListTypeDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                c20520z.m59848h(new FullScreenDialogData(str, null, null, null, null, (Function0) objMo12199O3, C76975c.m241308e(657462035, true, new u(propertyContentSectionListTypeDialog), interfaceC3048aMo12172C, 54), 0, null, 414, null));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261603j2(propertyContentSectionListTypeDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f3 */
    public static final boolean m261584f3(PropertyContentSectionGroup propertyContentSectionGroup, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1997557170);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1997557170, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.hasExpandoBodySubsectionInSections (PropertyContent.kt:937)");
        }
        Iterator<T> it = propertyContentSectionGroup.m220119i().iterator();
        while (it.hasNext()) {
            if (m261654t3(((PropertyContentSectionGroup.Section) it.next()).getExpandoBodySubSections(), interfaceC3048a, 0)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return true;
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return false;
    }

    /* renamed from: g1 */
    public static final void m261587g1(final PropertyContentItemGraphics propertyContentItemGraphics, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1867234379);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentItemGraphics) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1867234379, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentItemGraphics (PropertyContent.kt:1423)");
            }
            if (propertyContentItemGraphics == null || propertyContentItemGraphics.m220653a().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.h0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261592h1(propertyContentItemGraphics, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "propertyContentContentItemGraphicsRow");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1000916376);
            Iterator<T> it = propertyContentItemGraphics.m220653a().iterator();
            while (it.hasNext()) {
                PropertyContentItemGraphics.OnIcon onIcon = ((PropertyContentItemGraphics.GraphicsV2) it.next()).getOnIcon();
                interfaceC3048aMo12172C.mo12271u(1000917885);
                if (onIcon != null) {
                    C62963h.m195963d(null, new C62959d(onIcon.getToken(), null, uh1.MEDIUM, null, null, null, 56, null), Integer.valueOf(C18515R.color.icon__primary__text_color), null, "propertyContentContentItemGraphics", null, interfaceC3048aMo12172C, (C62959d.f251130g << 3) | 24576, 41);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261597i1(propertyContentItemGraphics, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g2 */
    public static final Unit m261588g2(PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261583f2(propertyContentSectionListTypeDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g3 */
    public static final boolean m261589g3(boolean z14, boolean z15, boolean z16, String str) {
        return (!z14 || z15 || z16 || str == null || str.length() == 0) ? false : true;
    }

    /* renamed from: h1 */
    public static final Unit m261592h1(PropertyContentItemGraphics propertyContentItemGraphics, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261587g1(propertyContentItemGraphics, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h2 */
    public static final Unit m261593h2(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        C68042r.m213549l(interfaceC74590v, propertyContentSectionListTypeDialog.getTrigger().getAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: h3 */
    public static final boolean m261594h3(PropertyContentExpando propertyContentExpando) {
        if (propertyContentExpando == null || propertyContentExpando.getItems() == null) {
            return false;
        }
        Integer items = propertyContentExpando.getItems();
        Intrinsics.m123812g(items);
        return items.intValue() > 0;
    }

    /* renamed from: i1 */
    public static final Unit m261597i1(PropertyContentItemGraphics propertyContentItemGraphics, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261587g1(propertyContentItemGraphics, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i2 */
    public static final Unit m261598i2(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog) {
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        interfaceC53449i1.setValue(Boolean.FALSE);
        EgdsFullScreenDialog egdsFullScreenDialog = propertyContentSectionListTypeDialog.getDialog().getEgdsFullScreenDialog();
        C68042r.m213549l(interfaceC74590v, (egdsFullScreenDialog == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: i3 */
    public static final boolean m261599i3(PropertyContentSectionGroup.ExpandoBodySubSections expandoBodySubSections) {
        return m261594h3(expandoBodySubSections != null ? expandoBodySubSections.getPropertyContentExpando() : null);
    }

    /* renamed from: j1 */
    public static final void m261602j1(final PropertyContentItemImages propertyContentItemImages, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1176783067);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentItemImages) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1176783067, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentItemImages (PropertyContent.kt:1288)");
            }
            if (propertyContentItemImages == null || propertyContentItemImages.m221310a().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261607k1(propertyContentItemImages, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m261492K0(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "propertyContentContentItemImagesRow"), true, C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), null, propertyContentItemImages.m221310a().size() == 1 ? 1 : Integer.MAX_VALUE, C76975c.m241308e(-1142434656, true, new n(propertyContentItemImages), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 196662, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261612l1(propertyContentItemImages, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j2 */
    public static final Unit m261603j2(PropertyContentSectionListTypeDialog propertyContentSectionListTypeDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261583f2(propertyContentSectionListTypeDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j3 */
    public static final boolean m261604j3(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-210427425);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-210427425, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.isTablet (PropertyContent.kt:2083)");
        }
        boolean z14 = ((float) ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp) > EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: k1 */
    public static final Unit m261607k1(PropertyContentItemImages propertyContentItemImages, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261602j1(propertyContentItemImages, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k2 */
    public static final void m261608k2(final boolean z14, final int i14, final int i15, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1052839467);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1052839467, i17, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.RenderSpacerAndDivider (PropertyContent.kt:355)");
            }
            if (z14 && i14 == i15 - 1) {
                interfaceC3048aMo12172C.mo12271u(-1359282542);
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), "propertyContentSectionSpacer"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1359101440);
                C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "propertyContentSectionGroupDivider"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261613l2(z14, i14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k3 */
    public static final boolean m261609k3(PropertyContent.Expando expando) {
        return m261614l3(expando != null ? expando.getPropertyContentExpando() : null);
    }

    /* renamed from: l1 */
    public static final Unit m261612l1(PropertyContentItemImages propertyContentItemImages, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261602j1(propertyContentItemImages, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l2 */
    public static final Unit m261613l2(boolean z14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261608k2(z14, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l3 */
    public static final boolean m261614l3(PropertyContentExpando propertyContentExpando) {
        return propertyContentExpando != null && propertyContentExpando.getExpandButton().getPropertyContentExpandoButton().getText().length() > 0 && propertyContentExpando.getCollapseButton().getPropertyContentExpandoButton().getText().length() > 0;
    }

    /* renamed from: m1 */
    public static final void m261617m1(final PropertyContentItemMarkup propertyContentItemMarkup, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1686544763);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentItemMarkup) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1686544763, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentItemMarkup (PropertyContent.kt:1336)");
            }
            if (propertyContentItemMarkup == null || propertyContentItemMarkup.getContent().getMarkupType() != x82.f205955g || propertyContentItemMarkup.getContent().getText().length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.p
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261622n1(propertyContentItemMarkup, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final SpannableStringBuilder spannableStringBuilderM199163a = C64031b.m199163a(propertyContentItemMarkup.getContent().getText(), interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(C3080h.m12844b(companion), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(1390523350);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(spannableStringBuilderM199163a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xg2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C82835d2.m261627o1(spannableStringBuilderM199163a, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6657c, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            final float fM134866h = C42773v.m134866h(new AbstractC52073a.c(null, null, 0, null, 15, null).mo163777b(interfaceC3048aMo12172C, AbstractC52073a.c.f208127f));
            Modifier modifierM15206a = C3519q2.m15206a(companion, "propertyContentContentItemMarkup");
            interfaceC3048aMo12172C.mo12271u(1354501562);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fM134866h);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: xg2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C82835d2.m261632p1(fM134866h, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1354520958);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(spannableStringBuilderM199163a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: xg2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C82835d2.m261637q1(spannableStringBuilderM199163a, (EGDSTextView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261642r1(propertyContentItemMarkup, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010d  */
    /* renamed from: m2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261618m2(final sy.PropertyContentSectionGroup.Section r25, final java.util.List<sy.PropertyContentSectionGroup.Section> r26, final int r27, boolean r28, boolean r29, final kotlin.jvm.functions.Function1<? super xg2.AbstractC82828c, kotlin.Unit> r30, boolean r31, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, boolean r33, boolean r34, boolean r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261618m2(sy.hh$p, java.util.List, int, boolean, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: m3 */
    public static final boolean m261619m3(PropertyContentSectionGroup.Expando1 expando1) {
        return m261614l3(expando1 != null ? expando1.getPropertyContentExpando() : null);
    }

    /* renamed from: n1 */
    public static final Unit m261622n1(PropertyContentItemMarkup propertyContentItemMarkup, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261617m1(propertyContentItemMarkup, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n2 */
    public static final Unit m261623n2(PropertyContentSectionGroup.Section section, InterfaceC74590v interfaceC74590v) {
        PropertyContentSectionGroup.ImpressionAnalytics impressionAnalytics = section.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, C86982b.m272981b(impressionAnalytics.getClientSideImpressionEventAnalytics(), vr0.f205001h));
        }
        return Unit.f159932a;
    }

    /* renamed from: n3 */
    public static final boolean m261624n3(PropertyContentSectionGroup.Expando expando) {
        return m261614l3(expando != null ? expando.getPropertyContentExpando() : null);
    }

    /* renamed from: o1 */
    public static final Unit m261627o1(SpannableStringBuilder spannableStringBuilder, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, spannableStringBuilder.toString());
        return Unit.f159932a;
    }

    /* renamed from: o2 */
    public static final Unit m261628o2(PropertyContentSectionGroup.Section section, List list, int i14, boolean z14, boolean z15, Function1 function1, boolean z16, Function2 function2, boolean z17, boolean z18, boolean z19, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m261618m2(section, list, i14, z14, z15, function1, z16, function2, z17, z18, z19, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: o3 */
    public static final boolean m261629o3(PropertyContentSectionGroup.ExpandoBodySubSections expandoBodySubSections) {
        return m261614l3(expandoBodySubSections != null ? expandoBodySubSections.getPropertyContentExpando() : null) && m261599i3(expandoBodySubSections);
    }

    /* renamed from: p1 */
    public static final EGDSTextView m261632p1(float f14, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EGDSTextView eGDSTextView = new EGDSTextView(context, null, 0, 6, null);
        eGDSTextView.setTextSize(f14);
        eGDSTextView.setTextColor(eGDSTextView.getResources().getColor(new AbstractC52073a.c(null, null, 0, null, 15, null).getTheme().getColor(), context.getTheme()));
        eGDSTextView.setTypefaceByWeight(new AbstractC52073a.c(null, null, 0, null, 15, null).getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String().m31074s());
        eGDSTextView.setLineHeight((int) eGDSTextView.getResources().getDimension(C18515R.dimen.font__line_height__300));
        return eGDSTextView;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fe  */
    /* renamed from: p2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261633p2(androidx.compose.p019ui.Modifier r25, final java.lang.String r26, final java.lang.String r27, final com.bex.graphqlmodels.egds.fragment.Icon r28, java.lang.String r29, final md3.AbstractC52077e r30, boolean r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 859
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261633p2(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, com.bex.graphqlmodels.egds.fragment.Icon, java.lang.String, md3.e, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p3 */
    public static final boolean m261634p3(PropertyContentSectionHeader propertyContentSectionHeader) {
        if (propertyContentSectionHeader == null) {
            return false;
        }
        String text = propertyContentSectionHeader.getText();
        if (text != null && text.length() != 0) {
            return true;
        }
        String subText = propertyContentSectionHeader.getSubText();
        if ((subText != null && subText.length() != 0) || propertyContentSectionHeader.getIcon() != null) {
            return true;
        }
        PropertyContentSectionHeader.HeaderImage headerImage = propertyContentSectionHeader.getHeaderImage();
        String url = headerImage != null ? headerImage.getUrl() : null;
        return (url == null || url.length() == 0) ? false : true;
    }

    /* renamed from: q1 */
    public static final Unit m261637q1(SpannableStringBuilder spannableStringBuilder, EGDSTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(spannableStringBuilder);
        return Unit.f159932a;
    }

    /* renamed from: q2 */
    public static final Unit m261638q2(Modifier modifier, String str, String str2, Icon icon, String str3, AbstractC52077e abstractC52077e, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261633p2(modifier, str, str2, icon, str3, abstractC52077e, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q3 */
    public static final boolean m261639q3(PropertyContentSectionGroup.BodySubSection bodySubSection) {
        List<PropertyContentSectionGroup.ElementsV2> listM220128b;
        return ((bodySubSection == null || (listM220128b = bodySubSection.m220128b()) == null) ? 0 : listM220128b.size()) > 0;
    }

    /* renamed from: r1 */
    public static final Unit m261642r1(PropertyContentItemMarkup propertyContentItemMarkup, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261617m1(propertyContentItemMarkup, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r2 */
    public static final Unit m261643r2(Modifier modifier, String str, String str2, Icon icon, String str3, AbstractC52077e abstractC52077e, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261633p2(modifier, str, str2, icon, str3, abstractC52077e, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r3 */
    public static final boolean m261644r3(boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1783506810);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1783506810, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.rowSpacesBetweenItems (PropertyContent.kt:1281)");
        }
        boolean z18 = z14 && z15 && !z16 && !z17;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z18;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0085, code lost:
    
        if (r0.length() != 0) goto L49;
     */
    /* renamed from: s1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261647s1(final sy.PropertyContentItemText r10, final float r11, final boolean r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261647s1(sy.vf, float, boolean, androidx.compose.runtime.a, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: s2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261648s2(final androidx.compose.foundation.layout.InterfaceC2035o1 r19, final java.lang.String r20, float r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261648s2(androidx.compose.foundation.layout.o1, java.lang.String, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s3 */
    public static final float m261649s3(boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48461s5;
        interfaceC3048a.mo12271u(-383250985);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-383250985, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.setSubSectionHeight (PropertyContent.kt:816)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(774606021);
            if (z15 && z16) {
                interfaceC3048a.mo12271u(-2053220518);
                fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(774695766);
                boolean z18 = false;
                if (z17 && m261604j3(interfaceC3048a, 0)) {
                    z18 = true;
                }
                interfaceC3048a.mo12262r();
                if (z18) {
                    interfaceC3048a.mo12271u(-2053218470);
                    fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-2053217158);
                    fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                    interfaceC3048a.mo12262r();
                }
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(774809133);
            fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48461s5;
    }

    /* renamed from: t1 */
    public static final Unit m261652t1(PropertyContentItemText propertyContentItemText, float f14, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261647s1(propertyContentItemText, f14, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t2 */
    public static final Unit m261653t2(InterfaceC2035o1 interfaceC2035o1, String str, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261648s2(interfaceC2035o1, str, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t3 */
    public static final boolean m261654t3(PropertyContentSectionGroup.ExpandoBodySubSections expandoBodySubSections, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1661037478);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1661037478, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.shouldAddBodySubSectionExpando (PropertyContent.kt:932)");
        }
        boolean zM261629o3 = m261629o3(expandoBodySubSections);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM261629o3;
    }

    /* renamed from: u1 */
    public static final Unit m261657u1(PropertyContentItemText propertyContentItemText, float f14, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261647s1(propertyContentItemText, f14, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u2 */
    public static final Unit m261658u2(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: u3 */
    public static final boolean m261659u3(PropertyContentSectionHeader propertyContentSectionHeader, boolean z14, boolean z15) {
        PropertyContentSectionHeader.Icon icon;
        if (m261634p3(propertyContentSectionHeader) && z14 && !z15) {
            return ((propertyContentSectionHeader == null || (icon = propertyContentSectionHeader.getIcon()) == null) ? null : icon.getIcon()) == null;
        }
        return false;
    }

    /* renamed from: v1 */
    public static final void m261662v1(final PropertyContentItemTexts propertyContentItemTexts, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1265543479);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(propertyContentItemTexts) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1265543479, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentItemTexts (PropertyContent.kt:1403)");
            }
            if (propertyContentItemTexts == null || propertyContentItemTexts.m222576a().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.y
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82835d2.m261667w1(propertyContentItemTexts, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "propertyContentContentItemTexts");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(302916826);
            for (PropertyContentItemTexts.Content content : propertyContentItemTexts.m222576a()) {
                LodgingEnrichedMessageData lodgingEnrichedMessageDataM261674x3 = m261674x3(content.getPropertyContentText().getPrimary());
                LodgingEnrichedMessageData lodgingEnrichedMessageDataM261679y3 = m261679y3(content.getPropertyContentText().getSecondary());
                int i16 = LodgingEnrichedMessageData.f218456h;
                C55212s.m171806o(lodgingEnrichedMessageDataM261674x3, null, lodgingEnrichedMessageDataM261679y3, 0.0f, null, false, interfaceC3048aMo12172C, i16 | (i16 << 6), 58);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261672x1(propertyContentItemTexts, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v2 */
    public static final Unit m261663v2(InterfaceC2035o1 interfaceC2035o1, String str, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261648s2(interfaceC2035o1, str, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v3 */
    public static final boolean m261664v3(boolean z14, boolean z15, int i14, int i15, String str) {
        return z14 && z15 && i14 < i15 && str != null && str.length() != 0;
    }

    /* renamed from: w1 */
    public static final Unit m261667w1(PropertyContentItemTexts propertyContentItemTexts, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261662v1(propertyContentItemTexts, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0193  */
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261668w2(final androidx.compose.foundation.layout.InterfaceC2035o1 r17, final java.lang.String r18, final java.lang.String r19, final md3.AbstractC52077e r20, boolean r21, float r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261668w2(androidx.compose.foundation.layout.o1, java.lang.String, java.lang.String, md3.e, boolean, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w3 */
    public static final boolean m261669w3(boolean z14, PropertyContentSectionGroup.Action1 action1) {
        return z14 && action1 != null;
    }

    /* renamed from: x1 */
    public static final Unit m261672x1(PropertyContentItemTexts propertyContentItemTexts, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261662v1(propertyContentItemTexts, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x2 */
    public static final Unit m261673x2(InterfaceC2035o1 interfaceC2035o1, String str, String str2, AbstractC52077e abstractC52077e, boolean z14, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261668w2(interfaceC2035o1, str, str2, abstractC52077e, z14, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x3 */
    public static final LodgingEnrichedMessageData m261674x3(PropertyContentText.Primary primary) {
        List listM123527n;
        Mark mark;
        Icon icon;
        String string = StringsKt.m130352t1(primary.getValue()).toString();
        List<String> listM220677f = primary.m220677f();
        C62970o c62970oM196002m = null;
        if (listM220677f != null) {
            List<String> list = listM220677f;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(new LodgingEnrichedMessageData((String) it.next(), null, null, null, null, null, C55186f.m171758b(null, "200", 0, null, 13, null), 62, null));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        PropertyContentText.Icon icon2 = primary.getIcon();
        C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 1, null);
        String accessibilityLabel = primary.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        PropertyContentText.EgdsMark egdsMark = primary.getEgdsMark();
        if (egdsMark != null && (mark = egdsMark.getMark()) != null) {
            c62970oM196002m = C62974s.m196002m(mark, null, "", 1, null);
        }
        return new LodgingEnrichedMessageData(string, listM123527n, c62959dM195969j, accessibilityLabel, null, c62970oM196002m, C55186f.m171758b(primary.getState(), "300", 0, null, 12, null), 16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00eb  */
    /* renamed from: y1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261677y1(final java.util.List<sy.PropertyContent.Item> r23, final int r24, final float r25, final boolean r26, final boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg2.C82835d2.m261677y1(java.util.List, int, float, boolean, boolean, boolean, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y2 */
    public static final void m261678y2(final PropertyContent.LeadingGraphic leadingGraphic, final Function1<? super AbstractC82828c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1833233819);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(leadingGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1833233819, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.SectionLeadingGraphic (PropertyContent.kt:1578)");
            }
            PropertyContent.OnPropertyImage onPropertyImage = leadingGraphic != null ? leadingGraphic.getOnPropertyImage() : null;
            interfaceC3048aMo12172C.mo12271u(-1398418868);
            if (onPropertyImage != null) {
                m261454A2(onPropertyImage.getPropertyContentLeadingGraphic(), function1, interfaceC3048aMo12172C, i15 & 112);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            PropertyContent.OnLodgingGalleryCarousel onLodgingGalleryCarousel = leadingGraphic != null ? leadingGraphic.getOnLodgingGalleryCarousel() : null;
            if (onLodgingGalleryCarousel != null) {
                m261474F2(onLodgingGalleryCarousel.getLodgingGalleryCarousel(), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82835d2.m261683z2(leadingGraphic, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y3 */
    public static final LodgingEnrichedMessageData m261679y3(PropertyContentText.Secondary secondary) {
        if (secondary == null) {
            return null;
        }
        return new LodgingEnrichedMessageData(secondary.getValue(), null, null, null, null, null, C55186f.m171758b(null, "300", 0, null, 13, null), 62, null);
    }

    /* renamed from: z1 */
    public static final Unit m261682z1(List list, int i14, float f14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261677y1(list, i14, f14, z14, z15, z16, z17, z18, z19, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: z2 */
    public static final Unit m261683z2(PropertyContent.LeadingGraphic leadingGraphic, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261678y2(leadingGraphic, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
