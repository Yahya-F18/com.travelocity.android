package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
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
import cb3.C7835a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18437j0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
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
import nb3.C53929e;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p166d2.C21158j0;
import p166d2.C21187y;
import p166d2.InterfaceC21142b1;
import p166d2.TextFieldValue;
import p275h1.AbstractC31158c;
import p307i2.C33529t;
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
import wa3.C79048f;
import yc3.AbstractC85217a;
import yc3.AbstractC85220d;

/* compiled from: EGDSTextInput.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aà\u0001\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a«\u0002\u0010(\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a·\u0002\u0010+\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a±\u0002\u0010/\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a¡\u0002\u00105\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010*\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0006\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u0000H\u0003ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a¡\u0002\u00107\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020-2\b\u0010\b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190\u001b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010*\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0006\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u0000H\u0003ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a\u0085\u0002\u0010<\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fH\u0003ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a\u0085\u0002\u0010>\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010:\u001a\u00020-2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fH\u0003ø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a÷\u0001\u0010D\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\b\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u00109\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020 2\u0006\u0010B\u001a\u00020$2O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001a÷\u0001\u0010F\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020-2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\b\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u00109\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020 2\u0006\u0010B\u001a\u00020$2O\b\u0002\u0010'\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003ø\u0001\u0000¢\u0006\u0004\bF\u0010G\u001a#\u0010L\u001a\u00020\u0002*\u00020H2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020IH\u0003¢\u0006\u0004\bL\u0010M\u001a+\u0010O\u001a\u00020\u0002*\u00020H2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020I2\u0006\u0010K\u001a\u00020IH\u0003¢\u0006\u0004\bO\u0010P\u001a;\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u00103\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\bQ\u0010R\u001ag\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010S\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\bT\u0010U\u001ag\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010S\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010:\u001a\u00020-2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\bV\u0010W\u001aU\u0010[\u001a\u00020\u00192\u0006\u0010X\u001a\u00020 2\b\u0010Y\u001a\u0004\u0018\u00010\u00002\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010:\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010@\u001a\u00020\u000eH\u0003¢\u0006\u0004\b[\u0010\\\u001a9\u0010^\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010X\u001a\u00020 2\b\u0010]\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b^\u0010_\u001a!\u0010a\u001a\u00020\u00192\b\u0010`\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020 H\u0003¢\u0006\u0004\ba\u0010b\u001ay\u0010e\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u0002012\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\b\u0010c\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010*\u001a\u0004\u0018\u00010\u00002\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003¢\u0006\u0004\be\u0010f\u001a\u0017\u0010g\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\bg\u0010h\u001a\u0019\u0010i\u001a\u00020\u00192\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bi\u0010h\u001aO\u0010j\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010;\u001a\u00020\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bj\u0010k\u001a3\u0010n\u001a\u0004\u0018\u00010 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u000e2\b\u0010l\u001a\u0004\u0018\u00010\u000b2\u0006\u0010m\u001a\u00020\u000eH\u0002¢\u0006\u0004\bn\u0010o\u001aK\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u001b2\b\u0010S\u001a\u0004\u0018\u00010\u000b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0003¢\u0006\u0004\bp\u0010q\u001aK\u0010t\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010r\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190\u001b2\b\u0010s\u001a\u0004\u0018\u00010\u000b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0003¢\u0006\u0004\bt\u0010q\u001aI\u0010v\u001a\u00020\u0002*\u00020H2\u0006\u0010K\u001a\u00020I2\u0006\u0010u\u001a\u00020I2\u0006\u00103\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u00002\b\b\u0002\u0010;\u001a\u00020\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bv\u0010w\u001a'\u0010x\u001a\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\bx\u0010y\u001a\u0017\u0010{\u001a\u00020z2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b{\u0010|\u001a)\u0010~\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b~\u0010\u007f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0081\u0001²\u0006\f\u00103\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010A\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010B\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010B\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0080\u0001\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0080\u0001\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/p;", "textInputType", "Ln0/i1;", "inputValue", "placeholder", "errorMessage", "instructions", "Lsb3/s;", "leadingIcon", "trailingIcon", "", "enabled", "required", "readOnly", "Ld2/r;", "imeAction", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Ld2/b1;", "visualTransformation", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function1;", "onValueChange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ln0/i1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "textLength", "Ll2/h;", "textLayoutResultWidth", "textContainerWidth", "onTextOverflow", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "onClickLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Ld2/q0;", "textFieldValue", "b", "(Ljava/lang/String;Ld2/q0;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "La0/l;", "source", "focused", "inputContentDescription", "q", "(Ljava/lang/String;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Landroidx/compose/runtime/a;IIII)V", "p", "(Ljava/lang/String;Lsb3/p;Ld2/q0;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Landroidx/compose/runtime/a;IIII)V", "error", "textValue", "fakeInput", "t", "(Ljava/lang/String;Lsb3/p;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLsb3/s;Lsb3/s;ZZLa0/l;ZLjava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "s", "(Ljava/lang/String;Lsb3/p;ZLjava/lang/String;Ljava/lang/String;Ld2/q0;Lkotlin/jvm/functions/Function1;ZLsb3/s;Lsb3/s;ZZLa0/l;ZLjava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "passwordHidden", "textInputTextLength", "textInputTextWidth", "innerTextField", "j", "(Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ln0/i1;Ljava/lang/String;Lsb3/s;Lsb3/s;Ljava/lang/String;ZZZIFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "i", "(Lsb3/p;Ljava/lang/String;Ld2/q0;Ln0/i1;Ljava/lang/String;Lsb3/s;Lsb3/s;Ljava/lang/String;ZZZIFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "valueRef", "labelRef", "i0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "placeholderRef", "p0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "j0", "(Lsb3/s;ZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "trailingIconData", "l0", "(Lsb3/s;Lsb3/p;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "k0", "(Lsb3/s;Lsb3/p;Ld2/q0;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", IconElement.JSON_PROPERTY_ICON, "trailingContentDescription", "onIconClicked", "D", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lsb3/p;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "iconContentDescription", "C", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "paymentContentDescription", "E", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "containerContentDescription", "content", "r", "(ZZLandroidx/compose/ui/Modifier;La0/l;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "g", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h", "o", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;ZZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "trailingDrawable", "readOnlySelect", "r0", "(Lsb3/p;ZLsb3/s;Z)Ljava/lang/Integer;", "s0", "(Lsb3/p;Lkotlin/jvm/functions/Function1;Lsb3/s;Ln0/i1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "inputType", "iconData", "o0", "inputTextRef", "n0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLjava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "h0", "(Lkotlin/jvm/functions/Function0;Lsb3/p;Landroidx/compose/runtime/a;I)Z", "Ld2/y;", "m0", "(Lsb3/p;)I", Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "q0", "(ZZLd2/b1;)Ld2/b1;", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.c */
/* loaded from: classes7.dex */
public final class C75356c {

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304598d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304599e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f304600f;

        /* renamed from: g */
        public final /* synthetic */ String f304601g;

        /* renamed from: h */
        public final /* synthetic */ String f304602h;

        /* renamed from: i */
        public final /* synthetic */ String f304603i;

        /* renamed from: j */
        public final /* synthetic */ String f304604j;

        /* renamed from: k */
        public final /* synthetic */ IconData f304605k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304606l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304607m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304608n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304609o;

        /* renamed from: p */
        public final /* synthetic */ int f304610p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f304611q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f304612r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304613s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304614t;

        /* renamed from: u */
        public final /* synthetic */ String f304615u;

        /* renamed from: v */
        public final /* synthetic */ Function1<String, Unit> f304616v;

        /* renamed from: w */
        public final /* synthetic */ int f304617w;

        /* renamed from: x */
        public final /* synthetic */ int f304618x;

        /* renamed from: y */
        public final /* synthetic */ int f304619y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, String str5, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, String str6, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f304598d = str;
            this.f304599e = modifier;
            this.f304600f = enumC68191p;
            this.f304601g = str2;
            this.f304602h = str3;
            this.f304603i = str4;
            this.f304604j = str5;
            this.f304605k = iconData;
            this.f304606l = iconData2;
            this.f304607m = z14;
            this.f304608n = z15;
            this.f304609o = z16;
            this.f304610p = i14;
            this.f304611q = c2644v;
            this.f304612r = interfaceC21142b1;
            this.f304613s = function3;
            this.f304614t = function0;
            this.f304615u = str6;
            this.f304616v = function1;
            this.f304617w = i15;
            this.f304618x = i16;
            this.f304619y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236275a(this.f304598d, this.f304599e, this.f304600f, this.f304601g, this.f304602h, this.f304603i, this.f304604j, this.f304605k, this.f304606l, this.f304607m, this.f304608n, this.f304609o, this.f304610p, this.f304611q, this.f304612r, this.f304613s, this.f304614t, this.f304615u, this.f304616v, interfaceC3048a, C53512x1.m167679a(this.f304617w | 1), C53512x1.m167679a(this.f304618x), this.f304619y);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$a0 */
    public static final class a0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304620d;

        /* renamed from: e */
        public final /* synthetic */ String f304621e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f304622f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304623g;

        /* renamed from: h */
        public final /* synthetic */ String f304624h;

        /* renamed from: i */
        public final /* synthetic */ String f304625i;

        /* renamed from: j */
        public final /* synthetic */ String f304626j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f304627k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304628l;

        /* renamed from: m */
        public final /* synthetic */ IconData f304629m;

        /* renamed from: n */
        public final /* synthetic */ IconData f304630n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304631o;

        /* renamed from: p */
        public final /* synthetic */ boolean f304632p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC0016l f304633q;

        /* renamed from: r */
        public final /* synthetic */ boolean f304634r;

        /* renamed from: s */
        public final /* synthetic */ int f304635s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f304636t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f304637u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304638v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(String str, String str2, EnumC68191p enumC68191p, boolean z14, String str3, String str4, String str5, Function1<? super String, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3) {
            super(2);
            this.f304620d = str;
            this.f304621e = str2;
            this.f304622f = enumC68191p;
            this.f304623g = z14;
            this.f304624h = str3;
            this.f304625i = str4;
            this.f304626j = str5;
            this.f304627k = function1;
            this.f304628l = z15;
            this.f304629m = iconData;
            this.f304630n = iconData2;
            this.f304631o = z16;
            this.f304632p = z17;
            this.f304633q = interfaceC0016l;
            this.f304634r = z18;
            this.f304635s = i14;
            this.f304636t = c2644v;
            this.f304637u = interfaceC21142b1;
            this.f304638v = function3;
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
                C3049b.m12472S(-128599573, i14, -1, "com.expediagroup.egds.components.core.composables.input.TextInput.<anonymous> (EGDSTextInput.kt:519)");
            }
            String str = this.f304620d;
            if (str == null) {
                str = "";
            }
            C75356c.m236313t(this.f304621e, this.f304622f, this.f304623g, this.f304624h, this.f304625i, this.f304626j, this.f304627k, this.f304628l, this.f304629m, this.f304630n, this.f304631o, this.f304632p, this.f304633q, this.f304634r, str, this.f304635s, this.f304636t, this.f304637u, this.f304638v, interfaceC3048a, 0, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$a1 */
    public static final class a1 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f304639d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304640e;

        /* renamed from: f */
        public final /* synthetic */ int f304641f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304642g;

        /* renamed from: h */
        public final /* synthetic */ String f304643h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68191p f304644i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f304645j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a1(IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, kotlin.jvm.functions.Function0<Unit> function0, String str, EnumC68191p enumC68191p, Modifier modifier) {
            super(2);
            this.f304639d = iconData;
            this.f304640e = interfaceC53449i1;
            this.f304641f = i14;
            this.f304642g = function0;
            this.f304643h = str;
            this.f304644i = enumC68191p;
            this.f304645j = modifier;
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
                C3049b.m12472S(1189815403, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputTrailingIcon.<anonymous>.<anonymous> (EGDSTextInput.kt:1057)");
            }
            IconData iconData = this.f304639d;
            C75356c.m236252D(this.f304641f, iconData != null ? iconData.getContentDescription() : null, this.f304642g, this.f304643h, this.f304644i, this.f304645j, this.f304640e.getValue().booleanValue(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304646d;

        /* renamed from: e */
        public final /* synthetic */ String f304647e;

        /* renamed from: f */
        public final /* synthetic */ String f304648f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, String str, String str2) {
            super(1);
            this.f304646d = z14;
            this.f304647e = str;
            this.f304648f = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (!this.f304646d || this.f304647e.length() <= 0) {
                return;
            }
            C77035t.m241632d0(semantics, this.f304648f);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$b0 */
    public static final class b0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: A */
        public final /* synthetic */ int f304649A;

        /* renamed from: B */
        public final /* synthetic */ int f304650B;

        /* renamed from: d */
        public final /* synthetic */ String f304651d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f304652e;

        /* renamed from: f */
        public final /* synthetic */ String f304653f;

        /* renamed from: g */
        public final /* synthetic */ String f304654g;

        /* renamed from: h */
        public final /* synthetic */ String f304655h;

        /* renamed from: i */
        public final /* synthetic */ IconData f304656i;

        /* renamed from: j */
        public final /* synthetic */ IconData f304657j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304658k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304659l;

        /* renamed from: m */
        public final /* synthetic */ String f304660m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304661n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0016l f304662o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f304663p;

        /* renamed from: q */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304664q;

        /* renamed from: r */
        public final /* synthetic */ String f304665r;

        /* renamed from: s */
        public final /* synthetic */ int f304666s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f304667t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f304668u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304669v;

        /* renamed from: w */
        public final /* synthetic */ boolean f304670w;

        /* renamed from: x */
        public final /* synthetic */ String f304671x;

        /* renamed from: y */
        public final /* synthetic */ int f304672y;

        /* renamed from: z */
        public final /* synthetic */ int f304673z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b0(String str, EnumC68191p enumC68191p, String str2, String str3, String str4, IconData iconData, IconData iconData2, boolean z14, boolean z15, String str5, boolean z16, InterfaceC0016l interfaceC0016l, Function1<? super String, Unit> function1, kotlin.jvm.functions.Function0<Unit> function0, String str6, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, boolean z17, String str7, int i15, int i16, int i17, int i18) {
            super(2);
            this.f304651d = str;
            this.f304652e = enumC68191p;
            this.f304653f = str2;
            this.f304654g = str3;
            this.f304655h = str4;
            this.f304656i = iconData;
            this.f304657j = iconData2;
            this.f304658k = z14;
            this.f304659l = z15;
            this.f304660m = str5;
            this.f304661n = z16;
            this.f304662o = interfaceC0016l;
            this.f304663p = function1;
            this.f304664q = function0;
            this.f304665r = str6;
            this.f304666s = i14;
            this.f304667t = c2644v;
            this.f304668u = interfaceC21142b1;
            this.f304669v = function3;
            this.f304670w = z17;
            this.f304671x = str7;
            this.f304672y = i15;
            this.f304673z = i16;
            this.f304649A = i17;
            this.f304650B = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236307q(this.f304651d, this.f304652e, this.f304653f, this.f304654g, this.f304655h, this.f304656i, this.f304657j, this.f304658k, this.f304659l, this.f304660m, this.f304661n, this.f304662o, this.f304663p, this.f304664q, this.f304665r, this.f304666s, this.f304667t, this.f304668u, this.f304669v, this.f304670w, this.f304671x, interfaceC3048a, C53512x1.m167679a(this.f304672y | 1), C53512x1.m167679a(this.f304673z), C53512x1.m167679a(this.f304649A), this.f304650B);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$b1 */
    public static final class b1 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f304674d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f304675e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304676f;

        /* renamed from: g */
        public final /* synthetic */ int f304677g;

        /* renamed from: h */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304678h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68191p f304679i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f304680j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b1(IconData iconData, TextFieldValue textFieldValue, InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, kotlin.jvm.functions.Function0<Unit> function0, EnumC68191p enumC68191p, Modifier modifier) {
            super(2);
            this.f304674d = iconData;
            this.f304675e = textFieldValue;
            this.f304676f = interfaceC53449i1;
            this.f304677g = i14;
            this.f304678h = function0;
            this.f304679i = enumC68191p;
            this.f304680j = modifier;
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
                C3049b.m12472S(-118347906, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputTrailingIcon.<anonymous>.<anonymous> (EGDSTextInput.kt:1094)");
            }
            IconData iconData = this.f304674d;
            C75356c.m236252D(this.f304677g, iconData != null ? iconData.getContentDescription() : null, this.f304678h, this.f304675e.m62133h(), this.f304679i, this.f304680j, this.f304676f.getValue().booleanValue(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$c */
    public static final class c extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304681d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f304681d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0 = this.f304681d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$c0 */
    public static final class c0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304682d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304683e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(boolean z14, kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f304682d = z14;
            this.f304683e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0;
            if (!this.f304682d || (function0 = this.f304683e) == null) {
                return;
            }
            function0.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$c1 */
    public static final class c1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f304684d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304685e;

        /* renamed from: f */
        public final /* synthetic */ boolean f304686f;

        /* renamed from: g */
        public final /* synthetic */ String f304687g;

        /* renamed from: h */
        public final /* synthetic */ String f304688h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c1(C3662g c3662g, boolean z14, boolean z15, String str, String str2) {
            super(1);
            this.f304684d = c3662g;
            this.f304685e = z14;
            this.f304686f = z15;
            this.f304687g = str;
            this.f304688h = str2;
        }

        /* renamed from: a */
        public final void m236320a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f304684d.getStart(), 0.0f, 0.0f, 6, null);
            boolean z14 = !this.f304685e && this.f304686f;
            String str = this.f304687g;
            boolean z15 = str == null || StringsKt.m130339n0(str);
            if (this.f304688h.length() <= 0 && z15 && !z14) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f304684d.getTop(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m236320a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304689d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f304690e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304691f;

        /* renamed from: g */
        public final /* synthetic */ EnumC68191p f304692g;

        /* renamed from: h */
        public final /* synthetic */ String f304693h;

        /* renamed from: i */
        public final /* synthetic */ String f304694i;

        /* renamed from: j */
        public final /* synthetic */ String f304695j;

        /* renamed from: k */
        public final /* synthetic */ IconData f304696k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304697l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304698m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304699n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304700o;

        /* renamed from: p */
        public final /* synthetic */ int f304701p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f304702q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f304703r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304704s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304705t;

        /* renamed from: u */
        public final /* synthetic */ String f304706u;

        /* renamed from: v */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304707v;

        /* renamed from: w */
        public final /* synthetic */ int f304708w;

        /* renamed from: x */
        public final /* synthetic */ int f304709x;

        /* renamed from: y */
        public final /* synthetic */ int f304710y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, TextFieldValue textFieldValue, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, String str5, Function1<? super TextFieldValue, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f304689d = str;
            this.f304690e = textFieldValue;
            this.f304691f = modifier;
            this.f304692g = enumC68191p;
            this.f304693h = str2;
            this.f304694i = str3;
            this.f304695j = str4;
            this.f304696k = iconData;
            this.f304697l = iconData2;
            this.f304698m = z14;
            this.f304699n = z15;
            this.f304700o = z16;
            this.f304701p = i14;
            this.f304702q = c2644v;
            this.f304703r = interfaceC21142b1;
            this.f304704s = function3;
            this.f304705t = function0;
            this.f304706u = str5;
            this.f304707v = function1;
            this.f304708w = i15;
            this.f304709x = i16;
            this.f304710y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236277b(this.f304689d, this.f304690e, this.f304691f, this.f304692g, this.f304693h, this.f304694i, this.f304695j, this.f304696k, this.f304697l, this.f304698m, this.f304699n, this.f304700o, this.f304701p, this.f304702q, this.f304703r, this.f304704s, this.f304705t, this.f304706u, this.f304707v, interfaceC3048a, C53512x1.m167679a(this.f304708w | 1), C53512x1.m167679a(this.f304709x), this.f304710y);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304711d;

        /* renamed from: e */
        public final /* synthetic */ String f304712e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f304713f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304714g;

        /* renamed from: h */
        public final /* synthetic */ String f304715h;

        /* renamed from: i */
        public final /* synthetic */ String f304716i;

        /* renamed from: j */
        public final /* synthetic */ TextFieldValue f304717j;

        /* renamed from: k */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304718k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304719l;

        /* renamed from: m */
        public final /* synthetic */ IconData f304720m;

        /* renamed from: n */
        public final /* synthetic */ IconData f304721n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304722o;

        /* renamed from: p */
        public final /* synthetic */ boolean f304723p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC0016l f304724q;

        /* renamed from: r */
        public final /* synthetic */ boolean f304725r;

        /* renamed from: s */
        public final /* synthetic */ int f304726s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f304727t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f304728u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304729v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(String str, String str2, EnumC68191p enumC68191p, boolean z14, String str3, String str4, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3) {
            super(2);
            this.f304711d = str;
            this.f304712e = str2;
            this.f304713f = enumC68191p;
            this.f304714g = z14;
            this.f304715h = str3;
            this.f304716i = str4;
            this.f304717j = textFieldValue;
            this.f304718k = function1;
            this.f304719l = z15;
            this.f304720m = iconData;
            this.f304721n = iconData2;
            this.f304722o = z16;
            this.f304723p = z17;
            this.f304724q = interfaceC0016l;
            this.f304725r = z18;
            this.f304726s = i14;
            this.f304727t = c2644v;
            this.f304728u = interfaceC21142b1;
            this.f304729v = function3;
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
                C3049b.m12472S(-427785026, i14, -1, "com.expediagroup.egds.components.core.composables.input.TextInput.<anonymous> (EGDSTextInput.kt:584)");
            }
            String str = this.f304711d;
            if (str == null) {
                str = "";
            }
            C75356c.m236311s(this.f304712e, this.f304713f, this.f304714g, this.f304715h, this.f304716i, this.f304717j, this.f304718k, this.f304719l, this.f304720m, this.f304721n, this.f304722o, this.f304723p, this.f304724q, this.f304725r, str, this.f304726s, this.f304727t, this.f304728u, this.f304729v, interfaceC3048a, 0, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$d1 */
    public static final class d1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304730d;

        /* renamed from: e */
        public final /* synthetic */ IconData f304731e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d1(Function1<? super TextFieldValue, Unit> function1, IconData iconData) {
            super(0);
            this.f304730d = function1;
            this.f304731e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f304730d.invoke(new TextFieldValue("", 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null));
            IconData iconData = this.f304731e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$e */
    public static final class e extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final e f304732d = new e();

        public e() {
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

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$e0 */
    public static final class e0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: A */
        public final /* synthetic */ int f304733A;

        /* renamed from: B */
        public final /* synthetic */ int f304734B;

        /* renamed from: d */
        public final /* synthetic */ String f304735d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f304736e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f304737f;

        /* renamed from: g */
        public final /* synthetic */ String f304738g;

        /* renamed from: h */
        public final /* synthetic */ String f304739h;

        /* renamed from: i */
        public final /* synthetic */ IconData f304740i;

        /* renamed from: j */
        public final /* synthetic */ IconData f304741j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304742k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304743l;

        /* renamed from: m */
        public final /* synthetic */ String f304744m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304745n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0016l f304746o;

        /* renamed from: p */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304747p;

        /* renamed from: q */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304748q;

        /* renamed from: r */
        public final /* synthetic */ String f304749r;

        /* renamed from: s */
        public final /* synthetic */ int f304750s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f304751t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f304752u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304753v;

        /* renamed from: w */
        public final /* synthetic */ boolean f304754w;

        /* renamed from: x */
        public final /* synthetic */ String f304755x;

        /* renamed from: y */
        public final /* synthetic */ int f304756y;

        /* renamed from: z */
        public final /* synthetic */ int f304757z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e0(String str, EnumC68191p enumC68191p, TextFieldValue textFieldValue, String str2, String str3, IconData iconData, IconData iconData2, boolean z14, boolean z15, String str4, boolean z16, InterfaceC0016l interfaceC0016l, Function1<? super TextFieldValue, Unit> function1, kotlin.jvm.functions.Function0<Unit> function0, String str5, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, boolean z17, String str6, int i15, int i16, int i17, int i18) {
            super(2);
            this.f304735d = str;
            this.f304736e = enumC68191p;
            this.f304737f = textFieldValue;
            this.f304738g = str2;
            this.f304739h = str3;
            this.f304740i = iconData;
            this.f304741j = iconData2;
            this.f304742k = z14;
            this.f304743l = z15;
            this.f304744m = str4;
            this.f304745n = z16;
            this.f304746o = interfaceC0016l;
            this.f304747p = function1;
            this.f304748q = function0;
            this.f304749r = str5;
            this.f304750s = i14;
            this.f304751t = c2644v;
            this.f304752u = interfaceC21142b1;
            this.f304753v = function3;
            this.f304754w = z17;
            this.f304755x = str6;
            this.f304756y = i15;
            this.f304757z = i16;
            this.f304733A = i17;
            this.f304734B = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236305p(this.f304735d, this.f304736e, this.f304737f, this.f304738g, this.f304739h, this.f304740i, this.f304741j, this.f304742k, this.f304743l, this.f304744m, this.f304745n, this.f304746o, this.f304747p, this.f304748q, this.f304749r, this.f304750s, this.f304751t, this.f304752u, this.f304753v, this.f304754w, this.f304755x, interfaceC3048a, C53512x1.m167679a(this.f304756y | 1), C53512x1.m167679a(this.f304757z), C53512x1.m167679a(this.f304733A), this.f304734B);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$e1 */
    public static final class e1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304758d;

        /* renamed from: e */
        public final /* synthetic */ IconData f304759e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e1(InterfaceC53449i1<Boolean> interfaceC53449i1, IconData iconData) {
            super(0);
            this.f304758d = interfaceC53449i1;
            this.f304759e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f304758d.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            IconData iconData = this.f304759e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$f */
    public static final class f extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f304760d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f304761e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC53449i1<String> interfaceC53449i1, Function1<? super String, Unit> function1) {
            super(1);
            this.f304760d = interfaceC53449i1;
            this.f304761e = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f304760d.setValue(it);
            this.f304761e.invoke(it);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$f0 */
    public static final class f0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304762d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304763e;

        /* renamed from: f */
        public final /* synthetic */ String f304764f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(boolean z14, boolean z15, String str) {
            super(1);
            this.f304762d = z14;
            this.f304763e = z15;
            this.f304764f = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f304762d && this.f304763e) {
                C77035t.m241675z(semantics);
            }
            C77035t.m241666u0(semantics, "EGDSTextInputContainer");
            String str = this.f304764f;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ua3.c$f1 */
    public static final class f1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f304765d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f1(IconData iconData) {
            super(0);
            this.f304765d = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            IconData iconData = this.f304765d;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304766d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304767e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f304768f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f304769g;

        /* renamed from: h */
        public final /* synthetic */ String f304770h;

        /* renamed from: i */
        public final /* synthetic */ String f304771i;

        /* renamed from: j */
        public final /* synthetic */ String f304772j;

        /* renamed from: k */
        public final /* synthetic */ IconData f304773k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304774l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304775m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304776n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304777o;

        /* renamed from: p */
        public final /* synthetic */ int f304778p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f304779q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f304780r;

        /* renamed from: s */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304781s;

        /* renamed from: t */
        public final /* synthetic */ Function1<String, Unit> f304782t;

        /* renamed from: u */
        public final /* synthetic */ int f304783u;

        /* renamed from: v */
        public final /* synthetic */ int f304784v;

        /* renamed from: w */
        public final /* synthetic */ int f304785w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(String str, Modifier modifier, EnumC68191p enumC68191p, InterfaceC53449i1<String> interfaceC53449i1, String str2, String str3, String str4, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f304766d = str;
            this.f304767e = modifier;
            this.f304768f = enumC68191p;
            this.f304769g = interfaceC53449i1;
            this.f304770h = str2;
            this.f304771i = str3;
            this.f304772j = str4;
            this.f304773k = iconData;
            this.f304774l = iconData2;
            this.f304775m = z14;
            this.f304776n = z15;
            this.f304777o = z16;
            this.f304778p = i14;
            this.f304779q = c2644v;
            this.f304780r = interfaceC21142b1;
            this.f304781s = function0;
            this.f304782t = function1;
            this.f304783u = i15;
            this.f304784v = i16;
            this.f304785w = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236279c(this.f304766d, this.f304767e, this.f304768f, this.f304769g, this.f304770h, this.f304771i, this.f304772j, this.f304773k, this.f304774l, this.f304775m, this.f304776n, this.f304777o, this.f304778p, this.f304779q, this.f304780r, this.f304781s, this.f304782t, interfaceC3048a, C53512x1.m167679a(this.f304783u | 1), C53512x1.m167679a(this.f304784v), this.f304785w);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$g0 */
    public static final class g0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304786d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304787e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304788f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f304789g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304790h;

        /* renamed from: i */
        public final /* synthetic */ boolean f304791i;

        /* renamed from: j */
        public final /* synthetic */ String f304792j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304793k;

        /* renamed from: l */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304794l;

        /* renamed from: m */
        public final /* synthetic */ String f304795m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304796n;

        /* renamed from: o */
        public final /* synthetic */ int f304797o;

        /* renamed from: p */
        public final /* synthetic */ int f304798p;

        /* renamed from: q */
        public final /* synthetic */ int f304799q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g0(boolean z14, boolean z15, Modifier modifier, InterfaceC0016l interfaceC0016l, boolean z16, boolean z17, String str, boolean z18, kotlin.jvm.functions.Function0<Unit> function0, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f304786d = z14;
            this.f304787e = z15;
            this.f304788f = modifier;
            this.f304789g = interfaceC0016l;
            this.f304790h = z16;
            this.f304791i = z17;
            this.f304792j = str;
            this.f304793k = z18;
            this.f304794l = function0;
            this.f304795m = str2;
            this.f304796n = function2;
            this.f304797o = i14;
            this.f304798p = i15;
            this.f304799q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236309r(this.f304786d, this.f304787e, this.f304788f, this.f304789g, this.f304790h, this.f304791i, this.f304792j, this.f304793k, this.f304794l, this.f304795m, this.f304796n, interfaceC3048a, C53512x1.m167679a(this.f304797o | 1), C53512x1.m167679a(this.f304798p), this.f304799q);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$g1 */
    public static final class g1 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304800d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g1(boolean z14) {
            super(1);
            this.f304800d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f304800d) {
                C77035t.m241675z(semantics);
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$h */
    public static final class h extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final h f304801d = new h();

        public h() {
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

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$h0 */
    public static final class h0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304802d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304803e;

        /* renamed from: f */
        public final /* synthetic */ Context f304804f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304805g;

        /* renamed from: h */
        public final /* synthetic */ String f304806h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304807i;

        /* renamed from: j */
        public final /* synthetic */ String f304808j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h0(String str, boolean z14, Context context, boolean z15, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3) {
            super(1);
            this.f304802d = str;
            this.f304803e = z14;
            this.f304804f = context;
            this.f304805g = z15;
            this.f304806h = str2;
            this.f304807i = interfaceC53449i1;
            this.f304808j = str3;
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
            C53929e.f216213a.m168950c(semantics, this.f304802d);
            C75359f.m236363k(semantics, this.f304803e, this.f304804f);
            if (this.f304805g) {
                C77035t.m241675z(semantics);
            }
            if (!StringsKt.m130339n0(this.f304806h)) {
                C77035t.m241653o(semantics, this.f304806h);
            }
            if (this.f304807i.getValue().booleanValue()) {
                C77035t.m241613O(semantics);
            }
            if (this.f304808j.length() > 0) {
                C77035t.m241632d0(semantics, this.f304808j);
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$h1 */
    public static final class h1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f304809d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h1(C3662g c3662g) {
            super(1);
            this.f304809d = c3662g;
        }

        /* renamed from: a */
        public final void m236321a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f304809d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f304809d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m236321a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304810d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304811e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f304812f;

        /* renamed from: g */
        public final /* synthetic */ String f304813g;

        /* renamed from: h */
        public final /* synthetic */ String f304814h;

        /* renamed from: i */
        public final /* synthetic */ String f304815i;

        /* renamed from: j */
        public final /* synthetic */ String f304816j;

        /* renamed from: k */
        public final /* synthetic */ IconData f304817k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304818l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304819m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304820n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304821o;

        /* renamed from: p */
        public final /* synthetic */ int f304822p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f304823q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f304824r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304825s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304826t;

        /* renamed from: u */
        public final /* synthetic */ Function1<String, Unit> f304827u;

        /* renamed from: v */
        public final /* synthetic */ int f304828v;

        /* renamed from: w */
        public final /* synthetic */ int f304829w;

        /* renamed from: x */
        public final /* synthetic */ int f304830x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, String str5, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f304810d = str;
            this.f304811e = modifier;
            this.f304812f = enumC68191p;
            this.f304813g = str2;
            this.f304814h = str3;
            this.f304815i = str4;
            this.f304816j = str5;
            this.f304817k = iconData;
            this.f304818l = iconData2;
            this.f304819m = z14;
            this.f304820n = z15;
            this.f304821o = z16;
            this.f304822p = i14;
            this.f304823q = c2644v;
            this.f304824r = interfaceC21142b1;
            this.f304825s = function3;
            this.f304826t = function0;
            this.f304827u = function1;
            this.f304828v = i15;
            this.f304829w = i16;
            this.f304830x = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236281d(this.f304810d, this.f304811e, this.f304812f, this.f304813g, this.f304814h, this.f304815i, this.f304816j, this.f304817k, this.f304818l, this.f304819m, this.f304820n, this.f304821o, this.f304822p, this.f304823q, this.f304824r, this.f304825s, this.f304826t, this.f304827u, interfaceC3048a, C53512x1.m167679a(this.f304828v | 1), C53512x1.m167679a(this.f304829w), this.f304830x);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ua3.c$i0 */
    public static final class i0 extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f304831d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f304832e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f304833f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<C42759h> interfaceC53449i12) {
            super(1);
            this.f304831d = interfaceC42755d;
            this.f304832e = interfaceC53449i1;
            this.f304833f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m236322a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C75356c.m236315v(this.f304832e, it.getLayoutInput().getText().length());
            C75356c.m236317x(this.f304833f, this.f304831d.mo6764w(C42769r.m134846g(it.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m236322a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$i1 */
    public static final class i1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f304834d;

        /* renamed from: e */
        public final /* synthetic */ IconData f304835e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i1(Function1<? super String, Unit> function1, IconData iconData) {
            super(0);
            this.f304834d = function1;
            this.f304835e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f304834d.invoke("");
            IconData iconData = this.f304835e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$j */
    public static final class j extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final j f304836d = new j();

        public j() {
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

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$j0, reason: from Kotlin metadata */
    public static final class Function0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f304837d;

        /* renamed from: e */
        public final /* synthetic */ String f304838e;

        /* renamed from: f */
        public final /* synthetic */ String f304839f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304840g;

        /* renamed from: h */
        public final /* synthetic */ String f304841h;

        /* renamed from: i */
        public final /* synthetic */ IconData f304842i;

        /* renamed from: j */
        public final /* synthetic */ IconData f304843j;

        /* renamed from: k */
        public final /* synthetic */ String f304844k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304845l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304846m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304847n;

        /* renamed from: o */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304848o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f304849p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Integer> f304850q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f304851r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Function0(EnumC68191p enumC68191p, String str, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3, IconData iconData, IconData iconData2, String str4, boolean z14, boolean z15, boolean z16, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super String, Unit> function1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<C42759h> interfaceC53449i13) {
            super(3);
            this.f304837d = enumC68191p;
            this.f304838e = str;
            this.f304839f = str2;
            this.f304840g = interfaceC53449i1;
            this.f304841h = str3;
            this.f304842i = iconData;
            this.f304843j = iconData2;
            this.f304844k = str4;
            this.f304845l = z14;
            this.f304846m = z15;
            this.f304847n = z16;
            this.f304848o = function3;
            this.f304849p = function1;
            this.f304850q = interfaceC53449i12;
            this.f304851r = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m236323a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(861063133, i15, -1, "com.expediagroup.egds.components.core.composables.input.TextInputField.<anonymous> (EGDSTextInput.kt:657)");
            }
            C75356c.m236293j(this.f304837d, this.f304838e, this.f304839f, this.f304840g, this.f304841h, this.f304842i, this.f304843j, this.f304844k, this.f304845l, this.f304846m, this.f304847n, C75356c.m236314u(this.f304850q), C75356c.m236316w(this.f304851r), this.f304848o, this.f304849p, innerTextField, interfaceC3048a, 3072, (i15 << 15) & 458752, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m236323a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$j1 */
    public static final class j1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304852d;

        /* renamed from: e */
        public final /* synthetic */ IconData f304853e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j1(InterfaceC53449i1<Boolean> interfaceC53449i1, IconData iconData) {
            super(0);
            this.f304852d = interfaceC53449i1;
            this.f304853e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f304852d.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            IconData iconData = this.f304853e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304854d;

        /* renamed from: e */
        public final /* synthetic */ String f304855e;

        /* renamed from: f */
        public final /* synthetic */ String f304856f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z14, String str, String str2) {
            super(1);
            this.f304854d = z14;
            this.f304855e = str;
            this.f304856f = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (!this.f304854d || this.f304855e.length() <= 0) {
                return;
            }
            C77035t.m241632d0(semantics, this.f304856f);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$k0 */
    public static final class k0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304857d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f304858e;

        /* renamed from: f */
        public final /* synthetic */ boolean f304859f;

        /* renamed from: g */
        public final /* synthetic */ String f304860g;

        /* renamed from: h */
        public final /* synthetic */ String f304861h;

        /* renamed from: i */
        public final /* synthetic */ String f304862i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f304863j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304864k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304865l;

        /* renamed from: m */
        public final /* synthetic */ IconData f304866m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304867n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304868o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f304869p;

        /* renamed from: q */
        public final /* synthetic */ boolean f304870q;

        /* renamed from: r */
        public final /* synthetic */ String f304871r;

        /* renamed from: s */
        public final /* synthetic */ int f304872s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f304873t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f304874u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304875v;

        /* renamed from: w */
        public final /* synthetic */ int f304876w;

        /* renamed from: x */
        public final /* synthetic */ int f304877x;

        /* renamed from: y */
        public final /* synthetic */ int f304878y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k0(String str, EnumC68191p enumC68191p, boolean z14, String str2, String str3, String str4, Function1<? super String, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, String str5, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f304857d = str;
            this.f304858e = enumC68191p;
            this.f304859f = z14;
            this.f304860g = str2;
            this.f304861h = str3;
            this.f304862i = str4;
            this.f304863j = function1;
            this.f304864k = z15;
            this.f304865l = iconData;
            this.f304866m = iconData2;
            this.f304867n = z16;
            this.f304868o = z17;
            this.f304869p = interfaceC0016l;
            this.f304870q = z18;
            this.f304871r = str5;
            this.f304872s = i14;
            this.f304873t = c2644v;
            this.f304874u = interfaceC21142b1;
            this.f304875v = function3;
            this.f304876w = i15;
            this.f304877x = i16;
            this.f304878y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236313t(this.f304857d, this.f304858e, this.f304859f, this.f304860g, this.f304861h, this.f304862i, this.f304863j, this.f304864k, this.f304865l, this.f304866m, this.f304867n, this.f304868o, this.f304869p, this.f304870q, this.f304871r, this.f304872s, this.f304873t, this.f304874u, this.f304875v, interfaceC3048a, C53512x1.m167679a(this.f304876w | 1), C53512x1.m167679a(this.f304877x), this.f304878y);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ua3.c$k1 */
    public static final class k1 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f304879d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k1(IconData iconData) {
            super(0);
            this.f304879d = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            IconData iconData = this.f304879d;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$l */
    public static final class l extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304880d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f304880d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0 = this.f304880d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$l0 */
    public static final class l0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f304881d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304882e;

        /* renamed from: f */
        public final /* synthetic */ Context f304883f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304884g;

        /* renamed from: h */
        public final /* synthetic */ String f304885h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304886i;

        /* renamed from: j */
        public final /* synthetic */ String f304887j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(TextFieldValue textFieldValue, boolean z14, Context context, boolean z15, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, String str2) {
            super(1);
            this.f304881d = textFieldValue;
            this.f304882e = z14;
            this.f304883f = context;
            this.f304884g = z15;
            this.f304885h = str;
            this.f304886i = interfaceC53449i1;
            this.f304887j = str2;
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
            C53929e.f216213a.m168950c(semantics, this.f304881d.m62133h());
            C75359f.m236363k(semantics, this.f304882e, this.f304883f);
            if (this.f304884g) {
                C77035t.m241675z(semantics);
            }
            if (!StringsKt.m130339n0(this.f304885h)) {
                C77035t.m241653o(semantics, this.f304885h);
            }
            if (this.f304886i.getValue().booleanValue()) {
                C77035t.m241613O(semantics);
            }
            if (this.f304887j.length() > 0) {
                C77035t.m241632d0(semantics, this.f304887j);
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final m f304888d = new m();

        public m() {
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
            C77035t.m241666u0(semantics, "EGDSTextInputError");
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ua3.c$m0 */
    public static final class m0 extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f304889d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f304890e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f304891f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m0(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<C42759h> interfaceC53449i12) {
            super(1);
            this.f304889d = interfaceC42755d;
            this.f304890e = interfaceC53449i1;
            this.f304891f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m236324a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C75356c.m236319z(this.f304890e, it.getLayoutInput().getText().length());
            C75356c.m236250B(this.f304891f, this.f304889d.mo6764w(C42769r.m134846g(it.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m236324a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304892d;

        /* renamed from: e */
        public final /* synthetic */ int f304893e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, int i14) {
            super(2);
            this.f304892d = str;
            this.f304893e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236287g(this.f304892d, interfaceC3048a, C53512x1.m167679a(this.f304893e | 1));
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$n0, reason: from Kotlin metadata and case insensitive filesystem */
    public static final class C90454n0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f304894d;

        /* renamed from: e */
        public final /* synthetic */ String f304895e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f304896f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304897g;

        /* renamed from: h */
        public final /* synthetic */ String f304898h;

        /* renamed from: i */
        public final /* synthetic */ IconData f304899i;

        /* renamed from: j */
        public final /* synthetic */ IconData f304900j;

        /* renamed from: k */
        public final /* synthetic */ String f304901k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304902l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304903m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304904n;

        /* renamed from: o */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304905o;

        /* renamed from: p */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304906p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Integer> f304907q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f304908r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C90454n0(EnumC68191p enumC68191p, String str, TextFieldValue textFieldValue, InterfaceC53449i1<Boolean> interfaceC53449i1, String str2, IconData iconData, IconData iconData2, String str3, boolean z14, boolean z15, boolean z16, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super TextFieldValue, Unit> function1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<C42759h> interfaceC53449i13) {
            super(3);
            this.f304894d = enumC68191p;
            this.f304895e = str;
            this.f304896f = textFieldValue;
            this.f304897g = interfaceC53449i1;
            this.f304898h = str2;
            this.f304899i = iconData;
            this.f304900j = iconData2;
            this.f304901k = str3;
            this.f304902l = z14;
            this.f304903m = z15;
            this.f304904n = z16;
            this.f304905o = function3;
            this.f304906p = function1;
            this.f304907q = interfaceC53449i12;
            this.f304908r = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m236325a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1257370896, i15, -1, "com.expediagroup.egds.components.core.composables.input.TextInputField.<anonymous> (EGDSTextInput.kt:750)");
            }
            C75356c.m236291i(this.f304894d, this.f304895e, this.f304896f, this.f304897g, this.f304898h, this.f304899i, this.f304900j, this.f304901k, this.f304902l, this.f304903m, this.f304904n, C75356c.m236318y(this.f304907q), C75356c.m236249A(this.f304908r), this.f304905o, this.f304906p, innerTextField, interfaceC3048a, 3072, (i15 << 15) & 458752, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m236325a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final o f304909d = new o();

        public o() {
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

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$o0 */
    public static final class o0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304910d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f304911e;

        /* renamed from: f */
        public final /* synthetic */ boolean f304912f;

        /* renamed from: g */
        public final /* synthetic */ String f304913g;

        /* renamed from: h */
        public final /* synthetic */ String f304914h;

        /* renamed from: i */
        public final /* synthetic */ TextFieldValue f304915i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304916j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304917k;

        /* renamed from: l */
        public final /* synthetic */ IconData f304918l;

        /* renamed from: m */
        public final /* synthetic */ IconData f304919m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304920n;

        /* renamed from: o */
        public final /* synthetic */ boolean f304921o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f304922p;

        /* renamed from: q */
        public final /* synthetic */ boolean f304923q;

        /* renamed from: r */
        public final /* synthetic */ String f304924r;

        /* renamed from: s */
        public final /* synthetic */ int f304925s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f304926t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f304927u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304928v;

        /* renamed from: w */
        public final /* synthetic */ int f304929w;

        /* renamed from: x */
        public final /* synthetic */ int f304930x;

        /* renamed from: y */
        public final /* synthetic */ int f304931y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o0(String str, EnumC68191p enumC68191p, boolean z14, String str2, String str3, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, String str4, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f304910d = str;
            this.f304911e = enumC68191p;
            this.f304912f = z14;
            this.f304913g = str2;
            this.f304914h = str3;
            this.f304915i = textFieldValue;
            this.f304916j = function1;
            this.f304917k = z15;
            this.f304918l = iconData;
            this.f304919m = iconData2;
            this.f304920n = z16;
            this.f304921o = z17;
            this.f304922p = interfaceC0016l;
            this.f304923q = z18;
            this.f304924r = str4;
            this.f304925s = i14;
            this.f304926t = c2644v;
            this.f304927u = interfaceC21142b1;
            this.f304928v = function3;
            this.f304929w = i15;
            this.f304930x = i16;
            this.f304931y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236311s(this.f304910d, this.f304911e, this.f304912f, this.f304913g, this.f304914h, this.f304915i, this.f304916j, this.f304917k, this.f304918l, this.f304919m, this.f304920n, this.f304921o, this.f304922p, this.f304923q, this.f304924r, this.f304925s, this.f304926t, this.f304927u, this.f304928v, interfaceC3048a, C53512x1.m167679a(this.f304929w | 1), C53512x1.m167679a(this.f304930x), this.f304931y);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304932d;

        /* renamed from: e */
        public final /* synthetic */ int f304933e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, int i14) {
            super(2);
            this.f304932d = str;
            this.f304933e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236289h(this.f304932d, interfaceC3048a, C53512x1.m167679a(this.f304933e | 1));
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$p0 */
    public static final class p0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304934d;

        /* renamed from: e */
        public final /* synthetic */ String f304935e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p0(kotlin.jvm.functions.Function0<Unit> function0, String str) {
            super(1);
            this.f304934d = function0;
            this.f304935e = str;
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
            C77035t.m241654o0(semantics, this.f304934d != null ? C77024i.INSTANCE.m241445a() : C77024i.INSTANCE.m241448d());
            String str = this.f304935e;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$q */
    public static final class q extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f304936d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f304937e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            super(1);
            this.f304936d = interfaceC42755d;
            this.f304937e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m236326a(long j14) {
            C75356c.m236297l(this.f304937e, this.f304936d.mo6764w(C42769r.m134846g(j14)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m236326a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$q0 */
    public static final class q0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final q0 f304938d = new q0();

        public q0() {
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

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f304939d;

        /* renamed from: e */
        public final /* synthetic */ String f304940e;

        /* renamed from: f */
        public final /* synthetic */ String f304941f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304942g;

        /* renamed from: h */
        public final /* synthetic */ String f304943h;

        /* renamed from: i */
        public final /* synthetic */ IconData f304944i;

        /* renamed from: j */
        public final /* synthetic */ IconData f304945j;

        /* renamed from: k */
        public final /* synthetic */ String f304946k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304947l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304948m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304949n;

        /* renamed from: o */
        public final /* synthetic */ int f304950o;

        /* renamed from: p */
        public final /* synthetic */ float f304951p;

        /* renamed from: q */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304952q;

        /* renamed from: r */
        public final /* synthetic */ Function1<String, Unit> f304953r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304954s;

        /* renamed from: t */
        public final /* synthetic */ int f304955t;

        /* renamed from: u */
        public final /* synthetic */ int f304956u;

        /* renamed from: v */
        public final /* synthetic */ int f304957v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(EnumC68191p enumC68191p, String str, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3, IconData iconData, IconData iconData2, String str4, boolean z14, boolean z15, boolean z16, int i14, float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super String, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16, int i17) {
            super(2);
            this.f304939d = enumC68191p;
            this.f304940e = str;
            this.f304941f = str2;
            this.f304942g = interfaceC53449i1;
            this.f304943h = str3;
            this.f304944i = iconData;
            this.f304945j = iconData2;
            this.f304946k = str4;
            this.f304947l = z14;
            this.f304948m = z15;
            this.f304949n = z16;
            this.f304950o = i14;
            this.f304951p = f14;
            this.f304952q = function3;
            this.f304953r = function1;
            this.f304954s = function2;
            this.f304955t = i15;
            this.f304956u = i16;
            this.f304957v = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236293j(this.f304939d, this.f304940e, this.f304941f, this.f304942g, this.f304943h, this.f304944i, this.f304945j, this.f304946k, this.f304947l, this.f304948m, this.f304949n, this.f304950o, this.f304951p, this.f304952q, this.f304953r, this.f304954s, interfaceC3048a, C53512x1.m167679a(this.f304955t | 1), C53512x1.m167679a(this.f304956u), this.f304957v);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$r0 */
    public static final class r0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f304958d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304959e;

        /* renamed from: f */
        public final /* synthetic */ int f304960f;

        /* renamed from: g */
        public final /* synthetic */ String f304961g;

        /* renamed from: h */
        public final /* synthetic */ int f304962h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r0(Modifier modifier, kotlin.jvm.functions.Function0<Unit> function0, int i14, String str, int i15) {
            super(2);
            this.f304958d = modifier;
            this.f304959e = function0;
            this.f304960f = i14;
            this.f304961g = str;
            this.f304962h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236251C(this.f304958d, this.f304959e, this.f304960f, this.f304961g, interfaceC3048a, C53512x1.m167679a(this.f304962h | 1));
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$s */
    public static final class s extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f304963d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f304964e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            super(1);
            this.f304963d = interfaceC42755d;
            this.f304964e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m236327a(long j14) {
            C75356c.m236301n(this.f304964e, this.f304963d.mo6764w(C42769r.m134846g(j14)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m236327a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$s0 */
    public static final class s0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f304965d;

        /* renamed from: e */
        public final /* synthetic */ String f304966e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f304967f;

        /* renamed from: g */
        public final /* synthetic */ String f304968g;

        /* renamed from: h */
        public final /* synthetic */ EnumC68191p f304969h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f304970i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304971j;

        /* renamed from: k */
        public final /* synthetic */ int f304972k;

        /* renamed from: l */
        public final /* synthetic */ int f304973l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(int i14, String str, kotlin.jvm.functions.Function0<Unit> function0, String str2, EnumC68191p enumC68191p, Modifier modifier, boolean z14, int i15, int i16) {
            super(2);
            this.f304965d = i14;
            this.f304966e = str;
            this.f304967f = function0;
            this.f304968g = str2;
            this.f304969h = enumC68191p;
            this.f304970i = modifier;
            this.f304971j = z14;
            this.f304972k = i15;
            this.f304973l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C75356c.m236252D(this.f304965d, this.f304966e, this.f304967f, this.f304968g, this.f304969h, this.f304970i, this.f304971j, interfaceC3048a, C53512x1.m167679a(this.f304972k | 1), this.f304973l);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f304974d;

        /* renamed from: e */
        public final /* synthetic */ String f304975e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f304976f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f304977g;

        /* renamed from: h */
        public final /* synthetic */ String f304978h;

        /* renamed from: i */
        public final /* synthetic */ IconData f304979i;

        /* renamed from: j */
        public final /* synthetic */ IconData f304980j;

        /* renamed from: k */
        public final /* synthetic */ String f304981k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304982l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304983m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304984n;

        /* renamed from: o */
        public final /* synthetic */ int f304985o;

        /* renamed from: p */
        public final /* synthetic */ float f304986p;

        /* renamed from: q */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f304987q;

        /* renamed from: r */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f304988r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304989s;

        /* renamed from: t */
        public final /* synthetic */ int f304990t;

        /* renamed from: u */
        public final /* synthetic */ int f304991u;

        /* renamed from: v */
        public final /* synthetic */ int f304992v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(EnumC68191p enumC68191p, String str, TextFieldValue textFieldValue, InterfaceC53449i1<Boolean> interfaceC53449i1, String str2, IconData iconData, IconData iconData2, String str3, boolean z14, boolean z15, boolean z16, int i14, float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super TextFieldValue, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16, int i17) {
            super(2);
            this.f304974d = enumC68191p;
            this.f304975e = str;
            this.f304976f = textFieldValue;
            this.f304977g = interfaceC53449i1;
            this.f304978h = str2;
            this.f304979i = iconData;
            this.f304980j = iconData2;
            this.f304981k = str3;
            this.f304982l = z14;
            this.f304983m = z15;
            this.f304984n = z16;
            this.f304985o = i14;
            this.f304986p = f14;
            this.f304987q = function3;
            this.f304988r = function1;
            this.f304989s = function2;
            this.f304990t = i15;
            this.f304991u = i16;
            this.f304992v = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236291i(this.f304974d, this.f304975e, this.f304976f, this.f304977g, this.f304978h, this.f304979i, this.f304980j, this.f304981k, this.f304982l, this.f304983m, this.f304984n, this.f304985o, this.f304986p, this.f304987q, this.f304988r, this.f304989s, interfaceC3048a, C53512x1.m167679a(this.f304990t | 1), C53512x1.m167679a(this.f304991u), this.f304992v);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$t0 */
    public static final class t0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final t0 f304993d = new t0();

        public t0() {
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
    /* renamed from: ua3.c$u */
    public static final class u extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f304994d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(C3673l0 c3673l0) {
            super(1);
            this.f304994d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f304994d);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$u0 */
    public static final class u0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f304995d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u0(String str) {
            super(1);
            this.f304995d = str;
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
            String str = this.f304995d;
            if (str != null) {
                C77035t.m241632d0(clearAndSetSemantics, str);
            }
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTextInputTrailingIconContainer");
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ua3.c$v */
    public static final class v extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f304996d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f304997e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f304998f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304999g;

        /* renamed from: h */
        public final /* synthetic */ String f305000h;

        /* renamed from: i */
        public final /* synthetic */ boolean f305001i;

        /* renamed from: j */
        public final /* synthetic */ String f305002j;

        /* renamed from: k */
        public final /* synthetic */ int f305003k;

        /* renamed from: l */
        public final /* synthetic */ String f305004l;

        /* renamed from: m */
        public final /* synthetic */ boolean f305005m;

        /* renamed from: n */
        public final /* synthetic */ int f305006n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC42755d f305007o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f305008p;

        /* renamed from: q */
        public final /* synthetic */ float f305009q;

        /* renamed from: r */
        public final /* synthetic */ Function3 f305010r;

        /* renamed from: s */
        public final /* synthetic */ int f305011s;

        /* renamed from: t */
        public final /* synthetic */ Function2 f305012t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, boolean z14, String str, boolean z15, String str2, int i15, String str3, boolean z16, int i16, InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, float f14, Function3 function3, int i17, Function2 function2) {
            super(2);
            this.f304997e = constraintLayoutScope;
            this.f304998f = function0;
            this.f304999g = z14;
            this.f305000h = str;
            this.f305001i = z15;
            this.f305002j = str2;
            this.f305003k = i15;
            this.f305004l = str3;
            this.f305005m = z16;
            this.f305006n = i16;
            this.f305007o = interfaceC42755d;
            this.f305008p = interfaceC53449i1;
            this.f305009q = f14;
            this.f305010r = function3;
            this.f305011s = i17;
            this.f305012t = function2;
            this.f304996d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Function3 function3;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f304997e.getHelpersHashCode();
            this.f304997e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f304997e;
            interfaceC3048a.mo12271u(-823413665);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            boolean z14 = this.f304999g;
            String str = this.f305000h;
            boolean z15 = this.f305001i;
            String str2 = this.f305002j;
            int i15 = ConstraintLayoutScope.f20191i;
            int i16 = this.f305003k;
            Modifier modifierM236302n0 = C75356c.m236302n0(constraintLayoutScope, c3662gM15583a, c3662gM15585c, z14, str, z15, str2, interfaceC3048a, ((i16 << 6) & 3670016) | i15 | 8 | ((i16 >> 15) & 7168) | ((i16 << 6) & 57344) | ((i16 >> 12) & 458752), 0);
            String str3 = this.f305004l;
            String str4 = this.f305000h;
            boolean z16 = this.f304999g;
            boolean z17 = this.f305005m;
            boolean z18 = this.f305001i;
            String str5 = this.f305002j;
            int i17 = this.f305003k;
            C75356c.m236303o(str3, str4, z16, modifierM236302n0, z17, z18, str5, interfaceC3048a, ((this.f305006n << 12) & 57344) | ((i17 >> 3) & 14) | ((i17 >> 3) & 112) | ((i17 >> 18) & 896) | ((i17 >> 12) & 458752) | ((i17 << 6) & 3670016), 0);
            Modifier modifierM236292i0 = C75356c.m236292i0(constraintLayoutScope, c3662gM15585c, c3662gM15583a, interfaceC3048a, i15 | 8);
            interfaceC3048a.mo12271u(-857821948);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f305007o);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new q(this.f305007o, this.f305008p);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM236292i0, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14163a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            if (C42759h.m134761m(this.f305009q, C75356c.m236295k(this.f305008p)) > 0 && (function3 = this.f305010r) != null) {
                function3.invoke(Integer.valueOf(this.f305011s), C42759h.m134760k(this.f305009q), C42759h.m134760k(C75356c.m236295k(this.f305008p)));
            }
            this.f305012t.invoke(interfaceC3048a, Integer.valueOf((this.f305006n >> 15) & 14));
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-857807935);
            if (this.f305002j.length() > 0 && this.f305000h.length() == 0 && this.f305004l.length() > 0) {
                C75359f.m236356d(this.f305002j, C75356c.m236306p0(constraintLayoutScope, this.f305001i, c3662gM15584b, c3662gM15583a, interfaceC3048a, i15 | 8 | ((this.f305003k >> 24) & 112)), 1, C33529t.INSTANCE.m99604b(), interfaceC3048a, ((this.f305003k >> 12) & 14) | 3456, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f304997e.getHelpersHashCode() != helpersHashCode) {
                this.f304998f.invoke();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$v0 */
    public static final class v0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final v0 f305013d = new v0();

        public v0() {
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
    /* renamed from: ua3.c$w */
    public static final class w extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f305014d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(C3673l0 c3673l0) {
            super(1);
            this.f305014d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f305014d);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$w0 */
    public static final class w0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305015d;

        /* renamed from: e */
        public final /* synthetic */ int f305016e;

        /* renamed from: f */
        public final /* synthetic */ int f305017f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w0(String str, int i14, int i15) {
            super(2);
            this.f305015d = str;
            this.f305016e = i14;
            this.f305017f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236253E(this.f305015d, this.f305016e, interfaceC3048a, C53512x1.m167679a(this.f305017f | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ua3.c$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f305018d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f305019e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f305020f;

        /* renamed from: g */
        public final /* synthetic */ TextFieldValue f305021g;

        /* renamed from: h */
        public final /* synthetic */ boolean f305022h;

        /* renamed from: i */
        public final /* synthetic */ boolean f305023i;

        /* renamed from: j */
        public final /* synthetic */ String f305024j;

        /* renamed from: k */
        public final /* synthetic */ int f305025k;

        /* renamed from: l */
        public final /* synthetic */ String f305026l;

        /* renamed from: m */
        public final /* synthetic */ boolean f305027m;

        /* renamed from: n */
        public final /* synthetic */ int f305028n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC42755d f305029o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f305030p;

        /* renamed from: q */
        public final /* synthetic */ float f305031q;

        /* renamed from: r */
        public final /* synthetic */ Function3 f305032r;

        /* renamed from: s */
        public final /* synthetic */ int f305033s;

        /* renamed from: t */
        public final /* synthetic */ Function2 f305034t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, TextFieldValue textFieldValue, boolean z14, boolean z15, String str, int i15, String str2, boolean z16, int i16, InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, float f14, Function3 function3, int i17, Function2 function2) {
            super(2);
            this.f305019e = constraintLayoutScope;
            this.f305020f = function0;
            this.f305021g = textFieldValue;
            this.f305022h = z14;
            this.f305023i = z15;
            this.f305024j = str;
            this.f305025k = i15;
            this.f305026l = str2;
            this.f305027m = z16;
            this.f305028n = i16;
            this.f305029o = interfaceC42755d;
            this.f305030p = interfaceC53449i1;
            this.f305031q = f14;
            this.f305032r = function3;
            this.f305033s = i17;
            this.f305034t = function2;
            this.f305018d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Function3 function3;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f305019e.getHelpersHashCode();
            this.f305019e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f305019e;
            interfaceC3048a.mo12271u(-820256656);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            String strM62133h = this.f305021g.m62133h();
            String strM62133h2 = this.f305021g.m62133h();
            boolean z14 = this.f305022h;
            boolean z15 = this.f305023i;
            String str = this.f305024j;
            int i15 = ConstraintLayoutScope.f20191i;
            int i16 = this.f305025k;
            Modifier modifierM236302n0 = C75356c.m236302n0(constraintLayoutScope, c3662gM15583a, c3662gM15585c, z14, strM62133h2, z15, str, interfaceC3048a, ((i16 << 6) & 3670016) | i15 | 8 | ((i16 >> 15) & 7168) | ((i16 >> 12) & 458752), 0);
            String str2 = this.f305026l;
            boolean z16 = this.f305022h;
            boolean z17 = this.f305027m;
            boolean z18 = this.f305023i;
            String str3 = this.f305024j;
            int i17 = this.f305025k;
            C75356c.m236303o(str2, strM62133h, z16, modifierM236302n0, z17, z18, str3, interfaceC3048a, ((this.f305028n << 12) & 57344) | ((i17 >> 3) & 14) | ((i17 >> 18) & 896) | ((i17 >> 12) & 458752) | ((i17 << 6) & 3670016), 0);
            Modifier modifierM236292i0 = C75356c.m236292i0(constraintLayoutScope, c3662gM15585c, c3662gM15583a, interfaceC3048a, i15 | 8);
            interfaceC3048a.mo12271u(-857719804);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f305029o);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new s(this.f305029o, this.f305030p);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM236292i0, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14163a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            if (C42759h.m134761m(this.f305031q, C75356c.m236299m(this.f305030p)) > 0 && (function3 = this.f305032r) != null) {
                function3.invoke(Integer.valueOf(this.f305033s), C42759h.m134760k(this.f305031q), C42759h.m134760k(C75356c.m236299m(this.f305030p)));
            }
            this.f305034t.invoke(interfaceC3048a, Integer.valueOf((this.f305028n >> 15) & 14));
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-857705786);
            if (this.f305024j.length() > 0 && this.f305021g.m62133h().length() == 0 && this.f305026l.length() > 0) {
                C75359f.m236356d(this.f305024j, C75356c.m236306p0(constraintLayoutScope, this.f305023i, c3662gM15584b, c3662gM15583a, interfaceC3048a, i15 | 8 | ((this.f305025k >> 24) & 112)), 1, C33529t.INSTANCE.m99604b(), interfaceC3048a, ((this.f305025k >> 12) & 14) | 3456, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f305019e.getHelpersHashCode() != helpersHashCode) {
                this.f305020f.invoke();
            }
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$x0 */
    public /* synthetic */ class x0 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f305035a;

        static {
            int[] iArr = new int[EnumC68191p.values().length];
            try {
                iArr[EnumC68191p.f272818f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68191p.f272819g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68191p.f272820h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC68191p.f272824l.ordinal()] = 4;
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
            f305035a = iArr;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$y */
    public static final class y extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f305036d;

        /* renamed from: e */
        public final /* synthetic */ String f305037e;

        /* renamed from: f */
        public final /* synthetic */ boolean f305038f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f305039g;

        /* renamed from: h */
        public final /* synthetic */ boolean f305040h;

        /* renamed from: i */
        public final /* synthetic */ boolean f305041i;

        /* renamed from: j */
        public final /* synthetic */ String f305042j;

        /* renamed from: k */
        public final /* synthetic */ int f305043k;

        /* renamed from: l */
        public final /* synthetic */ int f305044l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(String str, String str2, boolean z14, Modifier modifier, boolean z15, boolean z16, String str3, int i14, int i15) {
            super(2);
            this.f305036d = str;
            this.f305037e = str2;
            this.f305038f = z14;
            this.f305039g = modifier;
            this.f305040h = z15;
            this.f305041i = z16;
            this.f305042j = str3;
            this.f305043k = i14;
            this.f305044l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75356c.m236303o(this.f305036d, this.f305037e, this.f305038f, this.f305039g, this.f305040h, this.f305041i, this.f305042j, interfaceC3048a, C53512x1.m167679a(this.f305043k | 1), this.f305044l);
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.c$y0 */
    public static final class y0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f305045d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y0(C3662g c3662g) {
            super(1);
            this.f305045d = c3662g;
        }

        /* renamed from: a */
        public final void m236328a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f305045d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m236328a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.c$z */
    public static final class z extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f305046d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f305047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(boolean z14, kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f305046d = z14;
            this.f305047e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0;
            if (!this.f305046d || (function0 = this.f305047e) == null) {
                return;
            }
            function0.invoke();
        }
    }

    /* compiled from: EGDSTextInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ua3.c$z0 */
    public static final class z0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f305048d;

        /* renamed from: e */
        public final /* synthetic */ boolean f305049e;

        /* renamed from: f */
        public final /* synthetic */ boolean f305050f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f305051g;

        /* compiled from: EGDSTextInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ua3.c$z0$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f305052d = new a();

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
        public z0(IconData iconData, boolean z14, boolean z15, Modifier modifier) {
            super(2);
            this.f305048d = iconData;
            this.f305049e = z14;
            this.f305050f = z15;
            this.f305051g = modifier;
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
                C3049b.m12472S(1547831002, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputLeadingIcon.<anonymous>.<anonymous> (EGDSTextInput.kt:1010)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(this.f305048d.getResId(), interfaceC3048a, 0);
            long jM236348k = C75358e.f305075a.m236348k(this.f305049e, this.f305050f, interfaceC3048a, 384);
            Modifier modifierM241498f = C77028m.m241498f(this.f305051g, false, a.f305052d, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C2043r1.m7587v(C1998d1.m7352o(modifierM241498f, c18518c.m48434p2(interfaceC3048a, i15), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 10, null), C42759h.m134762p(c18518c.m48410m2(interfaceC3048a, i15) * C57260b.m178530c(interfaceC3048a, 0))), jM236348k, interfaceC3048a, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final float m236249A(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: B */
    public static final void m236250B(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: C */
    public static final void m236251C(Modifier modifier, kotlin.jvm.functions.Function0<Unit> function0, int i14, String str, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1130306620);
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
                C3049b.m12472S(1130306620, i17, -1, "com.expediagroup.egds.components.core.composables.input.TrailingIcon (EGDSTextInput.kt:1177)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(modifier, C42759h.m134762p(c18518c.m48426o2(interfaceC3048aMo12172C, i18) * C57260b.m178530c(interfaceC3048aMo12172C, 0)));
            interfaceC3048aMo12172C.mo12271u(1488650206);
            boolean z14 = ((i17 & 112) == 32) | ((i17 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new p0(function0, str);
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
            C2801r1.m11139a(C71326e.m223049c(i14, interfaceC3048aMo12172C, (i17 >> 6) & 14), "", C77028m.m241495c(C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(c18518c.m48418n2(interfaceC3048aMo12172C, i18) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), q0.f304938d), C75358e.f305075a.m236345h(interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, 56, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r0(modifier, function0, i14, str, i15));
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
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236252D(int r15, java.lang.String r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, java.lang.String r18, sb3.EnumC68191p r19, androidx.compose.p019ui.Modifier r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236252D(int, java.lang.String, kotlin.jvm.functions.Function0, java.lang.String, sb3.p, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final void m236253E(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(497808872);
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
                C3049b.m12472S(497808872, i16, -1, "com.expediagroup.egds.components.core.composables.input.TrailingPaymentType (EGDSTextInput.kt:1211)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM241497e = C77028m.m241497e(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48434p2(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), true, t0.f304993d);
            interfaceC3048aMo12172C.mo12271u(711977441);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new u0(str);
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
            C18437j0.m46037a(new AbstractC85217a.b(AbstractC85220d.b.f350840b), i14, C77028m.m241495c(companion, v0.f305013d), "", interfaceC3048aMo12172C, (i16 & 112) | 3072, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new w0(str, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:336:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236275a(@org.jetbrains.annotations.NotNull java.lang.String r54, androidx.compose.p019ui.Modifier r55, sb3.EnumC68191p r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, sb3.IconData r61, sb3.IconData r62, boolean r63, boolean r64, boolean r65, int r66, androidx.compose.foundation.text.C2644v r67, p166d2.InterfaceC21142b1 r68, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, java.lang.String r71, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r72, androidx.compose.runtime.InterfaceC3048a r73, int r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 1542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236275a(java.lang.String, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e0  */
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
    /* JADX WARN: Removed duplicated region for block: B:248:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:318:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0147  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236277b(@org.jetbrains.annotations.NotNull java.lang.String r54, @org.jetbrains.annotations.NotNull p166d2.TextFieldValue r55, androidx.compose.p019ui.Modifier r56, sb3.EnumC68191p r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, sb3.IconData r61, sb3.IconData r62, boolean r63, boolean r64, boolean r65, int r66, androidx.compose.foundation.text.C2644v r67, p166d2.InterfaceC21142b1 r68, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, java.lang.String r71, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r72, androidx.compose.runtime.InterfaceC3048a r73, int r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 1536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236277b(java.lang.String, d2.q0, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236279c(@org.jetbrains.annotations.NotNull java.lang.String r39, androidx.compose.p019ui.Modifier r40, sb3.EnumC68191p r41, kotlin.InterfaceC53449i1<java.lang.String> r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, sb3.IconData r46, sb3.IconData r47, boolean r48, boolean r49, boolean r50, int r51, androidx.compose.foundation.text.C2644v r52, p166d2.InterfaceC21142b1 r53, kotlin.jvm.functions.Function0<kotlin.Unit> r54, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, int r57, int r58, int r59) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236279c(java.lang.String, androidx.compose.ui.Modifier, sb3.p, n0.i1, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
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
    /* JADX WARN: Removed duplicated region for block: B:196:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0384  */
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
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236281d(@org.jetbrains.annotations.NotNull java.lang.String r42, androidx.compose.p019ui.Modifier r43, sb3.EnumC68191p r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, sb3.IconData r49, sb3.IconData r50, boolean r51, boolean r52, boolean r53, int r54, androidx.compose.foundation.text.C2644v r55, p166d2.InterfaceC21142b1 r56, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r57, kotlin.jvm.functions.Function0<kotlin.Unit> r58, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, androidx.compose.runtime.InterfaceC3048a r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236281d(java.lang.String, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final boolean m236283e(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final boolean m236285f(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m236287g(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(969693904);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(969693904, i15, -1, "com.expediagroup.egds.components.core.composables.input.InputErrorMessage (EGDSTextInput.kt:1295)");
            }
            if (str.length() > 0) {
                C75359f.m236354b(str, C77028m.m241498f(Modifier.INSTANCE, false, m.f304888d, 1, null), interfaceC3048aMo12172C, i15 & 14, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(str, i14));
        }
    }

    /* renamed from: h */
    public static final void m236289h(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(515687702);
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
                C3049b.m12472S(515687702, i15, -1, "com.expediagroup.egds.components.core.composables.input.InputInstructions (EGDSTextInput.kt:1309)");
            }
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C77028m.m241498f(Modifier.INSTANCE, false, o.f304909d, 1, null), C75358e.f305075a.m236341d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228479V(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 0, 65528);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(str, i14));
        }
    }

    /* renamed from: h0 */
    public static final boolean m236290h0(kotlin.jvm.functions.Function0<Unit> function0, EnumC68191p enumC68191p, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2076689871);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2076689871, i14, -1, "com.expediagroup.egds.components.core.composables.input.fakeInput (EGDSTextInput.kt:1469)");
        }
        boolean z14 = function0 != null && (enumC68191p == EnumC68191p.f272825m || enumC68191p == EnumC68191p.f272824l);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236291i(sb3.EnumC68191p r42, java.lang.String r43, p166d2.TextFieldValue r44, kotlin.InterfaceC53449i1<java.lang.Boolean> r45, java.lang.String r46, sb3.IconData r47, sb3.IconData r48, java.lang.String r49, boolean r50, boolean r51, boolean r52, int r53, float r54, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r55, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r56, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.InterfaceC3048a r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236291i(sb3.p, java.lang.String, d2.q0, n0.i1, java.lang.String, sb3.s, sb3.s, java.lang.String, boolean, boolean, boolean, int, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i0 */
    public static final Modifier m236292i0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-153792480);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-153792480, i14, -1, "com.expediagroup.egds.components.core.composables.input.innerTextFieldModifier (EGDSTextInput.kt:978)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(-667702501);
        boolean z14 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 384) == 256;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new y0(c3662g2);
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236293j(sb3.EnumC68191p r42, java.lang.String r43, java.lang.String r44, kotlin.InterfaceC53449i1<java.lang.Boolean> r45, java.lang.String r46, sb3.IconData r47, sb3.IconData r48, java.lang.String r49, boolean r50, boolean r51, boolean r52, int r53, float r54, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r55, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r56, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.InterfaceC3048a r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236293j(sb3.p, java.lang.String, java.lang.String, n0.i1, java.lang.String, sb3.s, sb3.s, java.lang.String, boolean, boolean, boolean, int, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m236294j0(IconData iconData, boolean z14, boolean z15, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1164306067);
        if ((i15 & 8) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1164306067, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputLeadingIcon (EGDSTextInput.kt:1007)");
        }
        InterfaceC76973a interfaceC76973aM241308e = iconData == null ? null : C76975c.m241308e(1547831002, true, new z0(iconData, z14, z15, modifier), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: k */
    public static final float m236295k(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: k0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m236296k0(IconData iconData, EnumC68191p enumC68191p, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-192168351);
        Modifier modifier2 = (i15 & 32) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 64) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-192168351, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputTrailingIcon (EGDSTextInput.kt:1079)");
        }
        boolean z16 = enumC68191p == EnumC68191p.f272824l && z15;
        int i16 = i14 >> 3;
        kotlin.jvm.functions.Function0<Unit> function0M236304o0 = m236304o0(enumC68191p, function1, iconData, interfaceC53449i1, interfaceC3048a, ((i14 << 6) & 896) | (i16 & 14) | ((i14 >> 6) & 112) | (i16 & 7168));
        Integer numM236310r0 = m236310r0(enumC68191p, interfaceC53449i1.getValue().booleanValue(), iconData, z16);
        InterfaceC76973a interfaceC76973aM241308e = numM236310r0 == null ? null : C76975c.m241308e(-118347906, true, new b1(iconData, textFieldValue, interfaceC53449i1, numM236310r0.intValue(), function0M236304o0, enumC68191p, modifier2), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: l */
    public static final void m236297l(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: l0 */
    public static final Function2<InterfaceC3048a, Integer, Unit> m236298l0(IconData iconData, EnumC68191p enumC68191p, String str, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(940527182);
        Modifier modifier2 = (i15 & 32) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 64) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(940527182, i14, -1, "com.expediagroup.egds.components.core.composables.input.inputTrailingIcon (EGDSTextInput.kt:1042)");
        }
        boolean z16 = enumC68191p == EnumC68191p.f272824l && z15;
        int i16 = i14 >> 3;
        kotlin.jvm.functions.Function0<Unit> function0M236312s0 = m236312s0(enumC68191p, function1, iconData, interfaceC53449i1, interfaceC3048a, ((i14 << 6) & 896) | (i16 & 14) | ((i14 >> 6) & 112) | (i16 & 7168));
        Integer numM236310r0 = m236310r0(enumC68191p, interfaceC53449i1.getValue().booleanValue(), iconData, z16);
        InterfaceC76973a interfaceC76973aM241308e = numM236310r0 == null ? null : C76975c.m241308e(1189815403, true, new a1(iconData, interfaceC53449i1, numM236310r0.intValue(), function0M236312s0, str, enumC68191p, modifier2), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: m */
    public static final float m236299m(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: m0 */
    public static final int m236300m0(EnumC68191p enumC68191p) {
        int i14 = x0.f305035a[enumC68191p.ordinal()];
        return i14 != 3 ? i14 != 5 ? (i14 == 6 || i14 == 7) ? C21187y.INSTANCE.m62262d() : i14 != 8 ? C21187y.INSTANCE.m62266h() : C21187y.INSTANCE.m62261c() : C21187y.INSTANCE.m62265g() : C21187y.INSTANCE.m62264f();
    }

    /* renamed from: n */
    public static final void m236301n(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5 A[PHI: r8
  0x00a5: PHI (r8v17 java.lang.String) = (r8v14 java.lang.String), (r8v18 java.lang.String) binds: [B:52:0x00a3, B:48:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d1  */
    @android.annotation.SuppressLint({"ComposableModifierFactory", "ModifierFactoryExtensionFunction"})
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.p019ui.Modifier m236302n0(androidx.constraintlayout.compose.ConstraintLayoutScope r12, androidx.constraintlayout.compose.C3662g r13, androidx.constraintlayout.compose.C3662g r14, boolean r15, java.lang.String r16, boolean r17, java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236302n0(androidx.constraintlayout.compose.ConstraintLayoutScope, androidx.constraintlayout.compose.g, androidx.constraintlayout.compose.g, boolean, java.lang.String, boolean, java.lang.String, androidx.compose.runtime.a, int, int):androidx.compose.ui.Modifier");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236303o(java.lang.String r19, java.lang.String r20, boolean r21, androidx.compose.p019ui.Modifier r22, boolean r23, boolean r24, java.lang.String r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236303o(java.lang.String, java.lang.String, boolean, androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o0 */
    public static final kotlin.jvm.functions.Function0<Unit> m236304o0(EnumC68191p enumC68191p, Function1<? super TextFieldValue, Unit> function1, IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14) {
        kotlin.jvm.functions.Function0<Unit> function0;
        interfaceC3048a.mo12271u(-1750505975);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1750505975, i14, -1, "com.expediagroup.egds.components.core.composables.input.onTrailingIconClick (EGDSTextInput.kt:1414)");
        }
        int i15 = x0.f305035a[enumC68191p.ordinal()];
        if (i15 == 2) {
            interfaceC3048a.mo12271u(1725299091);
            interfaceC3048a.mo12271u(1856770551);
            boolean z14 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function1)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(iconData)) || (i14 & 384) == 256);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d1(function1, iconData);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function0 = (kotlin.jvm.functions.Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(1725471048);
            interfaceC3048a.mo12271u(1856776098);
            boolean z15 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(interfaceC53449i1)) || (i14 & 3072) == 2048) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(iconData)) || (i14 & 384) == 256);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new e1(interfaceC53449i1, iconData);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            function0 = (kotlin.jvm.functions.Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else if (i15 != 4) {
            interfaceC3048a.mo12271u(1725695705);
            interfaceC3048a.mo12271u(1856783345);
            boolean z16 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(iconData)) || (i14 & 384) == 256;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new f1(iconData);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            function0 = (kotlin.jvm.functions.Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1725647996);
            interfaceC3048a.mo12262r();
            function0 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236305p(java.lang.String r36, sb3.EnumC68191p r37, p166d2.TextFieldValue r38, java.lang.String r39, java.lang.String r40, sb3.IconData r41, sb3.IconData r42, boolean r43, boolean r44, java.lang.String r45, boolean r46, p002a0.InterfaceC0016l r47, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, java.lang.String r50, int r51, androidx.compose.foundation.text.C2644v r52, p166d2.InterfaceC21142b1 r53, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r54, boolean r55, java.lang.String r56, androidx.compose.runtime.InterfaceC3048a r57, int r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236305p(java.lang.String, sb3.p, d2.q0, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, boolean, java.lang.String, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: p0 */
    public static final Modifier m236306p0(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(728174918);
        if (C3049b.m12463J()) {
            C3049b.m12472S(728174918, i14, -1, "com.expediagroup.egds.components.core.composables.input.placeHolderModifier (EGDSTextInput.kt:990)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(-1240477811);
        boolean z15 = true;
        boolean z16 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new g1(z14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
        interfaceC3048a.mo12271u(-1240474256);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(c3662g2)) && (i14 & 3072) != 2048) {
            z15 = false;
        }
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new h1(c3662g2);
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236307q(java.lang.String r36, sb3.EnumC68191p r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, sb3.IconData r41, sb3.IconData r42, boolean r43, boolean r44, java.lang.String r45, boolean r46, p002a0.InterfaceC0016l r47, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, java.lang.String r50, int r51, androidx.compose.foundation.text.C2644v r52, p166d2.InterfaceC21142b1 r53, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r54, boolean r55, java.lang.String r56, androidx.compose.runtime.InterfaceC3048a r57, int r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236307q(java.lang.String, sb3.p, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, boolean, java.lang.String, androidx.compose.runtime.a, int, int, int, int):void");
    }

    @NotNull
    /* renamed from: q0 */
    public static final InterfaceC21142b1 m236308q0(boolean z14, boolean z15, InterfaceC21142b1 interfaceC21142b1) {
        return z14 ? new C21158j0((char) 0, 1, null) : z15 ? interfaceC21142b1 == null ? C75363j.m236381b() : interfaceC21142b1 : interfaceC21142b1 == null ? InterfaceC21142b1.INSTANCE.m62060c() : interfaceC21142b1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0112  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236309r(boolean r35, boolean r36, androidx.compose.p019ui.Modifier r37, p002a0.InterfaceC0016l r38, boolean r39, boolean r40, java.lang.String r41, boolean r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, java.lang.String r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236309r(boolean, boolean, androidx.compose.ui.Modifier, a0.l, boolean, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: r0 */
    public static final Integer m236310r0(EnumC68191p enumC68191p, boolean z14, IconData iconData, boolean z15) {
        if (z15) {
            return null;
        }
        int i14 = x0.f305035a[enumC68191p.ordinal()];
        if (i14 == 1) {
            return Integer.valueOf(C18376R.drawable.icon__info_outline);
        }
        if (i14 == 2) {
            return Integer.valueOf(C18376R.drawable.icon__clear);
        }
        if (i14 == 3) {
            return Integer.valueOf(z14 ? C18376R.drawable.icon__visibility : C18376R.drawable.icon__visibility_off);
        }
        if (i14 == 4) {
            return Integer.valueOf(C18376R.drawable.icon__expand_more);
        }
        if (iconData != null) {
            return Integer.valueOf(iconData.getResId());
        }
        return null;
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
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236311s(java.lang.String r42, sb3.EnumC68191p r43, boolean r44, java.lang.String r45, java.lang.String r46, p166d2.TextFieldValue r47, kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r48, boolean r49, sb3.IconData r50, sb3.IconData r51, boolean r52, boolean r53, p002a0.InterfaceC0016l r54, boolean r55, java.lang.String r56, int r57, androidx.compose.foundation.text.C2644v r58, p166d2.InterfaceC21142b1 r59, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 1139
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236311s(java.lang.String, sb3.p, boolean, java.lang.String, java.lang.String, d2.q0, kotlin.jvm.functions.Function1, boolean, sb3.s, sb3.s, boolean, boolean, a0.l, boolean, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: s0 */
    public static final kotlin.jvm.functions.Function0<Unit> m236312s0(EnumC68191p enumC68191p, Function1<? super String, Unit> function1, IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14) {
        kotlin.jvm.functions.Function0<Unit> function0;
        interfaceC3048a.mo12271u(-2121552792);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2121552792, i14, -1, "com.expediagroup.egds.components.core.composables.input.trailingIconClick (EGDSTextInput.kt:1380)");
        }
        int i15 = x0.f305035a[enumC68191p.ordinal()];
        if (i15 == 2) {
            interfaceC3048a.mo12271u(-816995012);
            interfaceC3048a.mo12271u(-164901586);
            boolean z14 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function1)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(iconData)) || (i14 & 384) == 256);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i1(function1, iconData);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function0 = (kotlin.jvm.functions.Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-816830495);
            interfaceC3048a.mo12271u(-164896279);
            boolean z15 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(interfaceC53449i1)) || (i14 & 3072) == 2048) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(iconData)) || (i14 & 384) == 256);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new j1(interfaceC53449i1, iconData);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            function0 = (kotlin.jvm.functions.Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else if (i15 != 4) {
            interfaceC3048a.mo12271u(-816597902);
            interfaceC3048a.mo12271u(-164888776);
            boolean z16 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(iconData)) || (i14 & 384) == 256;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new k1(iconData);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            function0 = (kotlin.jvm.functions.Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-816645859);
            interfaceC3048a.mo12262r();
            function0 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function0;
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
    /* JADX WARN: Removed duplicated region for block: B:246:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0435  */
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
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236313t(java.lang.String r42, sb3.EnumC68191p r43, boolean r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, boolean r49, sb3.IconData r50, sb3.IconData r51, boolean r52, boolean r53, p002a0.InterfaceC0016l r54, boolean r55, java.lang.String r56, int r57, androidx.compose.foundation.text.C2644v r58, p166d2.InterfaceC21142b1 r59, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75356c.m236313t(java.lang.String, sb3.p, boolean, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, boolean, sb3.s, sb3.s, boolean, boolean, a0.l, boolean, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: u */
    public static final int m236314u(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: v */
    public static final void m236315v(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: w */
    public static final float m236316w(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: x */
    public static final void m236317x(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: y */
    public static final int m236318y(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: z */
    public static final void m236319z(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }
}
