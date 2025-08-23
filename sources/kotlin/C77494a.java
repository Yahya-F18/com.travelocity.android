package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.checkout.C18375R;
import com.expediagroup.egds.components.core.composables.C18437j0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C75363j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p166d2.C21158j0;
import p166d2.C21187y;
import p166d2.InterfaceC21142b1;
import p166d2.TextFieldValue;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;
import sb3.EnumC68191p;
import sb3.IconData;
import w93.C79031f;
import w93.C79034i;
import wa3.C79048f;
import yc3.AbstractC85217a;
import yc3.AbstractC85220d;

/* compiled from: EGDSTeamInputPositiveValidation.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a«\u0002\u0010%\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a·\u0002\u0010(\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a±\u0002\u0010,\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001f0#H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a\u0091\u0002\u00100\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\u0091\u0002\u00102\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020*2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001f0#2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u0085\u0002\u00108\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a\u0085\u0002\u0010:\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u00106\u001a\u00020*2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001f0#2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001aÿ\u0001\u0010A\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00002\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<2\u0006\u0010\u0007\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u001c2O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\u0006\u0010\u0010\u001a\u00020\rH\u0003ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u001aÿ\u0001\u0010C\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00106\u001a\u00020*2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<2\u0006\u0010\u0007\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u001c2O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001f0#2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\u0006\u0010\u0010\u001a\u00020\rH\u0003ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a/\u0010E\u001a\u00020\r2\u0006\u00104\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\bE\u0010F\u001a\u000f\u0010G\u001a\u00020\u001fH\u0003¢\u0006\u0004\bG\u0010H\u001a#\u0010M\u001a\u00020\u0002*\u00020I2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020JH\u0003¢\u0006\u0004\bM\u0010N\u001a+\u0010P\u001a\u00020\u0002*\u00020I2\u0006\u00107\u001a\u00020\r2\u0006\u0010O\u001a\u00020J2\u0006\u0010L\u001a\u00020JH\u0003¢\u0006\u0004\bP\u0010Q\u001a;\u0010R\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\bR\u0010S\u001ag\u0010U\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010T\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\bU\u0010V\u001ag\u0010W\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010T\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020*2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001f0#2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\bW\u0010X\u001aK\u0010[\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010Y\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001f0#2\b\u0010Z\u001a\u0004\u0018\u00010\n2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<H\u0002¢\u0006\u0004\b[\u0010\\\u001aU\u0010`\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020\u00182\b\u0010^\u001a\u0004\u0018\u00010\u00002\u000e\u0010_\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u00106\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010=\u001a\u00020\rH\u0003¢\u0006\u0004\b`\u0010a\u001a9\u0010c\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010_\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010]\u001a\u00020\u00182\b\u0010b\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bc\u0010d\u001a!\u0010f\u001a\u00020\u001f2\b\u0010e\u001a\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u0018H\u0003¢\u0006\u0004\bf\u0010g\u001a\u0081\u0001\u0010j\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\b\u0010h\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\b\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00002\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001f0!H\u0003¢\u0006\u0004\bj\u0010k\u001a\u0019\u0010l\u001a\u00020\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bl\u0010m\u001aY\u0010o\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00002\u0006\u00104\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u00107\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010n\u001a\u00020\rH\u0003¢\u0006\u0004\bo\u0010p\u001a3\u0010s\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\r2\b\u0010q\u001a\u0004\u0018\u00010\n2\u0006\u0010r\u001a\u00020\rH\u0002¢\u0006\u0004\bs\u0010t\u001aK\u0010u\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\b\u0010T\u001a\u0004\u0018\u00010\n2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<H\u0003¢\u0006\u0004\bu\u0010v\u001aI\u0010x\u001a\u00020\u0002*\u00020I2\u0006\u0010L\u001a\u00020J2\u0006\u0010w\u001a\u00020J2\u0006\u00104\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00002\b\b\u0002\u00107\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bx\u0010y\u001a'\u0010z\u001a\u00020\r2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\bz\u0010{\u001a\u0017\u0010}\u001a\u00020|2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b}\u0010~\u001a,\u0010\u0080\u0001\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u007f\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0083\u0001²\u0006\f\u00104\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0082\u0001\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/p;", "textInputType", "inputValue", "placeholder", "errorMessage", "instructions", "Lsb3/s;", "leadingIcon", "trailingIcon", "", "enabled", "required", "readOnly", "Ld2/r;", "imeAction", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Ld2/b1;", "visualTransformation", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "textLength", "Ll2/h;", "textLayoutResultWidth", "textContainerWidth", "", "onTextOverflow", "Lkotlin/Function0;", "onClick", "Lkotlin/Function1;", "onValueChange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "onClickLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Ld2/q0;", "textFieldValue", "b", "(Ljava/lang/String;Ld2/q0;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "La0/l;", "source", "u", "(Ljava/lang/String;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "t", "(Ljava/lang/String;Lsb3/p;Ld2/q0;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "focused", "error", "textValue", "fakeInput", "k", "(Ljava/lang/String;Lsb3/p;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLsb3/s;Lsb3/s;ZZLa0/l;ZLjava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "j", "(Ljava/lang/String;Lsb3/p;ZLjava/lang/String;Ljava/lang/String;Ld2/q0;Lkotlin/jvm/functions/Function1;ZLsb3/s;Lsb3/s;ZZLa0/l;ZLjava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Ln0/i1;", "passwordHidden", "textInputTextLength", "textInputTextWidth", "innerTextField", "g", "(Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ln0/i1;Ljava/lang/String;Lsb3/s;Lsb3/s;Ljava/lang/String;ZZZIFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;III)V", PhoneLaunchActivity.TAG, "(Lsb3/p;Ljava/lang/String;Ld2/q0;Ln0/i1;Ljava/lang/String;Lsb3/s;Lsb3/s;Ljava/lang/String;ZZZIFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;III)V", "j0", "(ZLjava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)Z", "e", "(Landroidx/compose/runtime/a;I)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "valueRef", "labelRef", "b0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "placeholderRef", "i0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "c0", "(Lsb3/s;ZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "trailingIconData", "e0", "(Lsb3/s;Lsb3/p;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "d0", "(Lsb3/s;Lsb3/p;Ld2/q0;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "inputType", "iconData", "h0", "(Lsb3/p;Lkotlin/jvm/functions/Function1;Lsb3/s;Ln0/i1;)Lkotlin/jvm/functions/Function0;", IconElement.JSON_PROPERTY_ICON, "trailingContentDescription", "onIconClicked", "y", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lsb3/p;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "iconContentDescription", "x", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "paymentContentDescription", "z", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "containerContentDescription", "content", "i", "(ZZLandroidx/compose/ui/Modifier;La0/l;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "isValidInput", "h", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;ZZLjava/lang/String;ZLandroidx/compose/runtime/a;II)V", "trailingDrawable", "readOnlySelect", "n0", "(Lsb3/p;ZLsb3/s;Z)Ljava/lang/Integer;", "o0", "(Lsb3/p;Lkotlin/jvm/functions/Function1;Lsb3/s;Ln0/i1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "inputTextRef", "g0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLjava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "a0", "(Lkotlin/jvm/functions/Function0;Lsb3/p;Landroidx/compose/runtime/a;I)Z", "Ld2/y;", "f0", "(Lsb3/p;)I", Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "m0", "(ZZLd2/b1;)Ld2/b1;", "showPositiveValidationIcon", "checkout_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v93.a */
/* loaded from: classes7.dex */
public final class C77494a {

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final a f315206d = new a();

        public a() {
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

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$a0, reason: from Kotlin metadata */
    public static final class Function0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f315207d;

        /* renamed from: e */
        public final /* synthetic */ String f315208e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f315209f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315210g;

        /* renamed from: h */
        public final /* synthetic */ String f315211h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315212i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315213j;

        /* renamed from: k */
        public final /* synthetic */ String f315214k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315215l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315216m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315217n;

        /* renamed from: o */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315218o;

        /* renamed from: p */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315219p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315220q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<Integer> f315221r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315222s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Function0(EnumC68191p enumC68191p, String str, TextFieldValue textFieldValue, InterfaceC53449i1<Boolean> interfaceC53449i1, String str2, IconData iconData, IconData iconData2, String str3, boolean z14, boolean z15, boolean z16, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super TextFieldValue, Unit> function1, boolean z17, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<C42759h> interfaceC53449i13) {
            super(3);
            this.f315207d = enumC68191p;
            this.f315208e = str;
            this.f315209f = textFieldValue;
            this.f315210g = interfaceC53449i1;
            this.f315211h = str2;
            this.f315212i = iconData;
            this.f315213j = iconData2;
            this.f315214k = str3;
            this.f315215l = z14;
            this.f315216m = z15;
            this.f315217n = z16;
            this.f315218o = function3;
            this.f315219p = function1;
            this.f315220q = z17;
            this.f315221r = interfaceC53449i12;
            this.f315222s = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m243113a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            int i15;
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 14) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14 | (interfaceC3048a2.mo12203Q(innerTextField) ? 4 : 2);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1055238677, i15, -1, "com.expediagroup.egds.components.checkout.composables.input.TextInputField.<anonymous> (EGDSTeamInputPositiveValidation.kt:648)");
            }
            int iM243102p = C77494a.m243102p(this.f315221r);
            float fM243104r = C77494a.m243104r(this.f315222s);
            EnumC68191p enumC68191p = this.f315207d;
            String str = this.f315208e;
            int i16 = i15;
            TextFieldValue textFieldValue = this.f315209f;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f315210g;
            String str2 = this.f315211h;
            IconData iconData = this.f315212i;
            IconData iconData2 = this.f315213j;
            String str3 = this.f315214k;
            boolean z14 = this.f315215l;
            boolean z15 = this.f315216m;
            boolean z16 = this.f315217n;
            Function3<Integer, C42759h, C42759h, Unit> function3 = this.f315218o;
            Function1<TextFieldValue, Unit> function1 = this.f315219p;
            boolean z17 = this.f315220q;
            int i17 = IconData.f272847d;
            C77494a.m243082f(enumC68191p, str, textFieldValue, interfaceC53449i1, str2, iconData, iconData2, str3, z14, z15, z16, iM243102p, fM243104r, function3, function1, innerTextField, z17, interfaceC3048a, (i17 << 15) | 3072 | (i17 << 18), (i16 << 15) & 458752, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m243113a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$a1 */
    public static final class a1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f315223d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a1(C3662g c3662g) {
            super(1);
            this.f315223d = c3662g;
        }

        /* renamed from: a */
        public final void m243114a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f315223d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f315223d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m243114a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315224d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f315225e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315226f;

        /* renamed from: g */
        public final /* synthetic */ String f315227g;

        /* renamed from: h */
        public final /* synthetic */ String f315228h;

        /* renamed from: i */
        public final /* synthetic */ String f315229i;

        /* renamed from: j */
        public final /* synthetic */ String f315230j;

        /* renamed from: k */
        public final /* synthetic */ IconData f315231k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315232l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315233m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315234n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315235o;

        /* renamed from: p */
        public final /* synthetic */ int f315236p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f315237q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f315238r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315239s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315240t;

        /* renamed from: u */
        public final /* synthetic */ Function1<String, Unit> f315241u;

        /* renamed from: v */
        public final /* synthetic */ int f315242v;

        /* renamed from: w */
        public final /* synthetic */ int f315243w;

        /* renamed from: x */
        public final /* synthetic */ int f315244x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, String str5, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f315224d = str;
            this.f315225e = modifier;
            this.f315226f = enumC68191p;
            this.f315227g = str2;
            this.f315228h = str3;
            this.f315229i = str4;
            this.f315230j = str5;
            this.f315231k = iconData;
            this.f315232l = iconData2;
            this.f315233m = z14;
            this.f315234n = z15;
            this.f315235o = z16;
            this.f315236p = i14;
            this.f315237q = c2644v;
            this.f315238r = interfaceC21142b1;
            this.f315239s = function3;
            this.f315240t = function0;
            this.f315241u = function1;
            this.f315242v = i15;
            this.f315243w = i16;
            this.f315244x = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243076c(this.f315224d, this.f315225e, this.f315226f, this.f315227g, this.f315228h, this.f315229i, this.f315230j, this.f315231k, this.f315232l, this.f315233m, this.f315234n, this.f315235o, this.f315236p, this.f315237q, this.f315238r, this.f315239s, this.f315240t, this.f315241u, interfaceC3048a, C53512x1.m167679a(this.f315242v | 1), C53512x1.m167679a(this.f315243w), this.f315244x);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$b0 */
    public static final class b0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315245d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f315246e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315247f;

        /* renamed from: g */
        public final /* synthetic */ String f315248g;

        /* renamed from: h */
        public final /* synthetic */ String f315249h;

        /* renamed from: i */
        public final /* synthetic */ TextFieldValue f315250i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315251j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315252k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315253l;

        /* renamed from: m */
        public final /* synthetic */ IconData f315254m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315255n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315256o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f315257p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315258q;

        /* renamed from: r */
        public final /* synthetic */ String f315259r;

        /* renamed from: s */
        public final /* synthetic */ int f315260s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315261t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315262u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315263v;

        /* renamed from: w */
        public final /* synthetic */ int f315264w;

        /* renamed from: x */
        public final /* synthetic */ int f315265x;

        /* renamed from: y */
        public final /* synthetic */ int f315266y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b0(String str, EnumC68191p enumC68191p, boolean z14, String str2, String str3, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, String str4, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f315245d = str;
            this.f315246e = enumC68191p;
            this.f315247f = z14;
            this.f315248g = str2;
            this.f315249h = str3;
            this.f315250i = textFieldValue;
            this.f315251j = function1;
            this.f315252k = z15;
            this.f315253l = iconData;
            this.f315254m = iconData2;
            this.f315255n = z16;
            this.f315256o = z17;
            this.f315257p = interfaceC0016l;
            this.f315258q = z18;
            this.f315259r = str4;
            this.f315260s = i14;
            this.f315261t = c2644v;
            this.f315262u = interfaceC21142b1;
            this.f315263v = function3;
            this.f315264w = i15;
            this.f315265x = i16;
            this.f315266y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243090j(this.f315245d, this.f315246e, this.f315247f, this.f315248g, this.f315249h, this.f315250i, this.f315251j, this.f315252k, this.f315253l, this.f315254m, this.f315255n, this.f315256o, this.f315257p, this.f315258q, this.f315259r, this.f315260s, this.f315261t, this.f315262u, this.f315263v, interfaceC3048a, C53512x1.m167679a(this.f315264w | 1), C53512x1.m167679a(this.f315265x), this.f315266y);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$b1 */
    public static final class b1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f315267d;

        /* renamed from: e */
        public final /* synthetic */ IconData f315268e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b1(Function1<? super String, Unit> function1, IconData iconData) {
            super(0);
            this.f315267d = function1;
            this.f315268e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f315267d.invoke("");
            IconData iconData = this.f315268e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$c */
    public static final class c extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final c f315269d = new c();

        public c() {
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

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$c0 */
    public static final class c0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315270d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315271e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(boolean z14, kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f315270d = z14;
            this.f315271e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0;
            if (!this.f315270d || (function0 = this.f315271e) == null) {
                return;
            }
            function0.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$c1 */
    public static final class c1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315272d;

        /* renamed from: e */
        public final /* synthetic */ IconData f315273e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c1(InterfaceC53449i1<Boolean> interfaceC53449i1, IconData iconData) {
            super(0);
            this.f315272d = interfaceC53449i1;
            this.f315273e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f315272d.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            IconData iconData = this.f315273e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315274d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f315275e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315276f;

        /* renamed from: g */
        public final /* synthetic */ String f315277g;

        /* renamed from: h */
        public final /* synthetic */ String f315278h;

        /* renamed from: i */
        public final /* synthetic */ String f315279i;

        /* renamed from: j */
        public final /* synthetic */ String f315280j;

        /* renamed from: k */
        public final /* synthetic */ IconData f315281k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315282l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315283m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315284n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315285o;

        /* renamed from: p */
        public final /* synthetic */ int f315286p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f315287q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f315288r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315289s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315290t;

        /* renamed from: u */
        public final /* synthetic */ String f315291u;

        /* renamed from: v */
        public final /* synthetic */ Function1<String, Unit> f315292v;

        /* renamed from: w */
        public final /* synthetic */ int f315293w;

        /* renamed from: x */
        public final /* synthetic */ int f315294x;

        /* renamed from: y */
        public final /* synthetic */ int f315295y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, String str5, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, String str6, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f315274d = str;
            this.f315275e = modifier;
            this.f315276f = enumC68191p;
            this.f315277g = str2;
            this.f315278h = str3;
            this.f315279i = str4;
            this.f315280j = str5;
            this.f315281k = iconData;
            this.f315282l = iconData2;
            this.f315283m = z14;
            this.f315284n = z15;
            this.f315285o = z16;
            this.f315286p = i14;
            this.f315287q = c2644v;
            this.f315288r = interfaceC21142b1;
            this.f315289s = function3;
            this.f315290t = function0;
            this.f315291u = str6;
            this.f315292v = function1;
            this.f315293w = i15;
            this.f315294x = i16;
            this.f315295y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243072a(this.f315274d, this.f315275e, this.f315276f, this.f315277g, this.f315278h, this.f315279i, this.f315280j, this.f315281k, this.f315282l, this.f315283m, this.f315284n, this.f315285o, this.f315286p, this.f315287q, this.f315288r, this.f315289s, this.f315290t, this.f315291u, this.f315292v, interfaceC3048a, C53512x1.m167679a(this.f315293w | 1), C53512x1.m167679a(this.f315294x), this.f315295y);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315296d;

        /* renamed from: e */
        public final /* synthetic */ String f315297e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315298f;

        /* renamed from: g */
        public final /* synthetic */ String f315299g;

        /* renamed from: h */
        public final /* synthetic */ String f315300h;

        /* renamed from: i */
        public final /* synthetic */ String f315301i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f315302j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315303k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315304l;

        /* renamed from: m */
        public final /* synthetic */ IconData f315305m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315306n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315307o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f315308p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315309q;

        /* renamed from: r */
        public final /* synthetic */ int f315310r;

        /* renamed from: s */
        public final /* synthetic */ C2644v f315311s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC21142b1 f315312t;

        /* renamed from: u */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315313u;

        /* renamed from: v */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f315314v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(String str, String str2, EnumC68191p enumC68191p, String str3, String str4, String str5, Function1<? super String, Unit> function1, boolean z14, IconData iconData, IconData iconData2, boolean z15, boolean z16, InterfaceC0016l interfaceC0016l, boolean z17, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(2);
            this.f315296d = str;
            this.f315297e = str2;
            this.f315298f = enumC68191p;
            this.f315299g = str3;
            this.f315300h = str4;
            this.f315301i = str5;
            this.f315302j = function1;
            this.f315303k = z14;
            this.f315304l = iconData;
            this.f315305m = iconData2;
            this.f315306n = z15;
            this.f315307o = z16;
            this.f315308p = interfaceC0016l;
            this.f315309q = z17;
            this.f315310r = i14;
            this.f315311s = c2644v;
            this.f315312t = interfaceC21142b1;
            this.f315313u = function3;
            this.f315314v = interfaceC53426d3;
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
                C3049b.m12472S(-331029403, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.TextInputTeamInputPositiveValidation.<anonymous> (EGDSTeamInputPositiveValidation.kt:397)");
            }
            boolean zM243108v = C77494a.m243108v(this.f315314v);
            String str = this.f315296d;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = this.f315297e;
            EnumC68191p enumC68191p = this.f315298f;
            String str4 = this.f315299g;
            String str5 = this.f315300h;
            String str6 = this.f315301i;
            Function1<String, Unit> function1 = this.f315302j;
            boolean z14 = this.f315303k;
            IconData iconData = this.f315304l;
            IconData iconData2 = this.f315305m;
            boolean z15 = this.f315306n;
            boolean z16 = this.f315307o;
            InterfaceC0016l interfaceC0016l = this.f315308p;
            boolean z17 = this.f315309q;
            int i15 = this.f315310r;
            C2644v c2644v = this.f315311s;
            InterfaceC21142b1 interfaceC21142b1 = this.f315312t;
            Function3<Integer, C42759h, C42759h, Unit> function3 = this.f315313u;
            int i16 = IconData.f272847d;
            C77494a.m243092k(str3, enumC68191p, zM243108v, str4, str5, str6, function1, z14, iconData, iconData2, z15, z16, interfaceC0016l, z17, str2, i15, c2644v, interfaceC21142b1, function3, interfaceC3048a, (i16 << 24) | (i16 << 27), 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.a$d1 */
    public static final class d1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315315d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d1(IconData iconData) {
            super(0);
            this.f315315d = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            IconData iconData = this.f315315d;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315316d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f315317e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f315318f;

        /* renamed from: g */
        public final /* synthetic */ EnumC68191p f315319g;

        /* renamed from: h */
        public final /* synthetic */ String f315320h;

        /* renamed from: i */
        public final /* synthetic */ String f315321i;

        /* renamed from: j */
        public final /* synthetic */ String f315322j;

        /* renamed from: k */
        public final /* synthetic */ IconData f315323k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315324l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315325m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315326n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315327o;

        /* renamed from: p */
        public final /* synthetic */ int f315328p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f315329q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f315330r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315331s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315332t;

        /* renamed from: u */
        public final /* synthetic */ String f315333u;

        /* renamed from: v */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315334v;

        /* renamed from: w */
        public final /* synthetic */ int f315335w;

        /* renamed from: x */
        public final /* synthetic */ int f315336x;

        /* renamed from: y */
        public final /* synthetic */ int f315337y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, TextFieldValue textFieldValue, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, String str5, Function1<? super TextFieldValue, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f315316d = str;
            this.f315317e = textFieldValue;
            this.f315318f = modifier;
            this.f315319g = enumC68191p;
            this.f315320h = str2;
            this.f315321i = str3;
            this.f315322j = str4;
            this.f315323k = iconData;
            this.f315324l = iconData2;
            this.f315325m = z14;
            this.f315326n = z15;
            this.f315327o = z16;
            this.f315328p = i14;
            this.f315329q = c2644v;
            this.f315330r = interfaceC21142b1;
            this.f315331s = function3;
            this.f315332t = function0;
            this.f315333u = str5;
            this.f315334v = function1;
            this.f315335w = i15;
            this.f315336x = i16;
            this.f315337y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243074b(this.f315316d, this.f315317e, this.f315318f, this.f315319g, this.f315320h, this.f315321i, this.f315322j, this.f315323k, this.f315324l, this.f315325m, this.f315326n, this.f315327o, this.f315328p, this.f315329q, this.f315330r, this.f315331s, this.f315332t, this.f315333u, this.f315334v, interfaceC3048a, C53512x1.m167679a(this.f315335w | 1), C53512x1.m167679a(this.f315336x), this.f315337y);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$e0 */
    public static final class e0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315338d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f315339e;

        /* renamed from: f */
        public final /* synthetic */ String f315340f;

        /* renamed from: g */
        public final /* synthetic */ String f315341g;

        /* renamed from: h */
        public final /* synthetic */ String f315342h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315343i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315344j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315345k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315346l;

        /* renamed from: m */
        public final /* synthetic */ String f315347m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315348n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0016l f315349o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f315350p;

        /* renamed from: q */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315351q;

        /* renamed from: r */
        public final /* synthetic */ String f315352r;

        /* renamed from: s */
        public final /* synthetic */ int f315353s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315354t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315355u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315356v;

        /* renamed from: w */
        public final /* synthetic */ int f315357w;

        /* renamed from: x */
        public final /* synthetic */ int f315358x;

        /* renamed from: y */
        public final /* synthetic */ int f315359y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e0(String str, EnumC68191p enumC68191p, String str2, String str3, String str4, IconData iconData, IconData iconData2, boolean z14, boolean z15, String str5, boolean z16, InterfaceC0016l interfaceC0016l, Function1<? super String, Unit> function1, kotlin.jvm.functions.Function0<Unit> function0, String str6, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f315338d = str;
            this.f315339e = enumC68191p;
            this.f315340f = str2;
            this.f315341g = str3;
            this.f315342h = str4;
            this.f315343i = iconData;
            this.f315344j = iconData2;
            this.f315345k = z14;
            this.f315346l = z15;
            this.f315347m = str5;
            this.f315348n = z16;
            this.f315349o = interfaceC0016l;
            this.f315350p = function1;
            this.f315351q = function0;
            this.f315352r = str6;
            this.f315353s = i14;
            this.f315354t = c2644v;
            this.f315355u = interfaceC21142b1;
            this.f315356v = function3;
            this.f315357w = i15;
            this.f315358x = i16;
            this.f315359y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243107u(this.f315338d, this.f315339e, this.f315340f, this.f315341g, this.f315342h, this.f315343i, this.f315344j, this.f315345k, this.f315346l, this.f315347m, this.f315348n, this.f315349o, this.f315350p, this.f315351q, this.f315352r, this.f315353s, this.f315354t, this.f315355u, this.f315356v, interfaceC3048a, C53512x1.m167679a(this.f315357w | 1), C53512x1.m167679a(this.f315358x), this.f315359y);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f315360d = new f();

        public f() {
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
            C77035t.m241666u0(semantics, "EGDSTextInputInstructions");
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$f0 */
    public static final class f0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315361d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(boolean z14, kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f315361d = z14;
            this.f315362e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0;
            if (!this.f315361d || (function0 = this.f315362e) == null) {
                return;
            }
            function0.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315363d;

        /* renamed from: e */
        public final /* synthetic */ int f315364e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, int i14) {
            super(2);
            this.f315363d = str;
            this.f315364e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243078d(this.f315363d, interfaceC3048a, C53512x1.m167679a(this.f315364e | 1));
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$g0 */
    public static final class g0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315365d;

        /* renamed from: e */
        public final /* synthetic */ String f315366e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315367f;

        /* renamed from: g */
        public final /* synthetic */ String f315368g;

        /* renamed from: h */
        public final /* synthetic */ String f315369h;

        /* renamed from: i */
        public final /* synthetic */ TextFieldValue f315370i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315371j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315372k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315373l;

        /* renamed from: m */
        public final /* synthetic */ IconData f315374m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315375n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315376o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f315377p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315378q;

        /* renamed from: r */
        public final /* synthetic */ int f315379r;

        /* renamed from: s */
        public final /* synthetic */ C2644v f315380s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC21142b1 f315381t;

        /* renamed from: u */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315382u;

        /* renamed from: v */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f315383v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g0(String str, String str2, EnumC68191p enumC68191p, String str3, String str4, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, boolean z14, IconData iconData, IconData iconData2, boolean z15, boolean z16, InterfaceC0016l interfaceC0016l, boolean z17, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(2);
            this.f315365d = str;
            this.f315366e = str2;
            this.f315367f = enumC68191p;
            this.f315368g = str3;
            this.f315369h = str4;
            this.f315370i = textFieldValue;
            this.f315371j = function1;
            this.f315372k = z14;
            this.f315373l = iconData;
            this.f315374m = iconData2;
            this.f315375n = z15;
            this.f315376o = z16;
            this.f315377p = interfaceC0016l;
            this.f315378q = z17;
            this.f315379r = i14;
            this.f315380s = c2644v;
            this.f315381t = interfaceC21142b1;
            this.f315382u = function3;
            this.f315383v = interfaceC53426d3;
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
                C3049b.m12472S(-1440143822, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.TextInputTeamInputPositiveValidation.<anonymous> (EGDSTeamInputPositiveValidation.kt:481)");
            }
            boolean zM243109w = C77494a.m243109w(this.f315383v);
            String str = this.f315365d;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = this.f315366e;
            EnumC68191p enumC68191p = this.f315367f;
            String str4 = this.f315368g;
            String str5 = this.f315369h;
            TextFieldValue textFieldValue = this.f315370i;
            Function1<TextFieldValue, Unit> function1 = this.f315371j;
            boolean z14 = this.f315372k;
            IconData iconData = this.f315373l;
            IconData iconData2 = this.f315374m;
            boolean z15 = this.f315375n;
            boolean z16 = this.f315376o;
            InterfaceC0016l interfaceC0016l = this.f315377p;
            boolean z17 = this.f315378q;
            int i15 = this.f315379r;
            C2644v c2644v = this.f315380s;
            InterfaceC21142b1 interfaceC21142b1 = this.f315381t;
            Function3<Integer, C42759h, C42759h, Unit> function3 = this.f315382u;
            int i16 = IconData.f272847d;
            C77494a.m243090j(str3, enumC68191p, zM243109w, str4, str5, textFieldValue, function1, z14, iconData, iconData2, z15, z16, interfaceC0016l, z17, str2, i15, c2644v, interfaceC21142b1, function3, interfaceC3048a, (i16 << 24) | (i16 << 27), 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final h f315384d = new h();

        public h() {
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
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTextInputTags.validationIcon");
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$h0 */
    public static final class h0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315385d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f315386e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f315387f;

        /* renamed from: g */
        public final /* synthetic */ String f315388g;

        /* renamed from: h */
        public final /* synthetic */ String f315389h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315390i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315391j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315392k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315393l;

        /* renamed from: m */
        public final /* synthetic */ String f315394m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315395n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0016l f315396o;

        /* renamed from: p */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315397p;

        /* renamed from: q */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315398q;

        /* renamed from: r */
        public final /* synthetic */ String f315399r;

        /* renamed from: s */
        public final /* synthetic */ int f315400s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315401t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315402u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315403v;

        /* renamed from: w */
        public final /* synthetic */ int f315404w;

        /* renamed from: x */
        public final /* synthetic */ int f315405x;

        /* renamed from: y */
        public final /* synthetic */ int f315406y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h0(String str, EnumC68191p enumC68191p, TextFieldValue textFieldValue, String str2, String str3, IconData iconData, IconData iconData2, boolean z14, boolean z15, String str4, boolean z16, InterfaceC0016l interfaceC0016l, Function1<? super TextFieldValue, Unit> function1, kotlin.jvm.functions.Function0<Unit> function0, String str5, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f315385d = str;
            this.f315386e = enumC68191p;
            this.f315387f = textFieldValue;
            this.f315388g = str2;
            this.f315389h = str3;
            this.f315390i = iconData;
            this.f315391j = iconData2;
            this.f315392k = z14;
            this.f315393l = z15;
            this.f315394m = str4;
            this.f315395n = z16;
            this.f315396o = interfaceC0016l;
            this.f315397p = function1;
            this.f315398q = function0;
            this.f315399r = str5;
            this.f315400s = i14;
            this.f315401t = c2644v;
            this.f315402u = interfaceC21142b1;
            this.f315403v = function3;
            this.f315404w = i15;
            this.f315405x = i16;
            this.f315406y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243106t(this.f315385d, this.f315386e, this.f315387f, this.f315388g, this.f315389h, this.f315390i, this.f315391j, this.f315392k, this.f315393l, this.f315394m, this.f315395n, this.f315396o, this.f315397p, this.f315398q, this.f315399r, this.f315400s, this.f315401t, this.f315402u, this.f315403v, interfaceC3048a, C53512x1.m167679a(this.f315404w | 1), C53512x1.m167679a(this.f315405x), this.f315406y);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315407d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14) {
            super(2);
            this.f315407d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243080e(interfaceC3048a, C53512x1.m167679a(this.f315407d | 1));
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$i0 */
    public static final class i0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315408d;

        /* renamed from: e */
        public final /* synthetic */ String f315409e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(kotlin.jvm.functions.Function0<Unit> function0, String str) {
            super(1);
            this.f315408d = function0;
            this.f315409e = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextInputTrailingIconContainer");
            C77035t.m241654o0(semantics, this.f315408d != null ? C77024i.INSTANCE.m241445a() : C77024i.INSTANCE.m241448d());
            String str = this.f315409e;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$j */
    public static final class j extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f315410d;

        /* renamed from: e */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315411e;

        /* renamed from: f */
        public final /* synthetic */ int f315412f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315413g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f315410d = f14;
            this.f315411e = function3;
            this.f315412f = i14;
            this.f315413g = function2;
        }

        /* renamed from: a */
        public final void m243115a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Function3<Integer, C42759h, C42759h, Unit> function3;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-166785092, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.TextFieldContent.<anonymous>.<anonymous>.<anonymous> (EGDSTeamInputPositiveValidation.kt:761)");
            }
            if (C42759h.m134761m(this.f315410d, BoxWithConstraints.mo7530f()) > 0 && (function3 = this.f315411e) != null) {
                function3.invoke(Integer.valueOf(this.f315412f), C42759h.m134760k(this.f315410d), C42759h.m134760k(BoxWithConstraints.mo7530f()));
            }
            this.f315413g.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m243115a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$j0 */
    public static final class j0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final j0 f315414d = new j0();

        public j0() {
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
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTextInputTrailingIcon");
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f315415d;

        /* renamed from: e */
        public final /* synthetic */ String f315416e;

        /* renamed from: f */
        public final /* synthetic */ String f315417f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315418g;

        /* renamed from: h */
        public final /* synthetic */ String f315419h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315420i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315421j;

        /* renamed from: k */
        public final /* synthetic */ String f315422k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315423l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315424m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315425n;

        /* renamed from: o */
        public final /* synthetic */ int f315426o;

        /* renamed from: p */
        public final /* synthetic */ float f315427p;

        /* renamed from: q */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315428q;

        /* renamed from: r */
        public final /* synthetic */ Function1<String, Unit> f315429r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315430s;

        /* renamed from: t */
        public final /* synthetic */ boolean f315431t;

        /* renamed from: u */
        public final /* synthetic */ int f315432u;

        /* renamed from: v */
        public final /* synthetic */ int f315433v;

        /* renamed from: w */
        public final /* synthetic */ int f315434w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(EnumC68191p enumC68191p, String str, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3, IconData iconData, IconData iconData2, String str4, boolean z14, boolean z15, boolean z16, int i14, float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super String, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z17, int i15, int i16, int i17) {
            super(2);
            this.f315415d = enumC68191p;
            this.f315416e = str;
            this.f315417f = str2;
            this.f315418g = interfaceC53449i1;
            this.f315419h = str3;
            this.f315420i = iconData;
            this.f315421j = iconData2;
            this.f315422k = str4;
            this.f315423l = z14;
            this.f315424m = z15;
            this.f315425n = z16;
            this.f315426o = i14;
            this.f315427p = f14;
            this.f315428q = function3;
            this.f315429r = function1;
            this.f315430s = function2;
            this.f315431t = z17;
            this.f315432u = i15;
            this.f315433v = i16;
            this.f315434w = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243084g(this.f315415d, this.f315416e, this.f315417f, this.f315418g, this.f315419h, this.f315420i, this.f315421j, this.f315422k, this.f315423l, this.f315424m, this.f315425n, this.f315426o, this.f315427p, this.f315428q, this.f315429r, this.f315430s, this.f315431t, interfaceC3048a, C53512x1.m167679a(this.f315432u | 1), C53512x1.m167679a(this.f315433v), this.f315434w);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$k0 */
    public static final class k0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f315435d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315436e;

        /* renamed from: f */
        public final /* synthetic */ int f315437f;

        /* renamed from: g */
        public final /* synthetic */ String f315438g;

        /* renamed from: h */
        public final /* synthetic */ int f315439h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(Modifier modifier, kotlin.jvm.functions.Function0<Unit> function0, int i14, String str, int i15) {
            super(2);
            this.f315435d = modifier;
            this.f315436e = function0;
            this.f315437f = i14;
            this.f315438g = str;
            this.f315439h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243110x(this.f315435d, this.f315436e, this.f315437f, this.f315438g, interfaceC3048a, C53512x1.m167679a(this.f315439h | 1));
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$l */
    public static final class l extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f315440d;

        /* renamed from: e */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315441e;

        /* renamed from: f */
        public final /* synthetic */ int f315442f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315443g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f315440d = f14;
            this.f315441e = function3;
            this.f315442f = i14;
            this.f315443g = function2;
        }

        /* renamed from: a */
        public final void m243116a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Function3<Integer, C42759h, C42759h, Unit> function3;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1076757449, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.TextFieldContent.<anonymous>.<anonymous>.<anonymous> (EGDSTeamInputPositiveValidation.kt:855)");
            }
            if (C42759h.m134761m(this.f315440d, BoxWithConstraints.mo7530f()) > 0 && (function3 = this.f315441e) != null) {
                function3.invoke(Integer.valueOf(this.f315442f), C42759h.m134760k(this.f315440d), C42759h.m134760k(BoxWithConstraints.mo7530f()));
            }
            this.f315443g.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m243116a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$l0 */
    public static final class l0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315444d;

        /* renamed from: e */
        public final /* synthetic */ String f315445e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315446f;

        /* renamed from: g */
        public final /* synthetic */ String f315447g;

        /* renamed from: h */
        public final /* synthetic */ EnumC68191p f315448h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f315449i;

        /* renamed from: j */
        public final /* synthetic */ boolean f315450j;

        /* renamed from: k */
        public final /* synthetic */ int f315451k;

        /* renamed from: l */
        public final /* synthetic */ int f315452l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(int i14, String str, kotlin.jvm.functions.Function0<Unit> function0, String str2, EnumC68191p enumC68191p, Modifier modifier, boolean z14, int i15, int i16) {
            super(2);
            this.f315444d = i14;
            this.f315445e = str;
            this.f315446f = function0;
            this.f315447g = str2;
            this.f315448h = enumC68191p;
            this.f315449i = modifier;
            this.f315450j = z14;
            this.f315451k = i15;
            this.f315452l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C77494a.m243111y(this.f315444d, this.f315445e, this.f315446f, this.f315447g, this.f315448h, this.f315449i, this.f315450j, interfaceC3048a, C53512x1.m167679a(this.f315451k | 1), this.f315452l);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f315453d;

        /* renamed from: e */
        public final /* synthetic */ String f315454e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f315455f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315456g;

        /* renamed from: h */
        public final /* synthetic */ String f315457h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315458i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315459j;

        /* renamed from: k */
        public final /* synthetic */ String f315460k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315461l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315462m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315463n;

        /* renamed from: o */
        public final /* synthetic */ int f315464o;

        /* renamed from: p */
        public final /* synthetic */ float f315465p;

        /* renamed from: q */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315466q;

        /* renamed from: r */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315467r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315468s;

        /* renamed from: t */
        public final /* synthetic */ boolean f315469t;

        /* renamed from: u */
        public final /* synthetic */ int f315470u;

        /* renamed from: v */
        public final /* synthetic */ int f315471v;

        /* renamed from: w */
        public final /* synthetic */ int f315472w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(EnumC68191p enumC68191p, String str, TextFieldValue textFieldValue, InterfaceC53449i1<Boolean> interfaceC53449i1, String str2, IconData iconData, IconData iconData2, String str3, boolean z14, boolean z15, boolean z16, int i14, float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super TextFieldValue, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z17, int i15, int i16, int i17) {
            super(2);
            this.f315453d = enumC68191p;
            this.f315454e = str;
            this.f315455f = textFieldValue;
            this.f315456g = interfaceC53449i1;
            this.f315457h = str2;
            this.f315458i = iconData;
            this.f315459j = iconData2;
            this.f315460k = str3;
            this.f315461l = z14;
            this.f315462m = z15;
            this.f315463n = z16;
            this.f315464o = i14;
            this.f315465p = f14;
            this.f315466q = function3;
            this.f315467r = function1;
            this.f315468s = function2;
            this.f315469t = z17;
            this.f315470u = i15;
            this.f315471v = i16;
            this.f315472w = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243082f(this.f315453d, this.f315454e, this.f315455f, this.f315456g, this.f315457h, this.f315458i, this.f315459j, this.f315460k, this.f315461l, this.f315462m, this.f315463n, this.f315464o, this.f315465p, this.f315466q, this.f315467r, this.f315468s, this.f315469t, interfaceC3048a, C53512x1.m167679a(this.f315470u | 1), C53512x1.m167679a(this.f315471v), this.f315472w);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$m0 */
    public static final class m0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final m0 f315473d = new m0();

        public m0() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.a$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f315474d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C3673l0 c3673l0) {
            super(1);
            this.f315474d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f315474d);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$n0 */
    public static final class n0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315475d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n0(String str) {
            super(1);
            this.f315475d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241448d());
            String str = this.f315475d;
            if (str != null) {
                C77035t.m241632d0(clearAndSetSemantics, str);
            }
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTextInputTrailingIconContainer");
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.a$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315476d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f315477e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f315478f;

        /* renamed from: g */
        public final /* synthetic */ boolean f315479g;

        /* renamed from: h */
        public final /* synthetic */ String f315480h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315481i;

        /* renamed from: j */
        public final /* synthetic */ String f315482j;

        /* renamed from: k */
        public final /* synthetic */ int f315483k;

        /* renamed from: l */
        public final /* synthetic */ String f315484l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315485m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315486n;

        /* renamed from: o */
        public final /* synthetic */ int f315487o;

        /* renamed from: p */
        public final /* synthetic */ float f315488p;

        /* renamed from: q */
        public final /* synthetic */ Function3 f315489q;

        /* renamed from: r */
        public final /* synthetic */ int f315490r;

        /* renamed from: s */
        public final /* synthetic */ Function2 f315491s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, boolean z14, String str, boolean z15, String str2, int i15, String str3, boolean z16, boolean z17, int i16, float f14, Function3 function3, int i17, Function2 function2) {
            super(2);
            this.f315477e = constraintLayoutScope;
            this.f315478f = function0;
            this.f315479g = z14;
            this.f315480h = str;
            this.f315481i = z15;
            this.f315482j = str2;
            this.f315483k = i15;
            this.f315484l = str3;
            this.f315485m = z16;
            this.f315486n = z17;
            this.f315487o = i16;
            this.f315488p = f14;
            this.f315489q = function3;
            this.f315490r = i17;
            this.f315491s = function2;
            this.f315476d = i14;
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
            int helpersHashCode = this.f315477e.getHelpersHashCode();
            this.f315477e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f315477e;
            interfaceC3048a.mo12271u(-1606077082);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            boolean z14 = this.f315479g;
            String str = this.f315480h;
            boolean z15 = this.f315481i;
            String str2 = this.f315482j;
            int i15 = ConstraintLayoutScope.f20191i;
            int i16 = this.f315483k;
            Modifier modifierM243085g0 = C77494a.m243085g0(constraintLayoutScope, c3662gM15583a, c3662gM15585c, z14, str, z15, str2, interfaceC3048a, ((i16 << 6) & 3670016) | i15 | 8 | ((i16 >> 15) & 7168) | ((i16 << 6) & 57344) | ((i16 >> 12) & 458752), 0);
            String str3 = this.f315484l;
            String str4 = this.f315480h;
            boolean z16 = this.f315479g;
            boolean z17 = this.f315485m;
            boolean z18 = this.f315481i;
            String str5 = this.f315482j;
            boolean z19 = this.f315486n;
            int i17 = this.f315483k;
            C77494a.m243086h(str3, str4, z16, modifierM243085g0, z17, z18, str5, z19, interfaceC3048a, ((this.f315487o << 12) & 57344) | ((i17 >> 3) & 14) | ((i17 >> 3) & 112) | ((i17 >> 18) & 896) | ((i17 >> 12) & 458752) | ((i17 << 6) & 3670016), 0);
            C2027m.m7517a(C77494a.m243075b0(constraintLayoutScope, c3662gM15585c, c3662gM15583a, interfaceC3048a, i15 | 8), null, false, C76975c.m241308e(-166785092, true, new j(this.f315488p, this.f315489q, this.f315490r, this.f315491s), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            interfaceC3048a.mo12271u(-883058862);
            if (this.f315482j.length() > 0 && this.f315480h.length() == 0 && this.f315484l.length() > 0) {
                C77497d.m243185b(this.f315482j, C77494a.m243089i0(constraintLayoutScope, this.f315481i, c3662gM15584b, c3662gM15583a, interfaceC3048a, i15 | 8 | ((this.f315483k >> 24) & 112)), 0, 0, true, interfaceC3048a, ((this.f315483k >> 12) & 14) | 24576, 12);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f315477e.getHelpersHashCode() != helpersHashCode) {
                this.f315478f.invoke();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$o0 */
    public static final class o0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final o0 f315492d = new o0();

        public o0() {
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
            C77035t.m241666u0(clearAndSetSemantics, "EGDSPaymentType");
            C77035t.m241675z(clearAndSetSemantics);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.a$p */
    public static final class p extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f315493d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C3673l0 c3673l0) {
            super(1);
            this.f315493d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f315493d);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$p0 */
    public static final class p0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315494d;

        /* renamed from: e */
        public final /* synthetic */ int f315495e;

        /* renamed from: f */
        public final /* synthetic */ int f315496f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p0(String str, int i14, int i15) {
            super(2);
            this.f315494d = str;
            this.f315495e = i14;
            this.f315496f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243112z(this.f315494d, this.f315495e, interfaceC3048a, C53512x1.m167679a(this.f315496f | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.a$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315497d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f315498e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f315499f;

        /* renamed from: g */
        public final /* synthetic */ TextFieldValue f315500g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315501h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315502i;

        /* renamed from: j */
        public final /* synthetic */ String f315503j;

        /* renamed from: k */
        public final /* synthetic */ int f315504k;

        /* renamed from: l */
        public final /* synthetic */ String f315505l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315506m;

        /* renamed from: n */
        public final /* synthetic */ int f315507n;

        /* renamed from: o */
        public final /* synthetic */ float f315508o;

        /* renamed from: p */
        public final /* synthetic */ Function3 f315509p;

        /* renamed from: q */
        public final /* synthetic */ int f315510q;

        /* renamed from: r */
        public final /* synthetic */ Function2 f315511r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, TextFieldValue textFieldValue, boolean z14, boolean z15, String str, int i15, String str2, boolean z16, int i16, float f14, Function3 function3, int i17, Function2 function2) {
            super(2);
            this.f315498e = constraintLayoutScope;
            this.f315499f = function0;
            this.f315500g = textFieldValue;
            this.f315501h = z14;
            this.f315502i = z15;
            this.f315503j = str;
            this.f315504k = i15;
            this.f315505l = str2;
            this.f315506m = z16;
            this.f315507n = i16;
            this.f315508o = f14;
            this.f315509p = function3;
            this.f315510q = i17;
            this.f315511r = function2;
            this.f315497d = i14;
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
            int helpersHashCode = this.f315498e.getHelpersHashCode();
            this.f315498e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f315498e;
            interfaceC3048a.mo12271u(-1602838140);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            String strM62133h = this.f315500g.m62133h();
            String strM62133h2 = this.f315500g.m62133h();
            boolean z14 = this.f315501h;
            boolean z15 = this.f315502i;
            String str = this.f315503j;
            int i15 = ConstraintLayoutScope.f20191i;
            int i16 = this.f315504k;
            Modifier modifierM243085g0 = C77494a.m243085g0(constraintLayoutScope, c3662gM15583a, c3662gM15585c, z14, strM62133h2, z15, str, interfaceC3048a, ((i16 << 6) & 3670016) | i15 | 8 | ((i16 >> 15) & 7168) | ((i16 >> 12) & 458752), 0);
            String str2 = this.f315505l;
            boolean z16 = this.f315501h;
            boolean z17 = this.f315506m;
            boolean z18 = this.f315502i;
            String str3 = this.f315503j;
            int i17 = this.f315504k;
            C77494a.m243086h(str2, strM62133h, z16, modifierM243085g0, z17, z18, str3, false, interfaceC3048a, ((i17 << 6) & 3670016) | ((this.f315507n << 12) & 57344) | ((i17 >> 3) & 14) | ((i17 >> 18) & 896) | ((i17 >> 12) & 458752), 128);
            C2027m.m7517a(C77494a.m243075b0(constraintLayoutScope, c3662gM15585c, c3662gM15583a, interfaceC3048a, i15 | 8), null, false, C76975c.m241308e(1076757449, true, new l(this.f315508o, this.f315509p, this.f315510q, this.f315511r), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            interfaceC3048a.mo12271u(-882955465);
            if (this.f315503j.length() > 0 && this.f315500g.m62133h().length() == 0 && this.f315505l.length() > 0) {
                C77497d.m243185b(this.f315503j, C77494a.m243089i0(constraintLayoutScope, this.f315502i, c3662gM15584b, c3662gM15583a, interfaceC3048a, i15 | 8 | ((this.f315504k >> 24) & 112)), 0, 0, true, interfaceC3048a, ((this.f315504k >> 12) & 14) | 24576, 12);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f315498e.getHelpersHashCode() != helpersHashCode) {
                this.f315499f.invoke();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$q0 */
    public /* synthetic */ class q0 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f315512a;

        static {
            int[] iArr = new int[EnumC68191p.values().length];
            try {
                iArr[EnumC68191p.f272819g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68191p.f272820h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68191p.f272824l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC68191p.f272818f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC68191p.f272822j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC68191p.f272823k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC68191p.f272821i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC68191p.f272826n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f315512a = iArr;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315513d;

        /* renamed from: e */
        public final /* synthetic */ String f315514e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315515f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f315516g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315517h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315518i;

        /* renamed from: j */
        public final /* synthetic */ String f315519j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315520k;

        /* renamed from: l */
        public final /* synthetic */ int f315521l;

        /* renamed from: m */
        public final /* synthetic */ int f315522m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, String str2, boolean z14, Modifier modifier, boolean z15, boolean z16, String str3, boolean z17, int i14, int i15) {
            super(2);
            this.f315513d = str;
            this.f315514e = str2;
            this.f315515f = z14;
            this.f315516g = modifier;
            this.f315517h = z15;
            this.f315518i = z16;
            this.f315519j = str3;
            this.f315520k = z17;
            this.f315521l = i14;
            this.f315522m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243086h(this.f315513d, this.f315514e, this.f315515f, this.f315516g, this.f315517h, this.f315518i, this.f315519j, this.f315520k, interfaceC3048a, C53512x1.m167679a(this.f315521l | 1), this.f315522m);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$r0 */
    public static final class r0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f315523d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r0(C3662g c3662g) {
            super(1);
            this.f315523d = c3662g;
        }

        /* renamed from: a */
        public final void m243117a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f315523d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m243117a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$s */
    public static final class s extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315524d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super(1);
            this.f315524d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextInputContainer");
            String str = this.f315524d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: v93.a$s0 */
    public static final class s0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315525d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315526e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315527f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f315528g;

        /* compiled from: EGDSTeamInputPositiveValidation.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: v93.a$s0$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f315529d = new a();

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
                C77035t.m241666u0(semantics, "EGDSTextInputLeadingIcon");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(IconData iconData, boolean z14, boolean z15, Modifier modifier) {
            super(2);
            this.f315525d = iconData;
            this.f315526e = z14;
            this.f315527f = z15;
            this.f315528g = modifier;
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
                C3049b.m12472S(-1603175809, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputLeadingIcon.<anonymous>.<anonymous> (EGDSTeamInputPositiveValidation.kt:958)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(this.f315525d.getResId(), interfaceC3048a, 0);
            long jM243183k = C77496c.f315887a.m243183k(this.f315526e, this.f315527f, interfaceC3048a, 384);
            Modifier modifierM241498f = C77028m.m241498f(this.f315528g, false, a.f315529d, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C2043r1.m7587v(C1998d1.m7352o(modifierM241498f, c18518c.m48434p2(interfaceC3048a, i15), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 10, null), C42759h.m134762p(c18518c.m48410m2(interfaceC3048a, i15) * C79031f.m248097c(interfaceC3048a, 0))), jM243183k, interfaceC3048a, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315530d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315531e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f315532f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f315533g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315534h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315535i;

        /* renamed from: j */
        public final /* synthetic */ String f315536j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315537k;

        /* renamed from: l */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315538l;

        /* renamed from: m */
        public final /* synthetic */ String f315539m;

        /* renamed from: n */
        public final /* synthetic */ String f315540n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315541o;

        /* renamed from: p */
        public final /* synthetic */ int f315542p;

        /* renamed from: q */
        public final /* synthetic */ int f315543q;

        /* renamed from: r */
        public final /* synthetic */ int f315544r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(boolean z14, boolean z15, Modifier modifier, InterfaceC0016l interfaceC0016l, boolean z16, boolean z17, String str, boolean z18, kotlin.jvm.functions.Function0<Unit> function0, String str2, String str3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f315530d = z14;
            this.f315531e = z15;
            this.f315532f = modifier;
            this.f315533g = interfaceC0016l;
            this.f315534h = z16;
            this.f315535i = z17;
            this.f315536j = str;
            this.f315537k = z18;
            this.f315538l = function0;
            this.f315539m = str2;
            this.f315540n = str3;
            this.f315541o = function2;
            this.f315542p = i14;
            this.f315543q = i15;
            this.f315544r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243088i(this.f315530d, this.f315531e, this.f315532f, this.f315533g, this.f315534h, this.f315535i, this.f315536j, this.f315537k, this.f315538l, this.f315539m, this.f315540n, this.f315541o, interfaceC3048a, C53512x1.m167679a(this.f315542p | 1), C53512x1.m167679a(this.f315543q), this.f315544r);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$t0 */
    public static final class t0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315545d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315546e;

        /* renamed from: f */
        public final /* synthetic */ int f315547f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315548g;

        /* renamed from: h */
        public final /* synthetic */ String f315549h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68191p f315550i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f315551j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t0(IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, kotlin.jvm.functions.Function0<Unit> function0, String str, EnumC68191p enumC68191p, Modifier modifier) {
            super(2);
            this.f315545d = iconData;
            this.f315546e = interfaceC53449i1;
            this.f315547f = i14;
            this.f315548g = function0;
            this.f315549h = str;
            this.f315550i = enumC68191p;
            this.f315551j = modifier;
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
                C3049b.m12472S(-623991472, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputTrailingIcon.<anonymous>.<anonymous> (EGDSTeamInputPositiveValidation.kt:1005)");
            }
            IconData iconData = this.f315545d;
            C77494a.m243111y(this.f315547f, iconData != null ? iconData.getContentDescription() : null, this.f315548g, this.f315549h, this.f315550i, this.f315551j, this.f315546e.getValue().booleanValue(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$u */
    public static final class u extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315552d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315553e;

        /* renamed from: f */
        public final /* synthetic */ Context f315554f;

        /* renamed from: g */
        public final /* synthetic */ boolean f315555g;

        /* renamed from: h */
        public final /* synthetic */ String f315556h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315557i;

        /* renamed from: j */
        public final /* synthetic */ String f315558j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, boolean z14, Context context, boolean z15, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3) {
            super(1);
            this.f315552d = str;
            this.f315553e = z14;
            this.f315554f = context;
            this.f315555g = z15;
            this.f315556h = str2;
            this.f315557i = interfaceC53449i1;
            this.f315558j = str3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextInputField");
            C79034i.f324407a.m248106a(semantics, this.f315552d);
            C77497d.m243193j(semantics, this.f315553e, this.f315554f);
            if (this.f315555g) {
                C77035t.m241675z(semantics);
            }
            if (!StringsKt.m130339n0(this.f315556h)) {
                C77035t.m241653o(semantics, this.f315556h);
            }
            if (this.f315557i.getValue().booleanValue()) {
                C77035t.m241613O(semantics);
            }
            if (this.f315558j.length() > 0) {
                C77035t.m241632d0(semantics, this.f315558j);
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$u0 */
    public static final class u0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315559d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f315560e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315561f;

        /* renamed from: g */
        public final /* synthetic */ int f315562g;

        /* renamed from: h */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315563h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68191p f315564i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f315565j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u0(IconData iconData, TextFieldValue textFieldValue, InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, kotlin.jvm.functions.Function0<Unit> function0, EnumC68191p enumC68191p, Modifier modifier) {
            super(2);
            this.f315559d = iconData;
            this.f315560e = textFieldValue;
            this.f315561f = interfaceC53449i1;
            this.f315562g = i14;
            this.f315563h = function0;
            this.f315564i = enumC68191p;
            this.f315565j = modifier;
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
                C3049b.m12472S(1410320419, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputTrailingIcon.<anonymous>.<anonymous> (EGDSTeamInputPositiveValidation.kt:1042)");
            }
            IconData iconData = this.f315559d;
            C77494a.m243111y(this.f315562g, iconData != null ? iconData.getContentDescription() : null, this.f315563h, this.f315560e.m62133h(), this.f315564i, this.f315565j, this.f315561f.getValue().booleanValue(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: v93.a$v */
    public static final class v extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f315566d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f315567e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315568f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<C42759h> interfaceC53449i12) {
            super(1);
            this.f315566d = interfaceC42755d;
            this.f315567e = interfaceC53449i1;
            this.f315568f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m243118a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C77494a.m243096m(this.f315567e, it.getLayoutInput().getText().length());
            C77494a.m243100o(this.f315568f, this.f315566d.mo6764w(C42769r.m134846g(it.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m243118a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$v0 */
    public static final class v0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f315569d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315570e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315571f;

        /* renamed from: g */
        public final /* synthetic */ String f315572g;

        /* renamed from: h */
        public final /* synthetic */ String f315573h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v0(C3662g c3662g, boolean z14, boolean z15, String str, String str2) {
            super(1);
            this.f315569d = c3662g;
            this.f315570e = z14;
            this.f315571f = z15;
            this.f315572g = str;
            this.f315573h = str2;
        }

        /* renamed from: a */
        public final void m243119a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f315569d.getStart(), 0.0f, 0.0f, 6, null);
            boolean z14 = !this.f315570e && this.f315571f;
            String str = this.f315572g;
            boolean z15 = str == null || StringsKt.m130339n0(str);
            if (this.f315573h.length() <= 0 && z15 && !z14) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f315569d.getTop(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m243119a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$w, reason: from Kotlin metadata and case insensitive filesystem */
    public static final class C90458w extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f315574d;

        /* renamed from: e */
        public final /* synthetic */ String f315575e;

        /* renamed from: f */
        public final /* synthetic */ String f315576f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315577g;

        /* renamed from: h */
        public final /* synthetic */ String f315578h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315579i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315580j;

        /* renamed from: k */
        public final /* synthetic */ String f315581k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315582l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315583m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315584n;

        /* renamed from: o */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315585o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f315586p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315587q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<Integer> f315588r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315589s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C90458w(EnumC68191p enumC68191p, String str, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3, IconData iconData, IconData iconData2, String str4, boolean z14, boolean z15, boolean z16, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super String, Unit> function1, boolean z17, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<C42759h> interfaceC53449i13) {
            super(3);
            this.f315574d = enumC68191p;
            this.f315575e = str;
            this.f315576f = str2;
            this.f315577g = interfaceC53449i1;
            this.f315578h = str3;
            this.f315579i = iconData;
            this.f315580j = iconData2;
            this.f315581k = str4;
            this.f315582l = z14;
            this.f315583m = z15;
            this.f315584n = z16;
            this.f315585o = function3;
            this.f315586p = function1;
            this.f315587q = z17;
            this.f315588r = interfaceC53449i12;
            this.f315589s = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m243120a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            int i15;
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 14) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14 | (interfaceC3048a2.mo12203Q(innerTextField) ? 4 : 2);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(245385026, i15, -1, "com.expediagroup.egds.components.checkout.composables.input.TextInputField.<anonymous> (EGDSTeamInputPositiveValidation.kt:554)");
            }
            int iM243094l = C77494a.m243094l(this.f315588r);
            float fM243098n = C77494a.m243098n(this.f315589s);
            EnumC68191p enumC68191p = this.f315574d;
            String str = this.f315575e;
            int i16 = i15;
            String str2 = this.f315576f;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f315577g;
            String str3 = this.f315578h;
            IconData iconData = this.f315579i;
            IconData iconData2 = this.f315580j;
            String str4 = this.f315581k;
            boolean z14 = this.f315582l;
            boolean z15 = this.f315583m;
            boolean z16 = this.f315584n;
            Function3<Integer, C42759h, C42759h, Unit> function3 = this.f315585o;
            Function1<String, Unit> function1 = this.f315586p;
            boolean z17 = this.f315587q;
            int i17 = IconData.f272847d;
            C77494a.m243084g(enumC68191p, str, str2, interfaceC53449i1, str3, iconData, iconData2, str4, z14, z15, z16, iM243094l, fM243098n, function3, function1, innerTextField, z17, interfaceC3048a, (i17 << 15) | 3072 | (i17 << 18), (i16 << 15) & 458752, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m243120a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$w0 */
    public static final class w0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f315590d;

        /* renamed from: e */
        public final /* synthetic */ IconData f315591e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w0(Function1<? super TextFieldValue, Unit> function1, IconData iconData) {
            super(0);
            this.f315590d = function1;
            this.f315591e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f315590d.invoke(new TextFieldValue("", 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null));
            IconData iconData = this.f315591e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315592d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f315593e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315594f;

        /* renamed from: g */
        public final /* synthetic */ String f315595g;

        /* renamed from: h */
        public final /* synthetic */ String f315596h;

        /* renamed from: i */
        public final /* synthetic */ String f315597i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f315598j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315599k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315600l;

        /* renamed from: m */
        public final /* synthetic */ IconData f315601m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315602n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315603o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f315604p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315605q;

        /* renamed from: r */
        public final /* synthetic */ String f315606r;

        /* renamed from: s */
        public final /* synthetic */ int f315607s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315608t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315609u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315610v;

        /* renamed from: w */
        public final /* synthetic */ int f315611w;

        /* renamed from: x */
        public final /* synthetic */ int f315612x;

        /* renamed from: y */
        public final /* synthetic */ int f315613y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(String str, EnumC68191p enumC68191p, boolean z14, String str2, String str3, String str4, Function1<? super String, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, String str5, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f315592d = str;
            this.f315593e = enumC68191p;
            this.f315594f = z14;
            this.f315595g = str2;
            this.f315596h = str3;
            this.f315597i = str4;
            this.f315598j = function1;
            this.f315599k = z15;
            this.f315600l = iconData;
            this.f315601m = iconData2;
            this.f315602n = z16;
            this.f315603o = z17;
            this.f315604p = interfaceC0016l;
            this.f315605q = z18;
            this.f315606r = str5;
            this.f315607s = i14;
            this.f315608t = c2644v;
            this.f315609u = interfaceC21142b1;
            this.f315610v = function3;
            this.f315611w = i15;
            this.f315612x = i16;
            this.f315613y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77494a.m243092k(this.f315592d, this.f315593e, this.f315594f, this.f315595g, this.f315596h, this.f315597i, this.f315598j, this.f315599k, this.f315600l, this.f315601m, this.f315602n, this.f315603o, this.f315604p, this.f315605q, this.f315606r, this.f315607s, this.f315608t, this.f315609u, this.f315610v, interfaceC3048a, C53512x1.m167679a(this.f315611w | 1), C53512x1.m167679a(this.f315612x), this.f315613y);
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.a$x0 */
    public static final class x0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315614d;

        /* renamed from: e */
        public final /* synthetic */ IconData f315615e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x0(InterfaceC53449i1<Boolean> interfaceC53449i1, IconData iconData) {
            super(0);
            this.f315614d = interfaceC53449i1;
            this.f315615e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f315614d.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            IconData iconData = this.f315615e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$y */
    public static final class y extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f315616d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315617e;

        /* renamed from: f */
        public final /* synthetic */ Context f315618f;

        /* renamed from: g */
        public final /* synthetic */ boolean f315619g;

        /* renamed from: h */
        public final /* synthetic */ String f315620h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315621i;

        /* renamed from: j */
        public final /* synthetic */ String f315622j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(TextFieldValue textFieldValue, boolean z14, Context context, boolean z15, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, String str2) {
            super(1);
            this.f315616d = textFieldValue;
            this.f315617e = z14;
            this.f315618f = context;
            this.f315619g = z15;
            this.f315620h = str;
            this.f315621i = interfaceC53449i1;
            this.f315622j = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextInputField");
            C79034i.f324407a.m248106a(semantics, this.f315616d.m62133h());
            C77497d.m243193j(semantics, this.f315617e, this.f315618f);
            if (this.f315619g) {
                C77035t.m241675z(semantics);
            }
            if (!StringsKt.m130339n0(this.f315620h)) {
                C77035t.m241653o(semantics, this.f315620h);
            }
            if (this.f315621i.getValue().booleanValue()) {
                C77035t.m241613O(semantics);
            }
            if (this.f315622j.length() > 0) {
                C77035t.m241632d0(semantics, this.f315622j);
            }
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.a$y0 */
    public static final class y0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315623d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y0(IconData iconData) {
            super(0);
            this.f315623d = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            IconData iconData = this.f315623d;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: v93.a$z */
    public static final class z extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f315624d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f315625e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315626f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<C42759h> interfaceC53449i12) {
            super(1);
            this.f315624d = interfaceC42755d;
            this.f315625e = interfaceC53449i1;
            this.f315626f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m243121a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C77494a.m243103q(this.f315625e, it.getLayoutInput().getText().length());
            C77494a.m243105s(this.f315626f, this.f315624d.mo6764w(C42769r.m134846g(it.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m243121a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamInputPositiveValidation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.a$z0 */
    public static final class z0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315627d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z0(boolean z14) {
            super(1);
            this.f315627d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f315627d) {
                C77035t.m241675z(semantics);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243072a(@org.jetbrains.annotations.NotNull java.lang.String r54, androidx.compose.p019ui.Modifier r55, sb3.EnumC68191p r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, sb3.IconData r61, sb3.IconData r62, boolean r63, boolean r64, boolean r65, int r66, androidx.compose.foundation.text.C2644v r67, p166d2.InterfaceC21142b1 r68, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, java.lang.String r71, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r72, androidx.compose.runtime.InterfaceC3048a r73, int r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 1213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243072a(java.lang.String, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: a0 */
    public static final boolean m243073a0(kotlin.jvm.functions.Function0<Unit> function0, EnumC68191p enumC68191p, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-464878954);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-464878954, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.fakeInput (EGDSTeamInputPositiveValidation.kt:1409)");
        }
        boolean z14 = function0 != null && (enumC68191p == EnumC68191p.f272825m || enumC68191p == EnumC68191p.f272824l);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0149  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243074b(@org.jetbrains.annotations.NotNull java.lang.String r54, @org.jetbrains.annotations.NotNull p166d2.TextFieldValue r55, androidx.compose.p019ui.Modifier r56, sb3.EnumC68191p r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, sb3.IconData r61, sb3.IconData r62, boolean r63, boolean r64, boolean r65, int r66, androidx.compose.foundation.text.C2644v r67, p166d2.InterfaceC21142b1 r68, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, java.lang.String r71, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r72, androidx.compose.runtime.InterfaceC3048a r73, int r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 1199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243074b(java.lang.String, d2.q0, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b0 */
    public static final Modifier m243075b0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(688384837);
        if (C3049b.m12463J()) {
            C3049b.m12472S(688384837, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.innerTextFieldModifier (EGDSTeamInputPositiveValidation.kt:927)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(1134220628);
        boolean z14 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 384) == 256;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new r0(c3662g2);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662g, (Function1) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15580o;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243076c(@org.jetbrains.annotations.NotNull java.lang.String r42, androidx.compose.p019ui.Modifier r43, sb3.EnumC68191p r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, sb3.IconData r49, sb3.IconData r50, boolean r51, boolean r52, boolean r53, int r54, androidx.compose.foundation.text.C2644v r55, p166d2.InterfaceC21142b1 r56, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r57, kotlin.jvm.functions.Function0<kotlin.Unit> r58, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, androidx.compose.runtime.InterfaceC3048a r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243076c(java.lang.String, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m243077c0(IconData iconData, boolean z14, boolean z15, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1884563080);
        if ((i15 & 8) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1884563080, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputLeadingIcon (EGDSTeamInputPositiveValidation.kt:955)");
        }
        InterfaceC76973a interfaceC76973aM241308e = iconData == null ? null : C76975c.m241308e(-1603175809, true, new s0(iconData, z14, z15, modifier), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: d */
    public static final void m243078d(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(516531131);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(516531131, i15, -1, "com.expediagroup.egds.components.checkout.composables.input.InputInstructions (EGDSTeamInputPositiveValidation.kt:1281)");
            }
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C77028m.m241498f(Modifier.INSTANCE, false, f.f315360d, 1, null), C77496c.f315887a.m243176d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C72522f.f292892a.m228479V(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 0, 65528);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(str, i14));
        }
    }

    /* renamed from: d0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m243079d0(IconData iconData, EnumC68191p enumC68191p, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-2135964986);
        Modifier modifier2 = (i15 & 32) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = false;
        boolean z16 = (i15 & 64) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2135964986, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputTrailingIcon (EGDSTeamInputPositiveValidation.kt:1027)");
        }
        if (enumC68191p == EnumC68191p.f272824l && z16) {
            z15 = true;
        }
        kotlin.jvm.functions.Function0<Unit> function0M243087h0 = m243087h0(enumC68191p, function1, iconData, interfaceC53449i1);
        Integer numM243099n0 = m243099n0(enumC68191p, interfaceC53449i1.getValue().booleanValue(), iconData, z15);
        InterfaceC76973a interfaceC76973aM241308e = numM243099n0 == null ? null : C76975c.m241308e(1410320419, true, new u0(iconData, textFieldValue, interfaceC53449i1, numM243099n0.intValue(), function0M243087h0, enumC68191p, modifier2), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: e */
    public static final void m243080e(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(491949700);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(491949700, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.PositiveValidationIcon (EGDSTeamInputPositiveValidation.kt:906)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18375R.drawable.icon__check, interfaceC3048aMo12172C, 0);
            long jM47525e7 = C18516a.f60310a.m47525e7(interfaceC3048aMo12172C, C18516a.f60311b);
            Modifier modifierM241495c = C77028m.m241495c(Modifier.INSTANCE, h.f315384d);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C2043r1.m7587v(C1998d1.m7352o(modifierM241495c, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i15), 0.0f, 11, null), C42759h.m134762p(c18518c.m48418n2(interfaceC3048aMo12172C, i15) * C79031f.m248097c(interfaceC3048aMo12172C, 0))), jM47525e7, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(i14));
        }
    }

    /* renamed from: e0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m243081e0(IconData iconData, EnumC68191p enumC68191p, String str, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1417212659);
        Modifier modifier2 = (i15 & 32) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 64) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1417212659, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputTrailingIcon (EGDSTeamInputPositiveValidation.kt:990)");
        }
        boolean z16 = enumC68191p == EnumC68191p.f272824l && z15;
        int i16 = i14 >> 3;
        kotlin.jvm.functions.Function0<Unit> function0M243101o0 = m243101o0(enumC68191p, function1, iconData, interfaceC53449i1, interfaceC3048a, ((i14 << 6) & 896) | (i16 & 14) | ((i14 >> 6) & 112) | (IconData.f272847d << 6) | (i16 & 7168));
        Integer numM243099n0 = m243099n0(enumC68191p, interfaceC53449i1.getValue().booleanValue(), iconData, z16);
        InterfaceC76973a interfaceC76973aM241308e = numM243099n0 == null ? null : C76975c.m241308e(-623991472, true, new t0(iconData, interfaceC53449i1, numM243099n0.intValue(), function0M243101o0, str, enumC68191p, modifier2), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243082f(sb3.EnumC68191p r38, java.lang.String r39, p166d2.TextFieldValue r40, kotlin.InterfaceC53449i1<java.lang.Boolean> r41, java.lang.String r42, sb3.IconData r43, sb3.IconData r44, java.lang.String r45, boolean r46, boolean r47, boolean r48, int r49, float r50, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r51, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r52, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, boolean r54, androidx.compose.runtime.InterfaceC3048a r55, int r56, int r57, int r58) {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243082f(sb3.p, java.lang.String, d2.q0, n0.i1, java.lang.String, sb3.s, sb3.s, java.lang.String, boolean, boolean, boolean, int, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f0 */
    public static final int m243083f0(EnumC68191p enumC68191p) {
        int i14 = q0.f315512a[enumC68191p.ordinal()];
        return i14 != 2 ? i14 != 5 ? (i14 == 6 || i14 == 7) ? C21187y.INSTANCE.m62262d() : i14 != 8 ? C21187y.INSTANCE.m62266h() : C21187y.INSTANCE.m62261c() : C21187y.INSTANCE.m62265g() : C21187y.INSTANCE.m62264f();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243084g(sb3.EnumC68191p r43, java.lang.String r44, java.lang.String r45, kotlin.InterfaceC53449i1<java.lang.Boolean> r46, java.lang.String r47, sb3.IconData r48, sb3.IconData r49, java.lang.String r50, boolean r51, boolean r52, boolean r53, int r54, float r55, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r56, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r57, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r58, boolean r59, androidx.compose.runtime.InterfaceC3048a r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243084g(sb3.p, java.lang.String, java.lang.String, n0.i1, java.lang.String, sb3.s, sb3.s, java.lang.String, boolean, boolean, boolean, int, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5 A[PHI: r8
  0x00a5: PHI (r8v17 java.lang.String) = (r8v14 java.lang.String), (r8v18 java.lang.String) binds: [B:52:0x00a3, B:48:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d1  */
    @android.annotation.SuppressLint({"ComposableModifierFactory", "ModifierFactoryExtensionFunction"})
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.p019ui.Modifier m243085g0(androidx.constraintlayout.compose.ConstraintLayoutScope r12, androidx.constraintlayout.compose.C3662g r13, androidx.constraintlayout.compose.C3662g r14, boolean r15, java.lang.String r16, boolean r17, java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243085g0(androidx.constraintlayout.compose.ConstraintLayoutScope, androidx.constraintlayout.compose.g, androidx.constraintlayout.compose.g, boolean, java.lang.String, boolean, java.lang.String, androidx.compose.runtime.a, int, int):androidx.compose.ui.Modifier");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243086h(java.lang.String r22, java.lang.String r23, boolean r24, androidx.compose.p019ui.Modifier r25, boolean r26, boolean r27, java.lang.String r28, boolean r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243086h(java.lang.String, java.lang.String, boolean, androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final kotlin.jvm.functions.Function0<Unit> m243087h0(EnumC68191p enumC68191p, Function1<? super TextFieldValue, Unit> function1, IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        int i14 = q0.f315512a[enumC68191p.ordinal()];
        if (i14 == 1) {
            return new w0(function1, iconData);
        }
        if (i14 == 2) {
            return new x0(interfaceC53449i1, iconData);
        }
        if (i14 != 3) {
            return new y0(iconData);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0115  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243088i(boolean r29, boolean r30, androidx.compose.p019ui.Modifier r31, p002a0.InterfaceC0016l r32, boolean r33, boolean r34, java.lang.String r35, boolean r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, java.lang.String r38, java.lang.String r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, int r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243088i(boolean, boolean, androidx.compose.ui.Modifier, a0.l, boolean, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i0 */
    public static final Modifier m243089i0(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1832932373);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1832932373, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.placeHolderModifier (EGDSTeamInputPositiveValidation.kt:938)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(1004990068);
        boolean z15 = true;
        boolean z16 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new z0(z14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
        interfaceC3048a.mo12271u(1004993623);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(c3662g2)) && (i14 & 3072) != 2048) {
            z15 = false;
        }
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new a1(c3662g2);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM241498f, c3662g, (Function1) objMo12199O2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15580o;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243090j(java.lang.String r42, sb3.EnumC68191p r43, boolean r44, java.lang.String r45, java.lang.String r46, p166d2.TextFieldValue r47, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r48, boolean r49, sb3.IconData r50, sb3.IconData r51, boolean r52, boolean r53, p002a0.InterfaceC0016l r54, boolean r55, java.lang.String r56, int r57, androidx.compose.foundation.text.C2644v r58, p166d2.InterfaceC21142b1 r59, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 1143
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243090j(java.lang.String, sb3.p, boolean, java.lang.String, java.lang.String, d2.q0, kotlin.jvm.functions.Function1, boolean, sb3.s, sb3.s, boolean, boolean, a0.l, boolean, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j0 */
    public static final boolean m243091j0(boolean z14, String str, String str2, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(815501941);
        if (C3049b.m12463J()) {
            C3049b.m12472S(815501941, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.rememberFocusState (EGDSTeamInputPositiveValidation.kt:891)");
        }
        interfaceC3048a.mo12271u(-297448501);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (!z14 && str.length() > 0 && StringsKt.m130339n0(str2) && !z15) {
            m243095l0(interfaceC53449i1, true);
        } else if (str.length() == 0 || !StringsKt.m130339n0(str2) || z15) {
            m243095l0(interfaceC53449i1, false);
        }
        boolean zM243093k0 = m243093k0(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM243093k0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243092k(java.lang.String r42, sb3.EnumC68191p r43, boolean r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, boolean r49, sb3.IconData r50, sb3.IconData r51, boolean r52, boolean r53, p002a0.InterfaceC0016l r54, boolean r55, java.lang.String r56, int r57, androidx.compose.foundation.text.C2644v r58, p166d2.InterfaceC21142b1 r59, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 1139
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243092k(java.lang.String, sb3.p, boolean, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, boolean, sb3.s, sb3.s, boolean, boolean, a0.l, boolean, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k0 */
    public static final boolean m243093k0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final int m243094l(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: l0 */
    public static final void m243095l0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final void m243096m(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    @NotNull
    /* renamed from: m0 */
    public static final InterfaceC21142b1 m243097m0(boolean z14, boolean z15, InterfaceC21142b1 interfaceC21142b1) {
        return z14 ? new C21158j0((char) 0, 1, null) : z15 ? interfaceC21142b1 == null ? C75363j.m236381b() : interfaceC21142b1 : interfaceC21142b1 == null ? InterfaceC21142b1.INSTANCE.m62060c() : interfaceC21142b1;
    }

    /* renamed from: n */
    public static final float m243098n(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: n0 */
    public static final Integer m243099n0(EnumC68191p enumC68191p, boolean z14, IconData iconData, boolean z15) {
        if (z15) {
            return null;
        }
        int i14 = q0.f315512a[enumC68191p.ordinal()];
        if (i14 == 1) {
            return Integer.valueOf(C18375R.drawable.icon__clear);
        }
        if (i14 == 2) {
            return Integer.valueOf(z14 ? C18375R.drawable.icon__visibility : C18375R.drawable.icon__visibility_off);
        }
        if (i14 == 3) {
            return Integer.valueOf(C18375R.drawable.icon__expand_more);
        }
        if (i14 == 4) {
            return Integer.valueOf(C18375R.drawable.icon__info_outline);
        }
        if (iconData != null) {
            return Integer.valueOf(iconData.getResId());
        }
        return null;
    }

    /* renamed from: o */
    public static final void m243100o(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: o0 */
    public static final kotlin.jvm.functions.Function0<Unit> m243101o0(EnumC68191p enumC68191p, Function1<? super String, Unit> function1, IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-666607219);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-666607219, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.trailingIconClick (EGDSTeamInputPositiveValidation.kt:1354)");
        }
        int i15 = q0.f315512a[enumC68191p.ordinal()];
        kotlin.jvm.functions.Function0<Unit> d1Var = i15 != 1 ? i15 != 2 ? i15 != 3 ? new d1(iconData) : null : new c1(interfaceC53449i1, iconData) : new b1(function1, iconData);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return d1Var;
    }

    /* renamed from: p */
    public static final int m243102p(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: q */
    public static final void m243103q(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: r */
    public static final float m243104r(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: s */
    public static final void m243105s(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012a  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243106t(java.lang.String r33, sb3.EnumC68191p r34, p166d2.TextFieldValue r35, java.lang.String r36, java.lang.String r37, sb3.IconData r38, sb3.IconData r39, boolean r40, boolean r41, java.lang.String r42, boolean r43, p002a0.InterfaceC0016l r44, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, java.lang.String r47, int r48, androidx.compose.foundation.text.C2644v r49, p166d2.InterfaceC21142b1 r50, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, int r53, int r54, int r55) {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243106t(java.lang.String, sb3.p, d2.q0, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0128  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243107u(java.lang.String r33, sb3.EnumC68191p r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, sb3.IconData r38, sb3.IconData r39, boolean r40, boolean r41, java.lang.String r42, boolean r43, p002a0.InterfaceC0016l r44, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, java.lang.String r47, int r48, androidx.compose.foundation.text.C2644v r49, p166d2.InterfaceC21142b1 r50, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, int r53, int r54, int r55) {
        /*
            Method dump skipped, instructions count: 1051
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243107u(java.lang.String, sb3.p, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: v */
    public static final boolean m243108v(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final boolean m243109w(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m243110x(Modifier modifier, kotlin.jvm.functions.Function0<Unit> function0, int i14, String str, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(475888225);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        int i17 = i16;
        if ((i17 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(475888225, i17, -1, "com.expediagroup.egds.components.checkout.composables.input.TrailingIcon (EGDSTeamInputPositiveValidation.kt:1158)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(modifier, C42759h.m134762p(c18518c.m48426o2(interfaceC3048aMo12172C, i18) * C79031f.m248097c(interfaceC3048aMo12172C, 0)));
            interfaceC3048aMo12172C.mo12271u(-966190729);
            boolean z14 = ((i17 & 112) == 32) | ((i17 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i0(function0, str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM248147a = C79048f.m248147a(C77028m.m241497e(modifierM7587v, true, (Function1) objMo12199O), false, null, null, C2811s2.m11179f(false, 0.0f, 0L, 7, null), null, function0, interfaceC3048aMo12172C, ((i17 << 15) & 3670016) | 24576, 23);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM248147a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2801r1.m11139a(C71326e.m223049c(i14, interfaceC3048aMo12172C, (i17 >> 6) & 14), "", C77028m.m241495c(C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(c18518c.m48418n2(interfaceC3048aMo12172C, i18) * C79031f.m248097c(interfaceC3048aMo12172C, 0))), j0.f315414d), C77496c.f315887a.m243180h(interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, 56, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k0(modifier, function0, i14, str, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243111y(int r15, java.lang.String r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, java.lang.String r18, sb3.EnumC68191p r19, androidx.compose.p019ui.Modifier r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77494a.m243111y(int, java.lang.String, kotlin.jvm.functions.Function0, java.lang.String, sb3.p, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final void m243112z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-639333619);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-639333619, i16, -1, "com.expediagroup.egds.components.checkout.composables.input.TrailingPaymentType (EGDSTeamInputPositiveValidation.kt:1193)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM241497e = C77028m.m241497e(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48434p2(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), true, m0.f315473d);
            interfaceC3048aMo12172C.mo12271u(-1337495576);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n0(str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18437j0.m46037a(new AbstractC85217a.b(AbstractC85220d.b.f350840b), i14, C77028m.m241495c(companion, o0.f315492d), "", interfaceC3048aMo12172C, (i16 & 112) | 3072, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p0(str, i14, i15));
        }
    }
}
