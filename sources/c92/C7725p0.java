package c92;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import b92.InsurtechOptInRadioState;
import c92.C7725p0;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import dd3.EnumC21639b;
import du3.C23268a;
import e92.InsuranceTrackingData;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import ge.EgdsStandardLink;
import h92.C31608k1;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37246k1;
import jm1.InterfaceC37222e1;
import k92.C38978a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ResidencyDetailsInput;
import md0.m53;
import md0.um0;
import md0.xx1;
import o92.InsurtechUpdateProductSelectionData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechDialog;
import p390ku.InsurtechElement;
import p390ku.InsurtechModuleHeading;
import p390ku.InsurtechRadioGroupWrapper;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.InsurtechSection;
import p390ku.InsurtechSpannableText;
import p390ku.InsurtechTestimonialFragment;
import p390ku.InsurtechUpdateOfferAction;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p415lq.UIGraphicFragment;
import p518pu.InsuranceQuery;
import p658v0.C76975c;
import p92.C59781c;
import pq1.C60875j;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import ru.InsurtechBadge;
import ru.InsurtechStandardBadge;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechContent.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0091\u0002\u0010)\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00072\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\n0\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u0006\u0010\u001e\u001a\u00020\r2$\u0010#\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f0\u00042\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0001¢\u0006\u0004\b)\u0010*\u001a»\u0001\u0010,\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\r2$\u0010#\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f0\u00042\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001a\u008b\u0001\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`&H\u0003¢\u0006\u0004\b1\u00102\u001aé\u0001\u00103\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\n0\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\r2$\u0010#\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f0\u00042\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0003¢\u0006\u0004\b3\u00104\u001a\u001f\u00105\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b5\u00106\u001a}\u00108\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00107\u001a\u0004\u0018\u00010/2\u0006\u0010\u001c\u001a\u00020\u001b2$\u0010#\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f0\u00042\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0003¢\u0006\u0004\b8\u00109\u001a\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\rH\u0003¢\u0006\u0004\b;\u0010<\u001a\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0003¢\u0006\u0004\b?\u0010@\u001a¹\u0001\u0010A\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\n0\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`&H\u0003¢\u0006\u0004\bA\u0010B\u001a\u00ad\u0001\u0010C\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00072\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\n0\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0003¢\u0006\u0004\bC\u0010D\u001a?\u0010F\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010E\u001a\u00020\u000eH\u0001¢\u0006\u0004\bF\u0010G\u001ai\u0010N\u001a\u00020\n2\u0010\u0010J\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010I\u0018\u00010H2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010H2\u0006\u0010M\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\n0\u0016H\u0003¢\u0006\u0004\bN\u0010O\u001a3\u0010P\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007H\u0001¢\u0006\u0004\bP\u0010Q\u001aI\u0010R\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007H\u0003¢\u0006\u0004\bR\u0010S\u001a\u0017\u0010T\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0002H\u0003¢\u0006\u0004\bT\u0010U\u001a\u0019\u0010V\u001a\u0004\u0018\u00010\u000e2\u0006\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\bV\u0010W\u001a)\u0010[\u001a\u0004\u0018\u00010/2\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010H2\u0006\u0010Z\u001a\u00020\rH\u0002¢\u0006\u0004\b[\u0010\\\u001a\u000f\u0010]\u001a\u00020\nH\u0003¢\u0006\u0004\b]\u0010^¨\u0006a²\u0006\u000e\u0010_\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010`\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010_\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010`\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lpu/a$m;", "shopInsurtechOffers", "Lkotlin/Function0;", "Lb92/c;", "insurtechOptInRadioState", "Lkotlin/Function2;", "Lmd0/l53;", "Lmd0/m53;", "", "onResidencyChange", "Lkotlin/Function3;", "", "Lku/e6;", "", "handleInsuranceOptIn", "", "isPartialLoading", "checkoutSessionId", "Lmd0/xx1;", "lineOfBusinessDomain", "Lkotlin/Function1;", "Le92/b;", "onCoverageListLinkClick", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "Lo92/a;", "insurtechUpdateActionData", "hasResidencyError", "compactViewType", "Lkotlin/Triple;", "Lnu/b1;", "Lnu/m1;", "Lku/j4;", "insurtechCompactNudgeView", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStreamEventList", "switchBackToInitialView", "Q", "(Landroidx/compose/ui/Modifier;Lpu/a$m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/relocation/b;Lo92/a;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "insurtechRadioGroupWrapperData", "e0", "(Lpu/a$m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/relocation/b;Lo92/a;Lku/e6;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", "Lku/h1;", "benefitDialogData", "i0", "(Lpu/a$m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/relocation/b;Lo92/a;Lku/h1;Lku/e6;Ljava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "H", "(Lpu/a$m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/relocation/b;Lo92/a;Lku/e6;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "z", "(Ljava/lang/String;Lpu/a$m;Landroidx/compose/runtime/a;I)V", "residencyDialogData", "x0", "(Lku/h1;Lku/h1;Lo92/a;Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "heading", "a0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lku/x3;", "insurtechModuleHeading", "J", "(Lku/x3;Landroidx/compose/runtime/a;I)V", "L", "(Lpu/a$m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/relocation/b;Lo92/a;Lku/h1;Lku/e6;Ljava/util/ArrayList;Landroidx/compose/runtime/a;III)V", "F", "(Lpu/a$m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/relocation/b;Lo92/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "insurtechRadioGroupWrapper", "D", "(Lo92/a;Lkotlin/jvm/functions/Function3;Lku/e6;Landroidx/compose/runtime/a;I)V", "", "Lge/x7;", "insurtechLinks", "Lku/m7$a;", "egClickStreamAnalytics", "isResidencyCardNull", "T", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "B", "(Lo92/a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "c0", "(Lpu/a$m;Lo92/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "t0", "(Lpu/a$m;Landroidx/compose/runtime/a;I)V", "L0", "(Lpu/a$m;)Lku/e6;", "Lpu/a$g;", "dialog", "dialogId", "K0", "(Ljava/util/List;Ljava/lang/String;)Lku/h1;", "v0", "(Landroidx/compose/runtime/a;I)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.p0 */
/* loaded from: classes19.dex */
public final class C7725p0 {

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$HandleCompactResidencyCallback$1$1", m123675f = "InsurtechContent.kt", m123676l = {1072}, m123677m = "invokeSuspend")
    /* renamed from: c92.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39642d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f39643e;

        /* renamed from: f */
        public final /* synthetic */ Function2<ResidencyDetailsInput, m53, Unit> f39644f;

        /* compiled from: InsurtechContent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lku/p;", "action", "", "<anonymous>", "(Lku/p;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$HandleCompactResidencyCallback$1$1$1$1", m123675f = "InsurtechContent.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: c92.p0$a$a, reason: collision with other inner class name */
        public static final class C89350a extends SuspendLambda implements Function2<InsurtechActionFragment, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f39645d;

            /* renamed from: e */
            public /* synthetic */ Object f39646e;

            /* renamed from: f */
            public final /* synthetic */ C59781c f39647f;

            /* renamed from: g */
            public final /* synthetic */ Function2<ResidencyDetailsInput, m53, Unit> f39648g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89350a(C59781c c59781c, Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, Continuation<? super C89350a> continuation) {
                super(2, continuation);
                this.f39647f = c59781c;
                this.f39648g = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89350a c89350a = new C89350a(this.f39647f, this.f39648g, continuation);
                c89350a.f39646e = obj;
                return c89350a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                UpfunnelInsurtechSetResidencyAction.Value value;
                UpfunnelInsurtechSetResidencyAction.Value value2;
                C23268a.m68194g();
                if (this.f39645d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InsurtechActionFragment insurtechActionFragment = (InsurtechActionFragment) this.f39646e;
                if (insurtechActionFragment != null) {
                    C59781c c59781c = this.f39647f;
                    Function2<ResidencyDetailsInput, m53, Unit> function2 = this.f39648g;
                    if (c59781c.get_residencyClick()) {
                        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = insurtechActionFragment.getUpfunnelInsurtechSetResidencyAction();
                        String regionCode = null;
                        m53 residencyState = upfunnelInsurtechSetResidencyAction != null ? upfunnelInsurtechSetResidencyAction.getResidencyState() : null;
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        AbstractC46506w0.Present presentM146518b = companion.m146518b((upfunnelInsurtechSetResidencyAction == null || (value2 = upfunnelInsurtechSetResidencyAction.getValue()) == null) ? null : value2.getCountryCode());
                        if (upfunnelInsurtechSetResidencyAction != null && (value = upfunnelInsurtechSetResidencyAction.getValue()) != null) {
                            regionCode = value.getRegionCode();
                        }
                        function2.invoke(new ResidencyDetailsInput(presentM146518b, companion.m146518b(regionCode)), residencyState);
                        c59781c.m186895K3(false);
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InsurtechActionFragment insurtechActionFragment, Continuation<? super Unit> continuation) {
                return ((C89350a) create(insurtechActionFragment, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39643e = insurtechUpdateProductSelectionData;
            this.f39644f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39643e, this.f39644f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f39642d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C59781c insurtechUpdateProductSelectionViewModel = this.f39643e.getInsurtechUpdateProductSelectionViewModel();
                if (insurtechUpdateProductSelectionViewModel != null) {
                    Function2<ResidencyDetailsInput, m53, Unit> function2 = this.f39644f;
                    InterfaceC5625s0<InsurtechActionFragment> interfaceC5625s0M186900r3 = insurtechUpdateProductSelectionViewModel.m186900r3();
                    C89350a c89350a = new C89350a(insurtechUpdateProductSelectionViewModel, function2, null);
                    this.f39642d = 1;
                    if (C5608k.m25696k(interfaceC5625s0M186900r3, c89350a, this) == objM68194g) {
                        return objM68194g;
                    }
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

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$HandleLaunchEffectForAddProtection$1$1", m123675f = "InsurtechContent.kt", m123676l = {979}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: c92.p0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39649d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechRadioGroupWrapper f39650e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f39651f;

        /* renamed from: g */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f39652g;

        /* compiled from: InsurtechContent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lku/kb;", "action", "", "<anonymous>", "(Lku/kb;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$HandleLaunchEffectForAddProtection$1$1$2$1", m123675f = "InsurtechContent.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: c92.p0$b$a */
        public static final class a extends SuspendLambda implements Function2<InsurtechUpdateOfferAction, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f39653d;

            /* renamed from: e */
            public /* synthetic */ Object f39654e;

            /* renamed from: f */
            public final /* synthetic */ C59781c f39655f;

            /* renamed from: g */
            public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f39656g;

            /* renamed from: h */
            public final /* synthetic */ Ref.ObjectRef<String> f39657h;

            /* renamed from: i */
            public final /* synthetic */ InsurtechRadioGroupWrapper f39658i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C59781c c59781c, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, Ref.ObjectRef<String> objectRef, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39655f = c59781c;
                this.f39656g = function3;
                this.f39657h = objectRef;
                this.f39658i = insurtechRadioGroupWrapper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f39655f, this.f39656g, this.f39657h, this.f39658i, continuation);
                aVar.f39654e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f39653d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InsurtechUpdateOfferAction insurtechUpdateOfferAction = (InsurtechUpdateOfferAction) this.f39654e;
                if (insurtechUpdateOfferAction != null) {
                    C59781c c59781c = this.f39655f;
                    Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f39656g;
                    Ref.ObjectRef<String> objectRef = this.f39657h;
                    InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = this.f39658i;
                    if (c59781c.get_addProtection() && c59781c.get_removeAddProtection()) {
                        function3.invoke(objectRef.f160328d, insurtechRadioGroupWrapper, Boxing.m123672d(1));
                        c59781c.m186894J3(false);
                    } else if (c59781c.get_addProtection()) {
                        function3.invoke(String.valueOf(insurtechUpdateOfferAction.getInsuranceOfferToken()), insurtechRadioGroupWrapper, Boxing.m123672d(0));
                    }
                    c59781c.m186890F3(false);
                    c59781c.m186892H3(null);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InsurtechUpdateOfferAction insurtechUpdateOfferAction, Continuation<? super Unit> continuation) {
                return ((a) create(insurtechUpdateOfferAction, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39650e = insurtechRadioGroupWrapper;
            this.f39651f = insurtechUpdateProductSelectionData;
            this.f39652g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f39650e, this.f39651f, this.f39652g, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f39649d
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.m122984b(r10)
                goto L8e
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                kotlin.ResultKt.m122984b(r10)
                kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                r6.<init>()
                java.lang.String r10 = ""
                r6.f160328d = r10
                ku.e6 r1 = r9.f39650e
                ku.e6$c r1 = r1.getInsurtechRadioGroup()
                ku.a6 r1 = r1.getInsurtechRadioGroup()
                java.util.List r1 = r1.m131693a()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
                r3 = 0
            L39:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto L6f
                java.lang.Object r4 = r1.next()
                int r5 = r3 + 1
                if (r3 >= 0) goto L4a
                kotlin.collections.C41063f.m123537x()
            L4a:
                ku.a6$a r4 = (p390ku.InsurtechRadioGroup.Option) r4
                if (r3 != r2) goto L6d
                ku.y5 r3 = r4.getInsurtechRadioButton()
                ku.p8 r3 = r3.getInsurtechShoppingRadioButton()
                if (r3 == 0) goto L6a
                ku.p8$d r3 = r3.getItem()
                if (r3 == 0) goto L6a
                ge.t6 r3 = r3.getEgdsRadioButton()
                if (r3 == 0) goto L6a
                java.lang.String r3 = r3.getValue()
                if (r3 != 0) goto L6b
            L6a:
                r3 = r10
            L6b:
                r6.f160328d = r3
            L6d:
                r3 = r5
                goto L39
            L6f:
                o92.a r10 = r9.f39651f
                p92.c r4 = r10.getInsurtechUpdateProductSelectionViewModel()
                if (r4 == 0) goto L8e
                kotlin.jvm.functions.Function3<java.lang.String, ku.e6, java.lang.Integer, kotlin.Unit> r5 = r9.f39652g
                ku.e6 r7 = r9.f39650e
                aw3.s0 r10 = r4.m186902t3()
                c92.p0$b$a r3 = new c92.p0$b$a
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                r9.f39649d = r2
                java.lang.Object r9 = aw3.C5608k.m25696k(r10, r3, r9)
                if (r9 != r0) goto L8e
                return r0
            L8e:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c92.p0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f39659d;

        /* renamed from: e */
        public final /* synthetic */ boolean f39660e;

        /* renamed from: f */
        public final /* synthetic */ InsuranceQuery.ShopInsurtechOffers f39661f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f39662g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Boolean> f39663h;

        /* renamed from: i */
        public final /* synthetic */ Function2<ResidencyDetailsInput, m53, Unit> f39664i;

        /* renamed from: j */
        public final /* synthetic */ String f39665j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f39666k;

        /* renamed from: l */
        public final /* synthetic */ Function1<InsuranceTrackingData, Unit> f39667l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f39668m;

        /* renamed from: n */
        public final /* synthetic */ Function0<InsurtechOptInRadioState> f39669n;

        /* renamed from: o */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f39670o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC2306b f39671p;

        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, boolean z15, InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function0<Boolean> function0, Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, String str, xx1 xx1Var, Function1<? super InsuranceTrackingData, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<InsurtechOptInRadioState> function02, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InterfaceC2306b interfaceC2306b) {
            this.f39659d = z14;
            this.f39660e = z15;
            this.f39661f = shopInsurtechOffers;
            this.f39662g = insurtechUpdateProductSelectionData;
            this.f39663h = function0;
            this.f39664i = function2;
            this.f39665j = str;
            this.f39666k = xx1Var;
            this.f39667l = function1;
            this.f39668m = interfaceC53449i1;
            this.f39669n = function02;
            this.f39670o = function3;
            this.f39671p = interfaceC2306b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m32047a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            InterfaceC3048a interfaceC3048a2;
            InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers;
            InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData;
            InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData2;
            InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers2;
            xx1 xx1Var;
            boolean z14;
            String str;
            int i16;
            int i17;
            int i18;
            InsurtechSection insurtechSection;
            List<InsurtechSection.Element> listM132307b;
            Object next;
            InsurtechElement insurtechElement;
            ArrayList arrayList;
            ArrayList arrayList2;
            boolean z15;
            List<InsurtechSection.Element> listM132307b2;
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                interfaceC3048a3.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1928323964, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCard.<anonymous> (InsurtechContent.kt:868)");
            }
            boolean z16 = this.f39659d;
            boolean z17 = this.f39660e;
            InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers3 = this.f39661f;
            InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData3 = this.f39662g;
            Function0<Boolean> function0 = this.f39663h;
            Function2<ResidencyDetailsInput, m53, Unit> function2 = this.f39664i;
            String str2 = this.f39665j;
            xx1 xx1Var2 = this.f39666k;
            Function1<InsuranceTrackingData, Unit> function1 = this.f39667l;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f39668m;
            Function0<InsurtechOptInRadioState> function02 = this.f39669n;
            Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f39670o;
            InterfaceC2306b interfaceC2306b = this.f39671p;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a3, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048a3, i19)), interfaceC3048a3, 0);
            if (z16) {
                interfaceC3048a3.mo12271u(-1593207141);
                C7725p0.m32036v0(interfaceC3048a3, 0);
                interfaceC3048a3.mo12262r();
            } else {
                interfaceC3048a3.mo12271u(-1593002758);
                if (z17) {
                    interfaceC3048a3.mo12271u(-1593095634);
                    interfaceC3048a2 = interfaceC3048a3;
                    i15 = i19;
                    C7725p0.m31998c0(shopInsurtechOffers3, insurtechUpdateProductSelectionData3, function0, function2, interfaceC3048a2, 0);
                    shopInsurtechOffers = shopInsurtechOffers3;
                    interfaceC3048a2.mo12262r();
                    insurtechUpdateProductSelectionData = insurtechUpdateProductSelectionData3;
                } else {
                    i15 = i19;
                    interfaceC3048a2 = interfaceC3048a3;
                    shopInsurtechOffers = shopInsurtechOffers3;
                    interfaceC3048a2.mo12271u(-1592721991);
                    InsuranceQuery.ResidencyCard residencyCard = shopInsurtechOffers.getResidencyCard();
                    if (residencyCard == null) {
                        insurtechUpdateProductSelectionData = insurtechUpdateProductSelectionData3;
                    } else {
                        insurtechUpdateProductSelectionData = insurtechUpdateProductSelectionData3;
                        C7668d3.m31776g(residencyCard.getInsurtechMessagingCard(), function2, function0, interfaceC3048a2, 0);
                        C18452r.m46347a(C1998d1.m7349l(C3519q2.m15206a(companion, "InsurtechCardDivider"), c18518c.m48120B5(interfaceC3048a2, i15), c18518c.m48144E5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                }
                InsuranceQuery.ContentSection contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers.m190519d());
                InsurtechSpannableText insurtechSpannableText = null;
                InsurtechSection insurtechSection2 = contentSection != null ? contentSection.getInsurtechSection() : null;
                interfaceC3048a2.mo12271u(1888313928);
                if (insurtechSection2 != null) {
                    List<InsuranceQuery.Dialog> listM190520e = shopInsurtechOffers.m190520e();
                    InsuranceQuery.Residency residency = shopInsurtechOffers.getResidency();
                    InsurtechResidencyModuleFragment insurtechResidencyModuleFragment = residency != null ? residency.getInsurtechResidencyModuleFragment() : null;
                    shopInsurtechOffers2 = shopInsurtechOffers;
                    z14 = z17;
                    insurtechUpdateProductSelectionData2 = insurtechUpdateProductSelectionData;
                    i16 = i15;
                    interfaceC3048a3 = interfaceC3048a;
                    C7671e1.m31828w(insurtechUpdateProductSelectionData2, insurtechSection2, str2, xx1Var2, listM190520e, insurtechResidencyModuleFragment, function1, interfaceC3048a3, 0);
                    str = str2;
                    xx1Var = xx1Var2;
                } else {
                    insurtechUpdateProductSelectionData2 = insurtechUpdateProductSelectionData;
                    shopInsurtechOffers2 = shopInsurtechOffers;
                    xx1Var = xx1Var2;
                    z14 = z17;
                    str = str2;
                    i16 = i15;
                    interfaceC3048a3 = interfaceC3048a2;
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048a3.mo12271u(1888334490);
                if (z14) {
                    i17 = 0;
                } else {
                    Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "InsurtechCardFullWidthDivider"), 0.0f, c18518c.m48128C5(interfaceC3048a3, i16), 0.0f, 0.0f, 13, null);
                    i17 = 0;
                    C18452r.m46347a(modifierM7352o, interfaceC3048a3, 0);
                }
                interfaceC3048a3.mo12262r();
                InsuranceQuery.ContentSection contentSection2 = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers2.m190519d());
                InsurtechSection insurtechSection3 = contentSection2 != null ? contentSection2.getInsurtechSection() : null;
                interfaceC3048a3.mo12271u(1888347417);
                if (insurtechSection3 != null) {
                    C7732q2.m32077n(insurtechSection3, function02, function3, interfaceC2306b, insurtechUpdateProductSelectionData2, interfaceC3048a3, 0);
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048a3.mo12271u(1888364251);
                if (z14) {
                    InsuranceQuery.ContentSection contentSection3 = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers2.m190519d());
                    InsurtechSection insurtechSection4 = contentSection3 != null ? contentSection3.getInsurtechSection() : null;
                    if (insurtechSection4 == null || (listM132307b2 = insurtechSection4.m132307b()) == null) {
                        arrayList = null;
                    } else {
                        List<InsurtechSection.Element> list = listM132307b2;
                        arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(((InsurtechSection.Element) it4.next()).getInsurtechElement().getEgdsStandardLink());
                        }
                    }
                    List<InsurtechSection.EgClickStreamAnalytic> listM132306a = insurtechSection4 != null ? insurtechSection4.m132306a() : null;
                    if (shopInsurtechOffers2.getResidencyCard() == null) {
                        ArrayList arrayList3 = arrayList;
                        z15 = 1;
                        arrayList2 = arrayList3;
                    } else {
                        arrayList2 = arrayList;
                        z15 = i17;
                    }
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    i18 = i17;
                    C7725p0.m31986T(arrayList2, listM132306a, z15, str, xx1Var, C1998d1.m7352o(companion3, c18518c2.m48144E5(interfaceC3048a3, i24), c18518c2.m48517z5(interfaceC3048a3, i24), c18518c2.m48144E5(interfaceC3048a3, i24), 0.0f, 8, null), function1, interfaceC3048a3, 0, 0);
                } else {
                    i18 = i17;
                }
                interfaceC3048a3.mo12262r();
                InsuranceQuery.ContentSection contentSection4 = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers2.m190519d());
                if (contentSection4 != null && (insurtechSection = contentSection4.getInsurtechSection()) != null && (listM132307b = insurtechSection.m132307b()) != null) {
                    Iterator<T> it5 = listM132307b.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it5.next();
                            if (((InsurtechSection.Element) next).getInsurtechElement().getInsurtechSpannableText() != null) {
                                break;
                            }
                        }
                    }
                    InsurtechSection.Element element = (InsurtechSection.Element) next;
                    if (element != null && (insurtechElement = element.getInsurtechElement()) != null) {
                        insurtechSpannableText = insurtechElement.getInsurtechSpannableText();
                    }
                }
                InsurtechSpannableText insurtechSpannableText2 = insurtechSpannableText;
                interfaceC3048a3.mo12271u(1888403371);
                if (insurtechSpannableText2 != null) {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    C18518c c18518c3 = C18518c.f60317a;
                    int i25 = C18518c.f60318b;
                    C7686h1.m31894c(insurtechSpannableText2, C1998d1.m7349l(companion4, c18518c3.m48144E5(interfaceC3048a3, i25), c18518c3.m48128C5(interfaceC3048a3, i25)), interfaceC3048a3, i18, i18);
                }
                interfaceC3048a3.mo12262r();
                if (z14 && interfaceC53449i1.getValue().booleanValue()) {
                    C7725p0.m32032t0(shopInsurtechOffers2, interfaceC3048a3, i18);
                }
                interfaceC3048a3.mo12262r();
            }
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m32047a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$InsurtechCompactInitialCard$1$1", m123675f = "InsurtechContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: c92.p0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39672d;

        /* renamed from: e */
        public /* synthetic */ Object f39673e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f39674f;

        /* renamed from: g */
        public final /* synthetic */ Function0<InsurtechOptInRadioState> f39675g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f39676h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, Function0<InsurtechOptInRadioState> function0, InterfaceC53434f1 interfaceC53434f1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f39674f = interfaceC77835d;
            this.f39675g = function0;
            this.f39676h = interfaceC53434f1;
        }

        /* renamed from: n */
        public static final Unit m32049n(Function0 function0, InterfaceC53434f1 interfaceC53434f1, C37246k1 c37246k1) {
            if (Intrinsics.m123810e(c37246k1.getTopic(), "insurance")) {
                C7725p0.m31980N(interfaceC53434f1, ((InsurtechOptInRadioState) function0.invoke()).getSelectedRadioIndex());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f39674f, this.f39675g, this.f39676h, continuation);
            dVar.f39673e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f39672d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f39673e;
            InterfaceC77835d interfaceC77835d = this.f39674f;
            final Function0<InsurtechOptInRadioState> function0 = this.f39675g;
            final InterfaceC53434f1 interfaceC53434f1 = this.f39676h;
            Function1 function1 = new Function1() { // from class: c92.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C7725p0.d.m32049n(function0, interfaceC53434f1, (C37246k1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37246k1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.p0$e */
    public static final class e implements Function3<EgdsStandardLink, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsuranceQuery.ShopInsurtechOffers f39677d;

        /* renamed from: e */
        public final /* synthetic */ String f39678e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f39679f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InsuranceTrackingData, Unit> f39680g;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, String str, xx1 xx1Var, Function1<? super InsuranceTrackingData, Unit> function1) {
            this.f39677d = shopInsurtechOffers;
            this.f39678e = str;
            this.f39679f = xx1Var;
            this.f39680g = function1;
        }

        /* renamed from: a */
        public final void m32050a(EgdsStandardLink insurtechLink, InterfaceC3048a interfaceC3048a, int i14) {
            InsurtechSection insurtechSection;
            Intrinsics.checkNotNullParameter(insurtechLink, "insurtechLink");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1977499856, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCompactInitialCard.<anonymous>.<anonymous>.<anonymous> (InsurtechContent.kt:723)");
            }
            InsuranceQuery.ContentSection contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(this.f39677d.m190519d());
            C7725p0.m31986T(C41062e.m123518e(insurtechLink), (contentSection == null || (insurtechSection = contentSection.getInsurtechSection()) == null) ? null : insurtechSection.m132306a(), this.f39677d.getResidencyCard() == null, this.f39678e, this.f39679f, C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), this.f39680g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(EgdsStandardLink egdsStandardLink, InterfaceC3048a interfaceC3048a, Integer num) {
            m32050a(egdsStandardLink, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c92.p0$f */
    public static final class f implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f39681d;

        /* renamed from: e */
        public final /* synthetic */ InsuranceQuery.ShopInsurtechOffers f39682e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f39683f;

        /* renamed from: g */
        public final /* synthetic */ String f39684g;

        /* renamed from: h */
        public final /* synthetic */ xx1 f39685h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InsuranceTrackingData, Unit> f39686i;

        /* renamed from: j */
        public final /* synthetic */ Function0<InsurtechOptInRadioState> f39687j;

        /* renamed from: k */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f39688k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC2306b f39689l;

        /* JADX WARN: Multi-variable type inference failed */
        public f(boolean z14, InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, String str, xx1 xx1Var, Function1<? super InsuranceTrackingData, Unit> function1, Function0<InsurtechOptInRadioState> function0, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InterfaceC2306b interfaceC2306b) {
            this.f39681d = z14;
            this.f39682e = shopInsurtechOffers;
            this.f39683f = insurtechUpdateProductSelectionData;
            this.f39684g = str;
            this.f39685h = xx1Var;
            this.f39686i = function1;
            this.f39687j = function0;
            this.f39688k = function3;
            this.f39689l = interfaceC2306b;
        }

        /* renamed from: a */
        public final void m32051a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-229912737, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCompactInitialCard.<anonymous>.<anonymous> (InsurtechContent.kt:748)");
            }
            boolean z14 = this.f39681d;
            InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers = this.f39682e;
            InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData2 = this.f39683f;
            String str = this.f39684g;
            xx1 xx1Var = this.f39685h;
            Function1<InsuranceTrackingData, Unit> function1 = this.f39686i;
            Function0<InsurtechOptInRadioState> function0 = this.f39687j;
            Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f39688k;
            InterfaceC2306b interfaceC2306b = this.f39689l;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            if (z14) {
                interfaceC3048a2.mo12271u(332120779);
                C7725p0.m32036v0(interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(332254885);
                InsuranceQuery.ContentSection contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers.m190519d());
                InsurtechSection insurtechSection = contentSection != null ? contentSection.getInsurtechSection() : null;
                interfaceC3048a2.mo12271u(1673288408);
                if (insurtechSection != null) {
                    List<InsuranceQuery.Dialog> listM190520e = shopInsurtechOffers.m190520e();
                    InsuranceQuery.Residency residency = shopInsurtechOffers.getResidency();
                    C7671e1.m31828w(insurtechUpdateProductSelectionData2, insurtechSection, str, xx1Var, listM190520e, residency != null ? residency.getInsurtechResidencyModuleFragment() : null, function1, interfaceC3048a2, 0);
                    insurtechUpdateProductSelectionData = insurtechUpdateProductSelectionData2;
                    interfaceC3048a2 = interfaceC3048a2;
                } else {
                    insurtechUpdateProductSelectionData = insurtechUpdateProductSelectionData2;
                }
                interfaceC3048a2.mo12262r();
                C2809s0.m11172a(C1998d1.m7352o(C3519q2.m15206a(companion, "InsurtechCardFullWidthCompactDivider"), 0.0f, c18518c.m48128C5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null), C18516a.f60310a.m47437b(interfaceC3048a2, C18516a.f60311b), c18518c.m48388j4(interfaceC3048a2, i15), 0.0f, interfaceC3048a2, 0, 8);
                InsuranceQuery.ContentSection contentSection2 = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers.m190519d());
                InsurtechSection insurtechSection2 = contentSection2 != null ? contentSection2.getInsurtechSection() : null;
                if (insurtechSection2 != null) {
                    C7732q2.m32077n(insurtechSection2, function0, function3, interfaceC2306b, insurtechUpdateProductSelectionData, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m32051a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.p0$g */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f39690d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f39691e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC37222e1 f39692f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f39693g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f39694h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechCoverageLinkForNudge$openWebView$97(Ljava/lang/String;Lcom/eg/android/core/signals/SignalProvider;Lcom/eg/shareduicomponents/checkout/common/NetworkStatusProvider;Lcom/eg/shareduicore/providers/TelemetryProvider;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f39690d = str;
            this.f39691e = interfaceC77835d;
            this.f39692f = interfaceC37222e1;
            this.f39693g = interfaceC74589u;
            this.f39694h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C7725p0.m31991Y(this.f39690d, this.f39691e, this.f39692f, this.f39693g, this.f39694h, p04);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.p0$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f39695d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechCoverageLinkForNudge$closeWebView$98(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f39695d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C7725p0.m31987U(this.f39695d);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$InsurtechHybridResidency$1$3$1", m123675f = "InsurtechContent.kt", m123676l = {1122}, m123677m = "invokeSuspend")
    /* renamed from: c92.p0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39696d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f39697e;

        /* renamed from: f */
        public final /* synthetic */ Function2<ResidencyDetailsInput, m53, Unit> f39698f;

        /* compiled from: InsurtechContent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lku/p;", "action", "", "<anonymous>", "(Lku/p;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$InsurtechHybridResidency$1$3$1$1$1", m123675f = "InsurtechContent.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: c92.p0$i$a */
        public static final class a extends SuspendLambda implements Function2<InsurtechActionFragment, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f39699d;

            /* renamed from: e */
            public /* synthetic */ Object f39700e;

            /* renamed from: f */
            public final /* synthetic */ C59781c f39701f;

            /* renamed from: g */
            public final /* synthetic */ Function2<ResidencyDetailsInput, m53, Unit> f39702g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C59781c c59781c, Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39701f = c59781c;
                this.f39702g = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f39701f, this.f39702g, continuation);
                aVar.f39700e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                UpfunnelInsurtechSetResidencyAction.Value value;
                UpfunnelInsurtechSetResidencyAction.Value value2;
                C23268a.m68194g();
                if (this.f39699d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InsurtechActionFragment insurtechActionFragment = (InsurtechActionFragment) this.f39700e;
                if (insurtechActionFragment != null) {
                    C59781c c59781c = this.f39701f;
                    Function2<ResidencyDetailsInput, m53, Unit> function2 = this.f39702g;
                    if (c59781c.get_residencyClick()) {
                        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = insurtechActionFragment.getUpfunnelInsurtechSetResidencyAction();
                        String regionCode = null;
                        m53 residencyState = upfunnelInsurtechSetResidencyAction != null ? upfunnelInsurtechSetResidencyAction.getResidencyState() : null;
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        AbstractC46506w0.Present presentM146518b = companion.m146518b((upfunnelInsurtechSetResidencyAction == null || (value2 = upfunnelInsurtechSetResidencyAction.getValue()) == null) ? null : value2.getCountryCode());
                        if (upfunnelInsurtechSetResidencyAction != null && (value = upfunnelInsurtechSetResidencyAction.getValue()) != null) {
                            regionCode = value.getRegionCode();
                        }
                        function2.invoke(new ResidencyDetailsInput(presentM146518b, companion.m146518b(regionCode)), residencyState);
                        c59781c.m186895K3(false);
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InsurtechActionFragment insurtechActionFragment, Continuation<? super Unit> continuation) {
                return ((a) create(insurtechActionFragment, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f39697e = insurtechUpdateProductSelectionData;
            this.f39698f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f39697e, this.f39698f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f39696d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C59781c insurtechUpdateProductSelectionViewModel = this.f39697e.getInsurtechUpdateProductSelectionViewModel();
                if (insurtechUpdateProductSelectionViewModel != null) {
                    Function2<ResidencyDetailsInput, m53, Unit> function2 = this.f39698f;
                    InterfaceC5625s0<InsurtechActionFragment> interfaceC5625s0M186900r3 = insurtechUpdateProductSelectionViewModel.m186900r3();
                    a aVar = new a(insurtechUpdateProductSelectionViewModel, function2, null);
                    this.f39696d = 1;
                    if (C5608k.m25696k(interfaceC5625s0M186900r3, aVar, this) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechContentKt$InsurtechRightCTAInitialCard$1$1", m123675f = "InsurtechContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: c92.p0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39703d;

        /* renamed from: e */
        public /* synthetic */ Object f39704e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f39705f;

        /* renamed from: g */
        public final /* synthetic */ Function0<InsurtechOptInRadioState> f39706g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f39707h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC77835d interfaceC77835d, Function0<InsurtechOptInRadioState> function0, InterfaceC53434f1 interfaceC53434f1, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f39705f = interfaceC77835d;
            this.f39706g = function0;
            this.f39707h = interfaceC53434f1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m32054n(Function0 function0, InterfaceC53434f1 interfaceC53434f1, C37246k1 c37246k1) {
            if (Intrinsics.m123810e(c37246k1.getTopic(), "insurance")) {
                C7725p0.m32016l0(interfaceC53434f1, ((InsurtechOptInRadioState) function0.invoke()).getSelectedRadioIndex());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f39705f, this.f39706g, this.f39707h, continuation);
            jVar.f39704e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f39703d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f39704e;
            InterfaceC77835d interfaceC77835d = this.f39705f;
            final Function0<InsurtechOptInRadioState> function0 = this.f39706g;
            final InterfaceC53434f1 interfaceC53434f1 = this.f39707h;
            Function1 function1 = new Function1() { // from class: c92.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C7725p0.j.m32054n(function0, interfaceC53434f1, (C37246k1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37246k1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.p0$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f39708d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechRightCTAInitialCard$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f39708d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C7725p0.m32030s0(this.f39708d, p04);
        }
    }

    /* compiled from: InsurtechContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.p0$l */
    public /* synthetic */ class l extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f39709d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechRightCTAInitialCard$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f39709d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C7725p0.m32012j0(this.f39709d);
        }
    }

    /* renamed from: A */
    public static final Unit m31955A(String str, InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32043z(str, shopInsurtechOffers, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m31957B(@NotNull final InsurtechUpdateProductSelectionData insurtechUpdateActionData, @NotNull final Function2<? super ResidencyDetailsInput, ? super m53, Unit> onResidencyChange, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(insurtechUpdateActionData, "insurtechUpdateActionData");
        Intrinsics.checkNotNullParameter(onResidencyChange, "onResidencyChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1266795462);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechUpdateActionData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResidencyChange) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1266795462, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.HandleCompactResidencyCallback (InsurtechContent.kt:1068)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1060391559);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(insurtechUpdateActionData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(insurtechUpdateActionData, onResidencyChange, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m31959C(insurtechUpdateActionData, onResidencyChange, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m31959C(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31957B(insurtechUpdateProductSelectionData, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m31961D(@NotNull final InsurtechUpdateProductSelectionData insurtechUpdateActionData, @NotNull final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> handleInsuranceOptIn, @NotNull final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(insurtechUpdateActionData, "insurtechUpdateActionData");
        Intrinsics.checkNotNullParameter(handleInsuranceOptIn, "handleInsuranceOptIn");
        Intrinsics.checkNotNullParameter(insurtechRadioGroupWrapper, "insurtechRadioGroupWrapper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-389197976);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechUpdateActionData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleInsuranceOptIn) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-389197976, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.HandleLaunchEffectForAddProtection (InsurtechContent.kt:967)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1026134943);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) | interfaceC3048aMo12172C.mo12203Q(insurtechUpdateActionData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(insurtechRadioGroupWrapper, insurtechUpdateActionData, handleInsuranceOptIn, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m31963E(insurtechUpdateActionData, handleInsuranceOptIn, insurtechRadioGroupWrapper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m31963E(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31961D(insurtechUpdateProductSelectionData, function3, insurtechRadioGroupWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m31965F(final InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, final Function0<InsurtechOptInRadioState> function0, final Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, final boolean z14, final String str, final xx1 xx1Var, final Function1<? super InsuranceTrackingData, Unit> function1, final InterfaceC2306b interfaceC2306b, final InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, final Function0<Boolean> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function0<InsurtechOptInRadioState> function03;
        Function2<? super ResidencyDetailsInput, ? super m53, Unit> function22;
        Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function32;
        String str2;
        xx1 xx1Var2;
        Function1<? super InsuranceTrackingData, Unit> function12;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-759197178);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(shopInsurtechOffers) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            function03 = function0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 32 : 16;
        } else {
            function03 = function0;
        }
        if ((i14 & 384) == 0) {
            function22 = function2;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 256 : 128;
        } else {
            function22 = function2;
        }
        if ((i14 & 3072) == 0) {
            function32 = function3;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 2048 : 1024;
        } else {
            function32 = function3;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            str2 = str;
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 131072 : 65536;
        } else {
            str2 = str;
        }
        if ((1572864 & i14) == 0) {
            xx1Var2 = xx1Var;
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((12582912 & i14) == 0) {
            function12 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC2306b) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(function02) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-759197178, i16, i17, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCard (InsurtechContent.kt:860)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            boolean zM116449e = C38978a.m116449e(abstractC74583o);
            interfaceC3048aMo12172C.mo12271u(-968030458);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(C38978a.m116448d(abstractC74583o)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, null, null, null, null, false, false, false, null, null, C76975c.m241308e(-1928323964, true, new c(z14, zM116449e, shopInsurtechOffers, insurtechUpdateProductSelectionData, function02, function22, str2, xx1Var2, function12, (InterfaceC53449i1) objMo12199O, function03, function32, interfaceC2306b), interfaceC3048aMo12172C, 54), interfaceC3048a2, 6, 6, 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m31967G(shopInsurtechOffers, function0, function2, function3, z14, str, xx1Var, function1, interfaceC2306b, insurtechUpdateProductSelectionData, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m31967G(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function0 function0, Function2 function2, Function3 function3, boolean z14, String str, xx1 xx1Var, Function1 function1, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31965F(shopInsurtechOffers, function0, function2, function3, z14, str, xx1Var, function1, interfaceC2306b, insurtechUpdateProductSelectionData, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0290 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31969H(final p518pu.InsuranceQuery.ShopInsurtechOffers r33, final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r34, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r35, final boolean r36, final java.lang.String r37, final md0.xx1 r38, final kotlin.jvm.functions.Function1<? super e92.InsuranceTrackingData, kotlin.Unit> r39, final androidx.compose.foundation.relocation.InterfaceC2306b r40, final o92.InsurtechUpdateProductSelectionData r41, p390ku.InsurtechRadioGroupWrapper r42, final java.lang.String r43, final kotlin.jvm.functions.Function0<kotlin.Triple<nu.InsurtechNudgeAcceptanceView, nu.InsurtechNudgeRejectedView, p390ku.InsurtechNudgeRejectedCollapsedView>> r44, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r45, final kotlin.jvm.functions.Function0<kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m31969H(pu.a$m, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, boolean, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, androidx.compose.foundation.relocation.b, o92.a, ku.e6, java.lang.String, kotlin.jvm.functions.Function0, java.util.ArrayList, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m31971I(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function0 function0, Function3 function3, boolean z14, String str, xx1 xx1Var, Function1 function1, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, String str2, Function0 function02, ArrayList arrayList, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m31969H(shopInsurtechOffers, function0, function3, z14, str, xx1Var, function1, interfaceC2306b, insurtechUpdateProductSelectionData, insurtechRadioGroupWrapper, str2, function02, arrayList, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m31973J(final InsurtechModuleHeading insurtechModuleHeading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        UIGraphicFragment uIGraphicFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(997045244);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechModuleHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(997045244, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCompactHeading (InsurtechContent.kt:608)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C62931l.m195906b(C3519q2.m15206a(companion, "InsurtechCompactHeading"), new EgdsHeading(insurtechModuleHeading.getHeading(), um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            InsurtechModuleHeading.Graphic graphic = insurtechModuleHeading.getGraphic();
            UIGraphicFragment.OnIllustration onIllustration = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null) ? null : uIGraphicFragment.getOnIllustration();
            interfaceC3048aMo12172C.mo12271u(-1310032758);
            if (onIllustration == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(remote, C3519q2.m15206a(companion, "InsurtechRightCTAHeadingIllustration"), null, new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048aMo12172C, i16), c18518c.m48354f2(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247575l, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1597488, 0, 8100);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m31975K(insurtechModuleHeading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m31975K(InsurtechModuleHeading insurtechModuleHeading, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31973J(insurtechModuleHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final InsurtechDialog m31976K0(List<InsuranceQuery.Dialog> list, String str) {
        InsurtechDialog insurtechDialog = null;
        if (list != null) {
            for (InsuranceQuery.Dialog dialog : list) {
                if (Intrinsics.m123810e(dialog.getInsurtechDialog().getDialogId(), str)) {
                    insurtechDialog = dialog.getInsurtechDialog();
                }
            }
        }
        return insurtechDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:318:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31977L(final p518pu.InsuranceQuery.ShopInsurtechOffers r38, final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r39, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r40, final boolean r41, final java.lang.String r42, final md0.xx1 r43, final kotlin.jvm.functions.Function1<? super e92.InsuranceTrackingData, kotlin.Unit> r44, final androidx.compose.foundation.relocation.InterfaceC2306b r45, final o92.InsurtechUpdateProductSelectionData r46, p390ku.InsurtechDialog r47, p390ku.InsurtechRadioGroupWrapper r48, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m31977L(pu.a$m, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, boolean, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, androidx.compose.foundation.relocation.b, o92.a, ku.h1, ku.e6, java.util.ArrayList, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: L0 */
    public static final InsurtechRadioGroupWrapper m31978L0(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers) {
        List<InsurtechSection.Element> listM132307b;
        InsuranceQuery.ContentSection contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers.m190519d());
        InsurtechSection insurtechSection = contentSection != null ? contentSection.getInsurtechSection() : null;
        if (insurtechSection == null || (listM132307b = insurtechSection.m132307b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM132307b.iterator();
        while (it.hasNext()) {
            InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = ((InsurtechSection.Element) it.next()).getInsurtechElement().getInsurtechRadioGroupWrapper();
            if (insurtechRadioGroupWrapper != null) {
                arrayList.add(insurtechRadioGroupWrapper);
            }
        }
        return (InsurtechRadioGroupWrapper) CollectionsKt.firstOrNull(arrayList);
    }

    /* renamed from: M */
    public static final int m31979M(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: N */
    public static final void m31980N(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: O */
    public static final Unit m31981O(InterfaceC53434f1 interfaceC53434f1, int i14) {
        m31980N(interfaceC53434f1, i14);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m31982P(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function0 function0, Function3 function3, boolean z14, String str, xx1 xx1Var, Function1 function1, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, InsurtechDialog insurtechDialog, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, ArrayList arrayList, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m31977L(shopInsurtechOffers, function0, function3, z14, str, xx1Var, function1, interfaceC2306b, insurtechUpdateProductSelectionData, insurtechDialog, insurtechRadioGroupWrapper, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0174  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31983Q(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final p518pu.InsuranceQuery.ShopInsurtechOffers r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super md0.ResidencyDetailsInput, ? super md0.m53, kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r38, final boolean r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, @org.jetbrains.annotations.NotNull final md0.xx1 r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super e92.InsuranceTrackingData, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.relocation.InterfaceC2306b r43, @org.jetbrains.annotations.NotNull final o92.InsurtechUpdateProductSelectionData r44, kotlin.jvm.functions.Function0<java.lang.Boolean> r45, @org.jetbrains.annotations.NotNull final java.lang.String r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Triple<nu.InsurtechNudgeAcceptanceView, nu.InsurtechNudgeRejectedView, p390ku.InsurtechNudgeRejectedCollapsedView>> r47, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m31983Q(androidx.compose.ui.Modifier, pu.a$m, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, boolean, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, androidx.compose.foundation.relocation.b, o92.a, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, java.util.ArrayList, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: R */
    public static final boolean m31984R() {
        return false;
    }

    /* renamed from: S */
    public static final Unit m31985S(Modifier modifier, InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function0 function0, Function2 function2, Function3 function3, boolean z14, String str, xx1 xx1Var, Function1 function1, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function0 function02, String str2, Function0 function03, ArrayList arrayList, Function0 function04, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m31983Q(modifier, shopInsurtechOffers, function0, function2, function3, z14, str, xx1Var, function1, interfaceC2306b, insurtechUpdateProductSelectionData, function02, str2, function03, arrayList, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018f  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31986T(final java.util.List<ge.EgdsStandardLink> r22, final java.util.List<p390ku.InsurtechSection.EgClickStreamAnalytic> r23, final boolean r24, final java.lang.String r25, final md0.xx1 r26, androidx.compose.p019ui.Modifier r27, final kotlin.jvm.functions.Function1<? super e92.InsuranceTrackingData, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m31986T(java.util.List, java.util.List, boolean, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final void m31987U(InterfaceC53449i1<String> interfaceC53449i1) {
        m31990X(interfaceC53449i1, null);
    }

    /* renamed from: V */
    public static final Unit m31988V(List list, List list2, boolean z14, String str, xx1 xx1Var, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31986T(list, list2, z14, str, xx1Var, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final String m31989W(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: X */
    public static final void m31990X(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: Y */
    public static final void m31991Y(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final InterfaceC53449i1<String> interfaceC53449i1, final String str2) {
        C9039d.m35723c("onInsuranceLinkSelection", "insurance", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: c92.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7725p0.m31992Z(str2, interfaceC53449i1);
            }
        });
    }

    /* renamed from: Z */
    public static final Unit m31992Z(String str, InterfaceC53449i1 interfaceC53449i1) {
        m31990X(interfaceC53449i1, str);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m31994a0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(491849851);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(491849851, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechHeading (InsurtechContent.kt:596)");
            }
            C62931l.m195906b(C3519q2.m15206a(Modifier.INSTANCE, "InsurtechHeading"), new EgdsHeading(str, null), null, um0.f202304k, 0, interfaceC3048aMo12172C, 3078, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m31996b0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m31996b0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31994a0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m31998c0(final InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, final InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, final Function0<Boolean> function0, final Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        Function0<Boolean> function02;
        InsurtechDialog insurtechDialog;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(943521269);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(shopInsurtechOffers) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(943521269, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechHybridResidency (InsurtechContent.kt:1100)");
            }
            InsuranceQuery.Residency residency = shopInsurtechOffers.getResidency();
            if (residency != null) {
                List<InsuranceQuery.Dialog> listM190520e = shopInsurtechOffers.m190520e();
                if (listM190520e != null) {
                    insurtechDialog = null;
                    for (InsuranceQuery.Dialog dialog : listM190520e) {
                        if (Intrinsics.m123810e(dialog.get__typename(), "InsurtechDialog") && Intrinsics.m123810e(dialog.getInsurtechDialog().getDialogId(), "RESIDENCY_DIALOG")) {
                            insurtechDialog = dialog.getInsurtechDialog();
                        }
                    }
                } else {
                    insurtechDialog = null;
                }
                C59781c insurtechUpdateProductSelectionViewModel = insurtechUpdateProductSelectionData.getInsurtechUpdateProductSelectionViewModel();
                interfaceC3048aMo12172C.mo12271u(-454465854);
                if (insurtechUpdateProductSelectionViewModel != null) {
                    C7699k.m31916g(residency.getInsurtechResidencyModuleFragment(), insurtechDialog, insurtechUpdateProductSelectionViewModel, function02, interfaceC3048aMo12172C, (i15 << 3) & 7168);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-1443247259);
                boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new i(insurtechUpdateProductSelectionData, function2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m32000d0(shopInsurtechOffers, insurtechUpdateProductSelectionData, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m32000d0(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31998c0(shopInsurtechOffers, insurtechUpdateProductSelectionData, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d A[PHI: r17
  0x010d: PHI (r17v12 int) = (r17v4 int), (r17v7 int), (r17v8 int) binds: [B:97:0x010b, B:104:0x011d, B:103:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0110  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32002e0(final p518pu.InsuranceQuery.ShopInsurtechOffers r24, final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r25, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r26, final androidx.compose.foundation.relocation.InterfaceC2306b r27, final o92.InsurtechUpdateProductSelectionData r28, p390ku.InsurtechRadioGroupWrapper r29, final java.lang.String r30, kotlin.jvm.functions.Function0<kotlin.Triple<nu.InsurtechNudgeAcceptanceView, nu.InsurtechNudgeRejectedView, p390ku.InsurtechNudgeRejectedCollapsedView>> r31, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r32, final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m32002e0(pu.a$m, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.foundation.relocation.b, o92.a, ku.e6, java.lang.String, kotlin.jvm.functions.Function0, java.util.ArrayList, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m32004f0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m32006g0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m32008h0(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function0 function0, Function3 function3, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, String str, Function0 function02, ArrayList arrayList, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m32002e0(shopInsurtechOffers, function0, function3, interfaceC2306b, insurtechUpdateProductSelectionData, insurtechRadioGroupWrapper, str, function02, arrayList, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010a  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32010i0(final p518pu.InsuranceQuery.ShopInsurtechOffers r28, final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r29, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r30, final androidx.compose.foundation.relocation.InterfaceC2306b r31, final o92.InsurtechUpdateProductSelectionData r32, p390ku.InsurtechDialog r33, p390ku.InsurtechRadioGroupWrapper r34, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m32010i0(pu.a$m, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.foundation.relocation.b, o92.a, ku.h1, ku.e6, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j0 */
    public static final void m32012j0(InterfaceC53449i1<String> interfaceC53449i1) {
        m32020n0(interfaceC53449i1, null);
    }

    /* renamed from: k0 */
    public static final int m32014k0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: l0 */
    public static final void m32016l0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: m0 */
    public static final String m32018m0(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n0 */
    public static final void m32020n0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: o0 */
    public static final Unit m32022o0() {
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m32024p0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        m32016l0(interfaceC53434f1, i14);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m32026q0(ResidencyDetailsInput residencyDetailsInput, m53 m53Var, List list) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m32028r0(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function0 function0, Function3 function3, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, InsurtechDialog insurtechDialog, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m32010i0(shopInsurtechOffers, function0, function3, interfaceC2306b, insurtechUpdateProductSelectionData, insurtechDialog, insurtechRadioGroupWrapper, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final void m32030s0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m32020n0(interfaceC53449i1, str);
    }

    /* renamed from: t0 */
    public static final void m32032t0(final InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1047230340);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shopInsurtechOffers) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1047230340, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechTestimonialComponent (InsurtechContent.kt:1147)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            C2044s c2044s = C2044s.f10280a;
            InsuranceQuery.Testimonial testimonial = shopInsurtechOffers.getTestimonial();
            InsurtechTestimonialFragment insurtechTestimonialFragment = testimonial != null ? testimonial.getInsurtechTestimonialFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-446002784);
            if (insurtechTestimonialFragment != null) {
                C18452r.m46347a(C1998d1.m7350m(C3519q2.m15206a(companion, "InsurtechCardDivider"), c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), interfaceC3048aMo12172C, 0);
                C31608k1.m93923j0(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), insurtechTestimonialFragment, false, false, interfaceC3048aMo12172C, 384, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m32034u0(shopInsurtechOffers, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u0 */
    public static final Unit m32034u0(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32032t0(shopInsurtechOffers, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final void m32036v0(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1197621197);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1197621197, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.PartialLoader (InsurtechContent.kt:1193)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "Insurance Coverage Loading"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190242r(C1998d1.m7352o(C2043r1.m7574i(modifierM7573h, c18518c.m48436p4(interfaceC3048aMo12172C, i15)), c18518c.m48144E5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i15), 6, null), null, null, EnumC21639b.f74830d, null, 0.0f, null, interfaceC3048aMo12172C, 3072, 118);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m32038w0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w0 */
    public static final Unit m32038w0(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32036v0(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32040x0(final p390ku.InsurtechDialog r17, final p390ku.InsurtechDialog r18, o92.InsurtechUpdateProductSelectionData r19, kotlin.jvm.functions.Function0<kotlin.Triple<nu.InsurtechNudgeAcceptanceView, nu.InsurtechNudgeRejectedView, p390ku.InsurtechNudgeRejectedCollapsedView>> r20, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7725p0.m32040x0(ku.h1, ku.h1, o92.a, kotlin.jvm.functions.Function0, java.util.ArrayList, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y0 */
    public static final Unit m32042y0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m32043z(final String str, final InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechBadge insurtechBadge;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-390991220);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shopInsurtechOffers) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-390991220, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.BadgeAndHeaderView (InsurtechContent.kt:515)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            boolean z14 = C38978a.m116446b(abstractC74583o) || C38978a.m116447c(abstractC74583o);
            boolean zM116445a = C38978a.m116445a(abstractC74583o);
            boolean zM116450f = C38978a.m116450f(abstractC74583o);
            boolean zM116449e = C38978a.m116449e(abstractC74583o);
            boolean zM123810e = Intrinsics.m123810e(str, "COMPACT_ACCEPTANCE_VIEW");
            if (!zM116445a || !zM123810e) {
                InsuranceQuery.Badge badge = shopInsurtechOffers.getBadge();
                Unit unit = null;
                InsurtechStandardBadge insurtechStandardBadge = (badge == null || (insurtechBadge = badge.getInsurtechBadge()) == null) ? null : insurtechBadge.getInsurtechStandardBadge();
                interfaceC3048aMo12172C.mo12271u(-1614809402);
                if (insurtechStandardBadge != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C35325f.m105605c(C3519q2.m15206a(companion, "InsurtechBadge"), new EgdsStandardBadge(insurtechStandardBadge.getAccessibility(), insurtechStandardBadge.getEgdsElementId(), insurtechStandardBadge.getText(), insurtechStandardBadge.getTheme(), insurtechStandardBadge.getSize(), null, null), null, interfaceC3048aMo12172C, 6, 4);
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                boolean zM123810e2 = Intrinsics.m123810e(str, "COMPACT_INITIAL_VIEW");
                boolean zM123810e3 = Intrinsics.m123810e(str, "COMPACT_REJECTED_VIEW");
                boolean zM123810e4 = Intrinsics.m123810e(str, "ERROR_VIEW_INITIAL");
                if ((zM116450f && (zM123810e2 || zM123810e4)) || z14 || ((zM116445a && (zM123810e2 || zM123810e3)) || ((!z14 && !zM116445a && !zM116450f) || zM116449e))) {
                    InsuranceQuery.Header header = shopInsurtechOffers.getHeader();
                    InsurtechModuleHeading insurtechModuleHeading = header != null ? header.getInsurtechModuleHeading() : null;
                    interfaceC3048aMo12172C.mo12271u(-1614766723);
                    if (insurtechModuleHeading != null) {
                        m31973J(insurtechModuleHeading, interfaceC3048aMo12172C, 0);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1614768276);
                    if (unit == null) {
                        m31994a0(shopInsurtechOffers.getHeading(), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7725p0.m31955A(str, shopInsurtechOffers, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z0 */
    public static final Unit m32044z0(InsurtechDialog insurtechDialog, InsurtechDialog insurtechDialog2, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function0 function0, ArrayList arrayList, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32040x0(insurtechDialog, insurtechDialog2, insurtechUpdateProductSelectionData, function0, arrayList, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
