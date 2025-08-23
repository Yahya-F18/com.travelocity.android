package kotlin;

import a03.C0083j;
import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateAffiliateTagRequestInput;
import md0.AffiliatesJourneyContextInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesStateCheckQuery;
import p317ic.ConfirmAffiliateAccountLinkMutation;
import p317ic.CreateAffiliateCustomLinkMutation;
import p317ic.CreateAffiliateTagMutation;
import p317ic.CreateLinkMutation;
import p378kc.AffiliatesCreateAffiliateTagFailureResponse;
import p378kc.AffiliatesCreateAffiliateTagSuccessResponse;
import p378kc.AffiliatesCreateTagForm;
import p378kc.AffiliatesFieldError;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesShowDescriptiveLinkFormAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesSwitch;
import p378kc.AffiliatesText;
import re.EgdsRegexInputValidation;
import re.EgdsTextInputField;
import rz2.C66892f0;
import sk1.AffiliateTagModel;
import sk1.CreateLinkQueryParametersModel;
import sk1.LodgingLinkSheetSuccessModel;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uk1.C75879b;
import uz2.AbstractC76863d;
import vx3.C78546a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 Ü\u00012\u00020\u0001:\u0006Ý\u0001Þ\u0001ß\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u0003J'\u00100\u001a\u00020\u000f2\u0010\u0010-\u001a\f\u0012\u0004\u0012\u00020+0*j\u0002`,2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f02¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u0010\u0003J\r\u00107\u001a\u00020\u000f¢\u0006\u0004\b7\u0010\u0003J\u0015\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u0005¢\u0006\u0004\b9\u0010\u001cJ\u0015\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J7\u0010E\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010B\u001a\u00020A2\u000e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0CH\u0000¢\u0006\u0004\bE\u0010FJ\u001d\u0010K\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u0012¢\u0006\u0004\bM\u0010\u0014J\u0017\u0010P\u001a\u00020\u000f2\b\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\u000f¢\u0006\u0004\bR\u0010\u0003J\u0017\u0010U\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020SH\u0000¢\u0006\u0004\bU\u0010VJ)\u0010Y\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020W2\b\b\u0002\u0010X\u001a\u00020\u00052\u0006\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\bY\u0010ZJ'\u0010]\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020[2\u0006\u0010X\u001a\u00020\u00052\u0006\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\b]\u0010^J'\u0010`\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020_2\u0006\u0010X\u001a\u00020\u00052\u0006\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\b`\u0010aJ\u001f\u0010d\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\u0006\u0010c\u001a\u00020bH\u0000¢\u0006\u0004\bd\u0010eR,\u0010l\u001a\f\u0012\u0004\u0012\u00020+0*j\u0002`,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010s\u001a\u00020.8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR \u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020v0u0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR0\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020v0u0z8\u0000@\u0000X\u0080\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R2\u0010\u0088\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010\u0014\"\u0006\b\u0086\u0001\u0010\u0087\u0001R2\u0010\u008c\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u0089\u0001\u0010\u0084\u0001\u001a\u0005\b\u008a\u0001\u0010\u0014\"\u0006\b\u008b\u0001\u0010\u0087\u0001R2\u0010\u0090\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u008d\u0001\u0010\u0084\u0001\u001a\u0005\b\u008e\u0001\u0010\u0014\"\u0006\b\u008f\u0001\u0010\u0087\u0001R2\u0010\u0094\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010\u0084\u0001\u001a\u0005\b\u0092\u0001\u0010\u0014\"\u0006\b\u0093\u0001\u0010\u0087\u0001R2\u0010\u0098\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u0095\u0001\u0010\u0084\u0001\u001a\u0005\b\u0096\u0001\u0010\u0014\"\u0006\b\u0097\u0001\u0010\u0087\u0001R#\u0010\u009c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0t8\u0006¢\u0006\u000f\n\u0005\b\u0099\u0001\u0010x\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R2\u0010¡\u0001\u001a\u00020\r2\u0007\u0010\u0082\u0001\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u009d\u0001\u0010\u0084\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0005\b \u0001\u0010\u0011R(\u0010¦\u0001\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0005\b¤\u0001\u0010\u0014\"\u0006\b¥\u0001\u0010\u0087\u0001R*\u0010®\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R2\u0010²\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b¯\u0001\u0010\u0084\u0001\u001a\u0005\b°\u0001\u0010\u0014\"\u0006\b±\u0001\u0010\u0087\u0001R\u001c\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b³\u0001\u0010xR(\u0010¸\u0001\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bµ\u0001\u0010£\u0001\u001a\u0005\b¶\u0001\u0010\u0014\"\u0006\b·\u0001\u0010\u0087\u0001R)\u0010D\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0005\b½\u0001\u0010$R\u001d\u0010À\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¿\u0001\u0010xR!\u0010Ã\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010z8\u0006¢\u0006\u000e\n\u0005\bÁ\u0001\u0010|\u001a\u0005\bÂ\u0001\u0010~R\u001d\u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Ä\u00010t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÅ\u0001\u0010xR!\u0010É\u0001\u001a\t\u0012\u0005\u0012\u00030Ä\u00010z8\u0006¢\u0006\u000e\n\u0005\bÇ\u0001\u0010|\u001a\u0005\bÈ\u0001\u0010~R\u001d\u0010Ì\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bË\u0001\u0010xR!\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010z8\u0006¢\u0006\u000e\n\u0005\bÍ\u0001\u0010|\u001a\u0005\bÎ\u0001\u0010~R*\u0010×\u0001\u001a\u00030Ð\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u0013\u0010Ù\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010\u0014R\u0019\u0010Û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050z8F¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010~¨\u0006à\u0001"}, m122960d2 = {"Ljj1/b4;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lkc/z7;", "", "I3", "(Lkc/z7;)Ljava/lang/String;", "Lkc/l9$e;", "", "Lre/tu$c;", "T3", "(Lkc/l9$e;)Ljava/util/List;", "Ljj1/z0;", "state", "", "x4", "(Ljj1/z0;)V", "", "h4", "()Z", "f4", "g4", "i4", "d4", "b4", "newValue", "G4", "(Ljava/lang/String;)V", "Ltz2/o;", "experimentProvider", "z4", "(Ltz2/o;)V", "Lmd0/md;", "journeyInput", "E4", "(Lmd0/md;)V", "Lic/o;", "createLinkMutation", "x3", "(Lic/o;)V", "w3", "La03/e;", "Lic/l$c;", "Lcom/eg/shareduicomponents/affiliate/AffiliateAccountLinkMutation;", "affiliateAccountLinkMutation", "Lic/l;", "confirmLinkMutation", "Y3", "(La03/e;Lic/l;)V", "Lkotlin/Function0;", "onCoachMarkSeen", "U3", "(Lkotlin/jvm/functions/Function0;)V", "V3", "Z3", "value", "F4", "Lkc/l9;", "egdsTextInputField", "W3", "(Lkc/l9;)V", "Lmd0/u40;", "context", "tag", "Lmd0/s7;", "affiliateClientContext", "Lma/w0;", "affiliatesJourneyContextInput", "u3", "(Lmd0/u40;Ljava/lang/String;Lmd0/s7;Lma/w0;)V", "Ltz2/v;", "tracking", "Lic/n$b;", "createAffiliateTag", "X3", "(Ltz2/v;Lic/n$b;)V", "e4", "", "status", "j4", "(Ljava/lang/Object;)V", "p4", "Lic/m;", "createAffiliateVanityLinkMutation", "s3", "(Lic/m;)V", "Lic/o$b;", "pageName", "B4", "(Lic/o$b;Ljava/lang/String;Ltz2/v;)V", "Lkc/wr$a;", "onAction", "C4", "(Lkc/wr$a;Ljava/lang/String;Ltz2/v;)V", "Lkc/wr$b;", "D4", "(Lkc/wr$b;Ljava/lang/String;Ltz2/v;)V", "Lkc/ke;", "event", "A4", "(Ltz2/v;Lkc/ke;)V", "d", "La03/e;", "z3", "()La03/e;", "k4", "(La03/e;)V", "affiliateAccountLinkMutationViewModel", "e", "Lic/l;", "E3", "()Lic/l;", "m4", "(Lic/l;)V", "confirmAccountLinkMutation", "Law3/e0;", "Luz2/d;", "Lic/m$c;", PhoneLaunchActivity.TAG, "Law3/e0;", "_affiliateCreateVanityLinkMutation", "Law3/s0;", "g", "Law3/s0;", "A3", "()Law3/s0;", "setAffiliateCreateVanityLinkMutation$affiliate_productionRelease", "(Law3/s0;)V", "affiliateCreateVanityLinkMutation", "<set-?>", "h", "Ln0/i1;", "Q3", "v4", "(Z)V", "shouldShowToolboxCoachMark", "i", "O3", "t4", "shouldShowLinkCoachMark", "j", "P3", "u4", "shouldShowStatsCoachMark", "k", "R3", "w4", "shouldShowUploadVideoCoachMark", "l", "N3", "s4", "shouldShowAddCollectionCoachMark", "m", "J3", "()Law3/e0;", "handleAddCollectionVisibilty", "n", "S3", "()Ljj1/z0;", "y4", "toolboxState", "o", "Z", "H3", "o4", "createTagFormStatus", "Lsk1/c;", "p", "Lsk1/c;", "L3", "()Lsk1/c;", "q4", "(Lsk1/c;)V", "lodgingLinkSheetSuccessModelData", "q", "D3", "l4", "coachMarkConvertionClicked", "r", "_hotelID", "s", "c4", "r4", "isPhotoDownloadable", "t", "Lmd0/md;", "C3", "()Lmd0/md;", "setAffiliatesJourneyContextInput", "Ljj1/b4$b;", "u", "_mutationResult", Defaults.ABLY_VERSION_PARAM, "M3", "mutationResult", "Ljj1/b4$a;", "w", "_confirmAccountLinkMutationResult", "x", "F3", "confirmAccountLinkMutationResult", "Lsk1/a;", "y", "_affiliateTagResult", "z", "B3", "affiliateResult", "Lsk1/b;", "A", "Lsk1/b;", "G3", "()Lsk1/b;", "n4", "(Lsk1/b;)V", "createLinkQueryParametersModel", "a4", "isAffiliateOptionsCollapsed", "K3", "hotelID", "B", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.b4 */
/* loaded from: classes18.dex */
public final class C36723b4 extends AbstractC4086d1 {

    /* renamed from: C */
    public static final int f141033C = 8;

    /* renamed from: D */
    public static boolean f141034D;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public CreateLinkQueryParametersModel createLinkQueryParametersModel;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> affiliateAccountLinkMutationViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    public ConfirmAffiliateAccountLinkMutation confirmAccountLinkMutation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<CreateAffiliateCustomLinkMutation.Data>> _affiliateCreateVanityLinkMutation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<? extends AbstractC76863d<CreateAffiliateCustomLinkMutation.Data>> affiliateCreateVanityLinkMutation;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shouldShowToolboxCoachMark;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shouldShowLinkCoachMark;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shouldShowStatsCoachMark;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shouldShowUploadVideoCoachMark;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shouldShowAddCollectionCoachMark;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Object> handleAddCollectionVisibilty;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 toolboxState;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean createTagFormStatus;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModelData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 coachMarkConvertionClicked;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _hotelID;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isPhotoDownloadable;

    /* renamed from: t, reason: from kotlin metadata */
    public AffiliatesJourneyContextInput affiliatesJourneyContextInput;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliateLinkMutationState> _mutationResult;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliateLinkMutationState> mutationResult;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliateAccountLinkMutationState> _confirmAccountLinkMutationResult;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliateAccountLinkMutationState> confirmAccountLinkMutationResult;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliateTagModel> _affiliateTagResult;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliateTagModel> affiliateResult;

    /* compiled from: AffiliateViewModel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljj1/b4$a;", "", "Luz2/d;", "Lic/l$c;", "confirmAccountLinkMutationResult", "<init>", "(Luz2/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/d;", "()Luz2/d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.b4$a, reason: from toString */
    public static final /* data */ class AffiliateAccountLinkMutationState {

        /* renamed from: b */
        public static final int f141059b = AbstractC76863d.f311893d;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<ConfirmAffiliateAccountLinkMutation.Data> confirmAccountLinkMutationResult;

        /* JADX WARN: Multi-variable type inference failed */
        public AffiliateAccountLinkMutationState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC76863d<ConfirmAffiliateAccountLinkMutation.Data> m109814a() {
            return this.confirmAccountLinkMutationResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliateAccountLinkMutationState) && Intrinsics.m123810e(this.confirmAccountLinkMutationResult, ((AffiliateAccountLinkMutationState) other).confirmAccountLinkMutationResult);
        }

        public int hashCode() {
            return this.confirmAccountLinkMutationResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliateAccountLinkMutationState(confirmAccountLinkMutationResult=" + this.confirmAccountLinkMutationResult + ")";
        }

        public AffiliateAccountLinkMutationState(@NotNull AbstractC76863d<ConfirmAffiliateAccountLinkMutation.Data> confirmAccountLinkMutationResult) {
            Intrinsics.checkNotNullParameter(confirmAccountLinkMutationResult, "confirmAccountLinkMutationResult");
            this.confirmAccountLinkMutationResult = confirmAccountLinkMutationResult;
        }

        public /* synthetic */ AffiliateAccountLinkMutationState(AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: AffiliateViewModel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljj1/b4$b;", "", "Luz2/d;", "Lic/o$c;", "mutationResult", "<init>", "(Luz2/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/d;", "()Luz2/d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.b4$b, reason: from toString */
    public static final /* data */ class AffiliateLinkMutationState {

        /* renamed from: b */
        public static final int f141061b = AbstractC76863d.f311893d;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<CreateLinkMutation.Data> mutationResult;

        /* JADX WARN: Multi-variable type inference failed */
        public AffiliateLinkMutationState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC76863d<CreateLinkMutation.Data> m109815a() {
            return this.mutationResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliateLinkMutationState) && Intrinsics.m123810e(this.mutationResult, ((AffiliateLinkMutationState) other).mutationResult);
        }

        public int hashCode() {
            return this.mutationResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliateLinkMutationState(mutationResult=" + this.mutationResult + ")";
        }

        public AffiliateLinkMutationState(@NotNull AbstractC76863d<CreateLinkMutation.Data> mutationResult) {
            Intrinsics.checkNotNullParameter(mutationResult, "mutationResult");
            this.mutationResult = mutationResult;
        }

        public /* synthetic */ AffiliateLinkMutationState(AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: AffiliateViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateViewModel$fetchConfirmAccountMutationData$1", m123675f = "AffiliateViewModel.kt", m123676l = {159}, m123677m = "invokeSuspend")
    /* renamed from: jj1.b4$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141063d;

        /* compiled from: AffiliateViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jj1.b4$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C36723b4 f141065d;

            public a(C36723b4 c36723b4) {
                this.f141065d = c36723b4;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ConfirmAffiliateAccountLinkMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f141065d._confirmAccountLinkMutationResult.setValue(new AffiliateAccountLinkMutationState(abstractC76863d));
                }
                return Unit.f159932a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C36723b4.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f141063d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0078e.a.m222a(C36723b4.this.m109812z3(), C36723b4.this.m109759E3(), null, 2, null);
                InterfaceC5605i0 state = C36723b4.this.m109812z3().getState();
                a aVar = new a(C36723b4.this);
                this.f141063d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateViewModel$initiateStatsCheckQuery$1", m123675f = "AffiliateViewModel.kt", m123676l = {230}, m123677m = "invokeSuspend")
    /* renamed from: jj1.b4$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141066d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AffiliatesStateCheckQuery.Data> f141067e;

        /* compiled from: AffiliateViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jj1.b4$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public static final a<T> f141068d = new a<>();

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AffiliatesStateCheckQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    C36771f4.f141304a.m110176g().setValue(new AffiliatesStateCheckResulDataResponse(((AffiliatesStateCheckQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getAffiliatesStateCheck()));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC0087n<AffiliatesStateCheckQuery.Data> interfaceC0087n, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f141067e = interfaceC0087n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f141067e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f141066d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 state = this.f141067e.getState();
                InterfaceC5606j interfaceC5606j = a.f141068d;
                this.f141066d = 1;
                if (state.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36723b4() {
        AbstractC76863d abstractC76863d = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        InterfaceC5597e0<AbstractC76863d<CreateAffiliateCustomLinkMutation.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._affiliateCreateVanityLinkMutation = interfaceC5597e0M25784a;
        this.affiliateCreateVanityLinkMutation = interfaceC5597e0M25784a;
        Boolean bool = Boolean.TRUE;
        this.shouldShowToolboxCoachMark = C53513x2.m167685f(bool, null, 2, null);
        this.shouldShowLinkCoachMark = C53513x2.m167685f(bool, null, 2, null);
        Boolean bool2 = Boolean.FALSE;
        this.shouldShowStatsCoachMark = C53513x2.m167685f(bool2, null, 2, null);
        this.shouldShowUploadVideoCoachMark = C53513x2.m167685f(bool2, null, 2, null);
        this.shouldShowAddCollectionCoachMark = C53513x2.m167685f(bool2, null, 2, null);
        this.handleAddCollectionVisibilty = C5629u0.m25784a(null);
        this.toolboxState = C53513x2.m167685f(m109774Q3() ? EnumC36992z0.f141961d : EnumC36992z0.f141967j, null, 2, null);
        this.lodgingLinkSheetSuccessModelData = new LodgingLinkSheetSuccessModel(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        this.coachMarkConvertionClicked = C53513x2.m167685f(bool2, null, 2, null);
        this._hotelID = C5629u0.m25784a("null");
        int i14 = 1;
        InterfaceC5597e0<AffiliateLinkMutationState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new AffiliateLinkMutationState(abstractC76863d, i14, objArr3 == true ? 1 : 0));
        this._mutationResult = interfaceC5597e0M25784a2;
        this.mutationResult = interfaceC5597e0M25784a2;
        InterfaceC5597e0<AffiliateAccountLinkMutationState> interfaceC5597e0M25784a3 = C5629u0.m25784a(new AffiliateAccountLinkMutationState(objArr2 == true ? 1 : 0, i14, objArr == true ? 1 : 0));
        this._confirmAccountLinkMutationResult = interfaceC5597e0M25784a3;
        this.confirmAccountLinkMutationResult = interfaceC5597e0M25784a3;
        InterfaceC5597e0<AffiliateTagModel> interfaceC5597e0M25784a4 = C5629u0.m25784a(new AffiliateTagModel(false, null, null, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, SuggestionResultType.REGION, 0 == true ? 1 : 0));
        this._affiliateTagResult = interfaceC5597e0M25784a4;
        this.affiliateResult = interfaceC5597e0M25784a4;
        this.createLinkQueryParametersModel = new CreateLinkQueryParametersModel(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7, null);
    }

    /* renamed from: b4 */
    private final boolean m109743b4() {
        return m109776S3() == EnumC36992z0.f141966i;
    }

    /* renamed from: t3 */
    public static final Unit m109748t3(C36723b4 c36723b4, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c36723b4._affiliateCreateVanityLinkMutation.setValue(it);
        } else if (!(it instanceof AbstractC76863d.Error) && (it instanceof AbstractC76863d.Loading)) {
            c36723b4._affiliateCreateVanityLinkMutation.setValue(it);
        }
        return Unit.f159932a;
    }

    /* renamed from: v3 */
    public static final Unit m109749v3(C36723b4 c36723b4, AbstractC76863d response) {
        AffiliateTagModel value;
        AffiliateTagModel value2;
        AffiliateTagModel value3;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof AbstractC76863d.Loading) {
            InterfaceC5597e0<AffiliateTagModel> interfaceC5597e0 = c36723b4._affiliateTagResult;
            do {
                value3 = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value3, AffiliateTagModel.m215885b(value3, false, null, null, null, true, null, false, null, 239, null)));
        } else if (response instanceof AbstractC76863d.Error) {
            InterfaceC5597e0<AffiliateTagModel> interfaceC5597e02 = c36723b4._affiliateTagResult;
            do {
                value2 = interfaceC5597e02.getValue();
            } while (!interfaceC5597e02.compareAndSet(value2, AffiliateTagModel.m215885b(value2, false, null, null, null, false, null, true, null, 175, null)));
        } else {
            if (!(response instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            CreateAffiliateTagMutation.Data cVar = (CreateAffiliateTagMutation.Data) ((AbstractC76863d.Success) response).mo240752a();
            InterfaceC5597e0<AffiliateTagModel> interfaceC5597e03 = c36723b4._affiliateTagResult;
            do {
                value = interfaceC5597e03.getValue();
            } while (!interfaceC5597e03.compareAndSet(value, AffiliateTagModel.m215885b(value, false, cVar.getCreateAffiliateTag(), null, null, false, null, false, null, 173, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: y3 */
    public static final Unit m109750y3(C36723b4 c36723b4, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof AbstractC76863d.Success) || (it instanceof AbstractC76863d.Error) || (it instanceof AbstractC76863d.Loading)) {
            c36723b4._mutationResult.setValue(new AffiliateLinkMutationState(it));
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5625s0<AbstractC76863d<CreateAffiliateCustomLinkMutation.Data>> m109751A3() {
        return this.affiliateCreateVanityLinkMutation;
    }

    /* renamed from: A4 */
    public final void m109752A4(@NotNull InterfaceC74590v tracking, @NotNull AffiliatesImpressionAnalyticEvent event) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(event, "event");
        C75879b.m237802g1(tracking, event, "Account Linking Panel");
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5625s0<AffiliateTagModel> m109753B3() {
        return this.affiliateResult;
    }

    /* renamed from: B4 */
    public final void m109754B4(@NotNull CreateLinkMutation.CreateAffiliateLink createLinkMutation, @NotNull String pageName, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(createLinkMutation, "createLinkMutation");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (createLinkMutation.getLinkSheetFailureContentFragment() != null) {
            C75879b.m237814j1(tracking, createLinkMutation.getLinkSheetFailureContentFragment().getCloseAction().getAffiliatesCloseAction(), pageName);
        } else if (createLinkMutation.getLodgingLinkSheetContentFragment() != null) {
            C75879b.m237814j1(tracking, createLinkMutation.getLodgingLinkSheetContentFragment().getCloseAction().getAffiliatesCloseAction(), pageName);
        }
    }

    /* renamed from: C3, reason: from getter */
    public final AffiliatesJourneyContextInput getAffiliatesJourneyContextInput() {
        return this.affiliatesJourneyContextInput;
    }

    /* renamed from: C4 */
    public final void m109756C4(@NotNull AffiliatesSwitch.OffAction onAction, @NotNull String pageName, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        AffiliatesShowDescriptiveLinkFormAction affiliatesShowDescriptiveLinkFormAction = onAction.getAffiliatesShowDescriptiveLinkFormAction();
        if (affiliatesShowDescriptiveLinkFormAction != null) {
            C75879b.m237795e2(tracking, affiliatesShowDescriptiveLinkFormAction, pageName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D3 */
    public final boolean m109757D3() {
        return ((Boolean) this.coachMarkConvertionClicked.getValue()).booleanValue();
    }

    /* renamed from: D4 */
    public final void m109758D4(@NotNull AffiliatesSwitch.OnAction onAction, @NotNull String pageName, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (onAction.getAffiliatesShowCreateTagFormAction() != null) {
            C75879b.m237799f2(tracking, onAction.getAffiliatesShowCreateTagFormAction(), pageName);
        } else if (onAction.getAffiliatesShowVanityLinkFormAction() != null) {
            C75879b.m237803g2(tracking, onAction.getAffiliatesShowVanityLinkFormAction(), pageName);
        }
    }

    @NotNull
    /* renamed from: E3 */
    public final ConfirmAffiliateAccountLinkMutation m109759E3() {
        ConfirmAffiliateAccountLinkMutation c34016l = this.confirmAccountLinkMutation;
        if (c34016l != null) {
            return c34016l;
        }
        Intrinsics.m123828w("confirmAccountLinkMutation");
        return null;
    }

    /* renamed from: E4 */
    public final void m109760E4(@NotNull AffiliatesJourneyContextInput journeyInput) {
        Intrinsics.checkNotNullParameter(journeyInput, "journeyInput");
        this.affiliatesJourneyContextInput = journeyInput;
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC5625s0<AffiliateAccountLinkMutationState> m109761F3() {
        return this.confirmAccountLinkMutationResult;
    }

    /* renamed from: F4 */
    public final void m109762F4(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC5597e0<AffiliateTagModel> interfaceC5597e0 = this._affiliateTagResult;
        while (true) {
            AffiliateTagModel value2 = interfaceC5597e0.getValue();
            String str = value;
            if (interfaceC5597e0.compareAndSet(value2, AffiliateTagModel.m215885b(value2, false, null, str, null, false, value, false, null, PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE, null))) {
                return;
            } else {
                value = str;
            }
        }
    }

    @NotNull
    /* renamed from: G3, reason: from getter */
    public final CreateLinkQueryParametersModel getCreateLinkQueryParametersModel() {
        return this.createLinkQueryParametersModel;
    }

    /* renamed from: G4 */
    public final void m109764G4(@NotNull String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this._hotelID.setValue(newValue);
    }

    /* renamed from: H3, reason: from getter */
    public final boolean getCreateTagFormStatus() {
        return this.createTagFormStatus;
    }

    /* renamed from: I3 */
    public final String m109766I3(AffiliatesCreateAffiliateTagFailureResponse affiliatesCreateAffiliateTagFailureResponse) {
        AffiliatesFieldError affiliatesFieldError;
        AffiliatesFieldError.ErrorMessage errorMessage;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliatesCreateAffiliateTagFailureResponse.FieldError fieldError = (AffiliatesCreateAffiliateTagFailureResponse.FieldError) CollectionsKt.firstOrNull(affiliatesCreateAffiliateTagFailureResponse.m120282a());
        if (fieldError == null || (affiliatesFieldError = fieldError.getAffiliatesFieldError()) == null || (errorMessage = affiliatesFieldError.getErrorMessage()) == null || (affiliatesSpannableText = errorMessage.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.firstOrNull(listM119443b)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) {
            return null;
        }
        return affiliatesText.getText();
    }

    @NotNull
    /* renamed from: J3 */
    public final InterfaceC5597e0<Object> m109767J3() {
        return this.handleAddCollectionVisibilty;
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC5625s0<String> m109768K3() {
        return this._hotelID;
    }

    @NotNull
    /* renamed from: L3, reason: from getter */
    public final LodgingLinkSheetSuccessModel getLodgingLinkSheetSuccessModelData() {
        return this.lodgingLinkSheetSuccessModelData;
    }

    @NotNull
    /* renamed from: M3 */
    public final InterfaceC5625s0<AffiliateLinkMutationState> m109770M3() {
        return this.mutationResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N3 */
    public final boolean m109771N3() {
        return ((Boolean) this.shouldShowAddCollectionCoachMark.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O3 */
    public final boolean m109772O3() {
        return ((Boolean) this.shouldShowLinkCoachMark.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P3 */
    public final boolean m109773P3() {
        return ((Boolean) this.shouldShowStatsCoachMark.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q3 */
    public final boolean m109774Q3() {
        return ((Boolean) this.shouldShowToolboxCoachMark.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R3 */
    public final boolean m109775R3() {
        return ((Boolean) this.shouldShowUploadVideoCoachMark.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: S3 */
    public final EnumC36992z0 m109776S3() {
        return (EnumC36992z0) this.toolboxState.getValue();
    }

    /* renamed from: T3 */
    public final List<EgdsTextInputField.Validation> m109777T3(AffiliatesCreateTagForm.TagHandle eVar) {
        return eVar.getAffiliatesTextInputField().getHandle().getEgdsTextInputField().m203100k();
    }

    /* renamed from: U3 */
    public final void m109778U3(@NotNull Function0<Unit> onCoachMarkSeen) {
        Intrinsics.checkNotNullParameter(onCoachMarkSeen, "onCoachMarkSeen");
        EnumC36992z0 enumC36992z0 = EnumC36992z0.f141966i;
        if (m109790h4() && m109772O3()) {
            enumC36992z0 = EnumC36992z0.f141962e;
        } else if (m109788f4()) {
            if (m109771N3()) {
                enumC36992z0 = EnumC36992z0.f141965h;
            } else if (m109773P3()) {
                enumC36992z0 = EnumC36992z0.f141963f;
            }
        } else if (m109786d4() && m109775R3()) {
            enumC36992z0 = EnumC36992z0.f141964g;
        } else if (m109791i4() && m109773P3()) {
            enumC36992z0 = EnumC36992z0.f141963f;
        }
        m109794l4(true);
        onCoachMarkSeen.invoke();
        m109810x4(enumC36992z0);
    }

    /* renamed from: V3 */
    public final void m109779V3() {
        EnumC36992z0 enumC36992z0;
        if (m109784a4()) {
            f141034D = true;
            enumC36992z0 = m109772O3() ? EnumC36992z0.f141962e : (m109788f4() && m109773P3()) ? EnumC36992z0.f141963f : EnumC36992z0.f141966i;
        } else {
            f141034D = false;
            enumC36992z0 = EnumC36992z0.f141967j;
        }
        m109810x4(enumC36992z0);
    }

    /* renamed from: W3 */
    public final void m109780W3(@NotNull AffiliatesCreateTagForm egdsTextInputField) {
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(egdsTextInputField, "egdsTextInputField");
        List<EgdsTextInputField.Validation> listM109777T3 = m109777T3(egdsTextInputField.getTagHandle());
        if (listM109777T3 != null) {
            ListIterator<EgdsTextInputField.Validation> listIterator = listM109777T3.listIterator(listM109777T3.size());
            if (listIterator.hasPrevious()) {
                EgdsTextInputField.Validation validationPrevious = listIterator.previous();
                EgdsTextInputField.Validation validation = validationPrevious;
                EgdsRegexInputValidation egdsRegexInputValidation = validation.getEgdsRegexInputValidation();
                strValueOf2 = String.valueOf(egdsRegexInputValidation != null ? egdsRegexInputValidation.getPattern() : null);
                EgdsRegexInputValidation egdsRegexInputValidation2 = validation.getEgdsRegexInputValidation();
                strValueOf = String.valueOf(egdsRegexInputValidation2 != null ? egdsRegexInputValidation2.getErrorMessage() : null);
                obj = validationPrevious;
            } else {
                strValueOf = "";
                strValueOf2 = strValueOf;
            }
        } else {
            strValueOf = "";
            strValueOf2 = strValueOf;
        }
        try {
            Pattern patternCompile = Pattern.compile(strValueOf2);
            Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(this._affiliateTagResult.getValue().getTagInput());
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            if (matcher.matches()) {
                this._affiliateTagResult.getValue().m215894j("");
            } else {
                this._affiliateTagResult.getValue().m215894j(strValueOf);
            }
        } catch (Exception e14) {
            String message = e14.getMessage();
            if (message != null) {
                C78546a.INSTANCE.m246645k("error").mo246638c(message, new Object[0]);
            }
        }
    }

    /* renamed from: X3 */
    public final void m109781X3(@NotNull InterfaceC74590v tracking, @NotNull CreateAffiliateTagMutation.CreateAffiliateTag createAffiliateTag) {
        AffiliateTagModel value;
        AffiliateTagModel affiliateTagModel;
        AffiliatesCreateAffiliateTagSuccessResponse.CustomLinkForm customLinkForm;
        AffiliateTagModel value2;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(createAffiliateTag, "createAffiliateTag");
        if (createAffiliateTag.getAffiliatesCreateAffiliateTagFailureResponse() != null) {
            String strM109766I3 = m109766I3(createAffiliateTag.getAffiliatesCreateAffiliateTagFailureResponse());
            if (strM109766I3 != null) {
                InterfaceC5597e0<AffiliateTagModel> interfaceC5597e0 = this._affiliateTagResult;
                do {
                    value2 = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value2, AffiliateTagModel.m215885b(value2, false, null, null, strM109766I3, false, null, false, null, 247, null)));
            }
            Iterator<T> it = createAffiliateTag.getAffiliatesCreateAffiliateTagFailureResponse().m120283b().iterator();
            while (it.hasNext()) {
                C75879b.m237826m1(tracking, ((AffiliatesCreateAffiliateTagFailureResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Create Link Panel");
            }
            return;
        }
        if (createAffiliateTag.getAffiliatesCreateAffiliateTagSuccessResponse() != null) {
            this.createTagFormStatus = true;
            InterfaceC5597e0<AffiliateTagModel> interfaceC5597e02 = this._affiliateTagResult;
            do {
                value = interfaceC5597e02.getValue();
                affiliateTagModel = value;
                customLinkForm = createAffiliateTag.getAffiliatesCreateAffiliateTagSuccessResponse().getCustomLinkForm();
            } while (!interfaceC5597e02.compareAndSet(value, AffiliateTagModel.m215885b(affiliateTagModel, true, null, null, "", false, null, false, customLinkForm != null ? customLinkForm.getAffiliatesCustomLinkForm() : null, 118, null)));
            Iterator<T> it4 = createAffiliateTag.getAffiliatesCreateAffiliateTagSuccessResponse().m117326b().iterator();
            while (it4.hasNext()) {
                C75879b.m237830n1(tracking, ((AffiliatesCreateAffiliateTagSuccessResponse.ImpressionAnalytic) it4.next()).getAffiliatesImpressionAnalyticEvent(), "Create Link Panel");
            }
        }
    }

    /* renamed from: Y3 */
    public final void m109782Y3(@NotNull InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> affiliateAccountLinkMutation, @NotNull ConfirmAffiliateAccountLinkMutation confirmLinkMutation) {
        Intrinsics.checkNotNullParameter(affiliateAccountLinkMutation, "affiliateAccountLinkMutation");
        Intrinsics.checkNotNullParameter(confirmLinkMutation, "confirmLinkMutation");
        m109793k4(affiliateAccountLinkMutation);
        m109795m4(confirmLinkMutation);
    }

    /* renamed from: Z3 */
    public final void m109783Z3() {
        InterfaceC0087n interfaceC0087nM209688m = C66892f0.m209688m(null, false, false, 7, null);
        C36771f4 c36771f4 = C36771f4.f141304a;
        InterfaceC0087n.a.m243a(interfaceC0087nM209688m, new AffiliatesStateCheckQuery(c36771f4.m110177h(), c36771f4.m110173d()), null, null, false, 14, null);
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new e(interfaceC0087nM209688m, null), 2, null);
    }

    /* renamed from: a4 */
    public final boolean m109784a4() {
        return m109776S3() == EnumC36992z0.f141961d || m109776S3() == EnumC36992z0.f141967j;
    }

    /* renamed from: c4, reason: from getter */
    public final boolean getIsPhotoDownloadable() {
        return this.isPhotoDownloadable;
    }

    /* renamed from: d4 */
    public final boolean m109786d4() {
        return m109776S3() == EnumC36992z0.f141965h;
    }

    /* renamed from: e4 */
    public final boolean m109787e4() {
        return m109788f4() || m109789g4() || m109743b4() || m109786d4() || m109791i4();
    }

    /* renamed from: f4 */
    public final boolean m109788f4() {
        return m109776S3() == EnumC36992z0.f141962e;
    }

    /* renamed from: g4 */
    public final boolean m109789g4() {
        return m109776S3() == EnumC36992z0.f141963f;
    }

    /* renamed from: h4 */
    public final boolean m109790h4() {
        return m109776S3() == EnumC36992z0.f141961d;
    }

    /* renamed from: i4 */
    public final boolean m109791i4() {
        return m109776S3() == EnumC36992z0.f141964g;
    }

    /* renamed from: j4 */
    public final void m109792j4(Object status) {
        this.handleAddCollectionVisibilty.setValue(status);
    }

    /* renamed from: k4 */
    public final void m109793k4(@NotNull InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> interfaceC0078e) {
        Intrinsics.checkNotNullParameter(interfaceC0078e, "<set-?>");
        this.affiliateAccountLinkMutationViewModel = interfaceC0078e;
    }

    /* renamed from: l4 */
    public final void m109794l4(boolean z14) {
        this.coachMarkConvertionClicked.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m4 */
    public final void m109795m4(@NotNull ConfirmAffiliateAccountLinkMutation c34016l) {
        Intrinsics.checkNotNullParameter(c34016l, "<set-?>");
        this.confirmAccountLinkMutation = c34016l;
    }

    /* renamed from: n4 */
    public final void m109796n4(@NotNull CreateLinkQueryParametersModel c69020b) {
        Intrinsics.checkNotNullParameter(c69020b, "<set-?>");
        this.createLinkQueryParametersModel = c69020b;
    }

    /* renamed from: o4 */
    public final void m109797o4(boolean z14) {
        this.createTagFormStatus = z14;
    }

    /* renamed from: p4 */
    public final void m109798p4() {
        m109811y4(EnumC36992z0.f141966i);
    }

    /* renamed from: q4 */
    public final void m109799q4(@NotNull LodgingLinkSheetSuccessModel c69021c) {
        Intrinsics.checkNotNullParameter(c69021c, "<set-?>");
        this.lodgingLinkSheetSuccessModelData = c69021c;
    }

    /* renamed from: r4 */
    public final void m109800r4(boolean z14) {
        this.isPhotoDownloadable = z14;
    }

    /* renamed from: s3 */
    public final void m109801s3(@NotNull CreateAffiliateCustomLinkMutation createAffiliateVanityLinkMutation) {
        Intrinsics.checkNotNullParameter(createAffiliateVanityLinkMutation, "createAffiliateVanityLinkMutation");
        C0083j.m233s3(C66892f0.m209686k(), createAffiliateVanityLinkMutation, null, new Function1() { // from class: jj1.y3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C36723b4.m109748t3(this.f141933d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: s4 */
    public final void m109802s4(boolean z14) {
        this.shouldShowAddCollectionCoachMark.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t4 */
    public final void m109803t4(boolean z14) {
        this.shouldShowLinkCoachMark.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u3 */
    public final void m109804u3(@NotNull ContextInput context, @NotNull String tag, @NotNull AffiliatesClientContextInput affiliateClientContext, @NotNull AbstractC46506w0<AffiliatesJourneyContextInput> affiliatesJourneyContextInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(affiliateClientContext, "affiliateClientContext");
        Intrinsics.checkNotNullParameter(affiliatesJourneyContextInput, "affiliatesJourneyContextInput");
        C0083j c0083jM209686k = C66892f0.m209686k();
        AffiliatesCreateAffiliateTagRequestInput affiliatesCreateAffiliateTagRequestInput = new AffiliatesCreateAffiliateTagRequestInput(affiliatesJourneyContextInput, tag);
        C36771f4 c36771f4 = C36771f4.f141304a;
        c36771f4.m110180k(affiliateClientContext);
        C0083j.m233s3(c0083jM209686k, new CreateAffiliateTagMutation(context, c36771f4.m110173d(), affiliatesCreateAffiliateTagRequestInput), null, new Function1() { // from class: jj1.z3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C36723b4.m109749v3(this.f141971d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: u4 */
    public final void m109805u4(boolean z14) {
        this.shouldShowStatsCoachMark.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v4 */
    public final void m109806v4(boolean z14) {
        this.shouldShowToolboxCoachMark.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w3 */
    public final void m109807w3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(null), 3, null);
    }

    /* renamed from: w4 */
    public final void m109808w4(boolean z14) {
        this.shouldShowUploadVideoCoachMark.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x3 */
    public final void m109809x3(@NotNull CreateLinkMutation createLinkMutation) {
        Intrinsics.checkNotNullParameter(createLinkMutation, "createLinkMutation");
        C0083j.m233s3(C66892f0.m209686k(), createLinkMutation, null, new Function1() { // from class: jj1.a4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C36723b4.m109750y3(this.f140984d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: x4 */
    public final void m109810x4(EnumC36992z0 state) {
        m109811y4(state);
    }

    /* renamed from: y4 */
    public final void m109811y4(@NotNull EnumC36992z0 enumC36992z0) {
        Intrinsics.checkNotNullParameter(enumC36992z0, "<set-?>");
        this.toolboxState.setValue(enumC36992z0);
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> m109812z3() {
        InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> interfaceC0078e = this.affiliateAccountLinkMutationViewModel;
        if (interfaceC0078e != null) {
            return interfaceC0078e;
        }
        Intrinsics.m123828w("affiliateAccountLinkMutationViewModel");
        return null;
    }

    /* renamed from: z4 */
    public final void m109813z4(@NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        m109811y4(C36721b2.m109737c(experimentProvider) ? f141034D ? EnumC36992z0.f141966i : m109774Q3() ? EnumC36992z0.f141961d : EnumC36992z0.f141967j : m109774Q3() ? EnumC36992z0.f141961d : EnumC36992z0.f141967j);
        m109805u4(C36721b2.m109736b(experimentProvider));
        m109808w4(C36721b2.m109739e(experimentProvider));
        m109802s4(C36721b2.m109738d(experimentProvider));
    }
}
