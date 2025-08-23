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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p166d2.C21187y;
import p166d2.InterfaceC21142b1;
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
import p724x1.TextLayoutResult;
import sb3.EnumC68191p;
import sb3.IconData;
import w93.C79031f;
import w93.C79034i;
import wa3.C79048f;
import yc3.AbstractC85217a;
import yc3.AbstractC85220d;

/* compiled from: EGDSTextInputWithLeadingIcon.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a«\u0002\u0010%\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a·\u0002\u0010(\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00002\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a¡\u0002\u0010.\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0000H\u0003ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a\u0085\u0002\u00103\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\r2\u0006\u00100\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u00102\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a÷\u0001\u0010:\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00002\f\u00106\u001a\b\u0012\u0004\u0012\u00020\r052\u0006\u0010\u0007\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u00100\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u001c2O\b\u0002\u0010 \u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f0!H\u0003ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a#\u0010@\u001a\u00020\u0002*\u00020<2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=H\u0003¢\u0006\u0004\b@\u0010A\u001a+\u0010C\u001a\u00020\u0002*\u00020<2\u0006\u00102\u001a\u00020\r2\u0006\u0010B\u001a\u00020=2\u0006\u0010?\u001a\u00020=H\u0003¢\u0006\u0004\bC\u0010D\u001a;\u0010E\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010,\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\bE\u0010F\u001ag\u0010H\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\b\u0010G\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\r052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\bH\u0010I\u001aU\u0010M\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010\u00002\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u00101\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u00020\rH\u0003¢\u0006\u0004\bM\u0010N\u001a9\u0010P\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010J\u001a\u00020\u00182\b\u0010O\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bP\u0010Q\u001a!\u0010S\u001a\u00020\u001f2\b\u0010R\u001a\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u0018H\u0003¢\u0006\u0004\bS\u0010T\u001ay\u0010W\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\b\u0010U\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\b\u0010'\u001a\u0004\u0018\u00010\u00002\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001f0!H\u0003¢\u0006\u0004\bW\u0010X\u001a\u0019\u0010Y\u001a\u00020\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bY\u0010Z\u001aO\u0010[\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u00102\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b[\u0010\\\u001a3\u0010_\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020\r2\b\u0010]\u001a\u0004\u0018\u00010\n2\u0006\u0010^\u001a\u00020\rH\u0002¢\u0006\u0004\b_\u0010`\u001aK\u0010a\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f0#2\b\u0010G\u001a\u0004\u0018\u00010\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\r05H\u0003¢\u0006\u0004\ba\u0010b\u001aI\u0010d\u001a\u00020\u0002*\u00020<2\u0006\u0010?\u001a\u00020=2\u0006\u0010c\u001a\u00020=2\u0006\u0010,\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00002\b\b\u0002\u00102\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\bd\u0010e\u001a'\u0010f\u001a\u00020\r2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010i\u001a\u00020h2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bi\u0010j\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006l²\u0006\f\u0010,\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\u000e\u00107\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010k\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010k\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/p;", "textInputType", "inputValue", "placeholder", "errorMessage", "instructions", "Lsb3/s;", "leadingIcon", "trailingIcon", "", "enabled", "required", "readOnly", "Ld2/r;", "imeAction", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Ld2/b1;", "visualTransformation", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "textLength", "Ll2/h;", "textLayoutResultWidth", "textContainerWidth", "", "onTextOverflow", "Lkotlin/Function0;", "onClick", "Lkotlin/Function1;", "onValueChange", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "onClickLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZZILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "La0/l;", "source", "focused", "inputContentDescription", "i", "(Ljava/lang/String;Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb3/s;Lsb3/s;ZZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;Landroidx/compose/runtime/a;IIII)V", "error", "textValue", "fakeInput", "k", "(Ljava/lang/String;Lsb3/p;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLsb3/s;Lsb3/s;ZZLa0/l;ZLjava/lang/String;ILandroidx/compose/foundation/text/v;Ld2/b1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Ln0/i1;", "passwordHidden", "textInputTextLength", "textInputTextWidth", "innerTextField", "e", "(Lsb3/p;Ljava/lang/String;Ljava/lang/String;Ln0/i1;Ljava/lang/String;Lsb3/s;Lsb3/s;Ljava/lang/String;ZZZIFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "valueRef", "labelRef", "L", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "placeholderRef", "Q", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "M", "(Lsb3/s;ZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "trailingIconData", "N", "(Lsb3/s;Lsb3/p;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", IconElement.JSON_PROPERTY_ICON, "trailingContentDescription", "onIconClicked", "q", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lsb3/p;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "iconContentDescription", "p", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "paymentContentDescription", "r", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "containerContentDescription", "content", "j", "(ZZLandroidx/compose/ui/Modifier;La0/l;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;ZZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "trailingDrawable", "readOnlySelect", "R", "(Lsb3/p;ZLsb3/s;Z)Ljava/lang/Integer;", "S", "(Lsb3/p;Lkotlin/jvm/functions/Function1;Lsb3/s;Ln0/i1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "inputTextRef", "P", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLjava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "K", "(Lkotlin/jvm/functions/Function0;Lsb3/p;Landroidx/compose/runtime/a;I)Z", "Ld2/y;", "O", "(Lsb3/p;)I", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "checkout_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v93.b */
/* loaded from: classes7.dex */
public final class C77495b {

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final a f315628d = new a();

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

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$a0 */
    public static final class a0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a0 f315629d = new a0();

        public a0() {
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

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315630d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f315631e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315632f;

        /* renamed from: g */
        public final /* synthetic */ String f315633g;

        /* renamed from: h */
        public final /* synthetic */ String f315634h;

        /* renamed from: i */
        public final /* synthetic */ String f315635i;

        /* renamed from: j */
        public final /* synthetic */ String f315636j;

        /* renamed from: k */
        public final /* synthetic */ IconData f315637k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315638l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315639m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315640n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315641o;

        /* renamed from: p */
        public final /* synthetic */ int f315642p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f315643q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f315644r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315645s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315646t;

        /* renamed from: u */
        public final /* synthetic */ Function1<String, Unit> f315647u;

        /* renamed from: v */
        public final /* synthetic */ int f315648v;

        /* renamed from: w */
        public final /* synthetic */ int f315649w;

        /* renamed from: x */
        public final /* synthetic */ int f315650x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, String str5, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f315630d = str;
            this.f315631e = modifier;
            this.f315632f = enumC68191p;
            this.f315633g = str2;
            this.f315634h = str3;
            this.f315635i = str4;
            this.f315636j = str5;
            this.f315637k = iconData;
            this.f315638l = iconData2;
            this.f315639m = z14;
            this.f315640n = z15;
            this.f315641o = z16;
            this.f315642p = i14;
            this.f315643q = c2644v;
            this.f315644r = interfaceC21142b1;
            this.f315645s = function3;
            this.f315646t = function0;
            this.f315647u = function1;
            this.f315648v = i15;
            this.f315649w = i16;
            this.f315650x = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243142b(this.f315630d, this.f315631e, this.f315632f, this.f315633g, this.f315634h, this.f315635i, this.f315636j, this.f315637k, this.f315638l, this.f315639m, this.f315640n, this.f315641o, this.f315642p, this.f315643q, this.f315644r, this.f315645s, this.f315646t, this.f315647u, interfaceC3048a, C53512x1.m167679a(this.f315648v | 1), C53512x1.m167679a(this.f315649w), this.f315650x);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$b0 */
    public static final class b0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315651d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(String str) {
            super(1);
            this.f315651d = str;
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
            String str = this.f315651d;
            if (str != null) {
                C77035t.m241632d0(clearAndSetSemantics, str);
            }
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTextInputTrailingIconContainer");
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$c */
    public static final class c extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final c f315652d = new c();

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

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$c0 */
    public static final class c0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final c0 f315653d = new c0();

        public c0() {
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

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315654d;

        /* renamed from: e */
        public final /* synthetic */ String f315655e;

        /* renamed from: f */
        public final /* synthetic */ String f315656f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, String str, String str2) {
            super(1);
            this.f315654d = z14;
            this.f315655e = str;
            this.f315656f = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (!this.f315654d || this.f315655e.length() <= 0) {
                return;
            }
            C77035t.m241632d0(semantics, this.f315656f);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315657d;

        /* renamed from: e */
        public final /* synthetic */ int f315658e;

        /* renamed from: f */
        public final /* synthetic */ int f315659f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(String str, int i14, int i15) {
            super(2);
            this.f315657d = str;
            this.f315658e = i14;
            this.f315659f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243158r(this.f315657d, this.f315658e, interfaceC3048a, C53512x1.m167679a(this.f315659f | 1));
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$e */
    public static final class e extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315660d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f315660d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0 = this.f315660d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$e0 */
    public /* synthetic */ class e0 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f315661a;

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
            f315661a = iArr;
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315662d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f315663e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315664f;

        /* renamed from: g */
        public final /* synthetic */ String f315665g;

        /* renamed from: h */
        public final /* synthetic */ String f315666h;

        /* renamed from: i */
        public final /* synthetic */ String f315667i;

        /* renamed from: j */
        public final /* synthetic */ String f315668j;

        /* renamed from: k */
        public final /* synthetic */ IconData f315669k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315670l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315671m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315672n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315673o;

        /* renamed from: p */
        public final /* synthetic */ int f315674p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f315675q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC21142b1 f315676r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315677s;

        /* renamed from: t */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315678t;

        /* renamed from: u */
        public final /* synthetic */ String f315679u;

        /* renamed from: v */
        public final /* synthetic */ Function1<String, Unit> f315680v;

        /* renamed from: w */
        public final /* synthetic */ int f315681w;

        /* renamed from: x */
        public final /* synthetic */ int f315682x;

        /* renamed from: y */
        public final /* synthetic */ int f315683y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(String str, Modifier modifier, EnumC68191p enumC68191p, String str2, String str3, String str4, String str5, IconData iconData, IconData iconData2, boolean z14, boolean z15, boolean z16, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, kotlin.jvm.functions.Function0<Unit> function0, String str6, Function1<? super String, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f315662d = str;
            this.f315663e = modifier;
            this.f315664f = enumC68191p;
            this.f315665g = str2;
            this.f315666h = str3;
            this.f315667i = str4;
            this.f315668j = str5;
            this.f315669k = iconData;
            this.f315670l = iconData2;
            this.f315671m = z14;
            this.f315672n = z15;
            this.f315673o = z16;
            this.f315674p = i14;
            this.f315675q = c2644v;
            this.f315676r = interfaceC21142b1;
            this.f315677s = function3;
            this.f315678t = function0;
            this.f315679u = str6;
            this.f315680v = function1;
            this.f315681w = i15;
            this.f315682x = i16;
            this.f315683y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243141a(this.f315662d, this.f315663e, this.f315664f, this.f315665g, this.f315666h, this.f315667i, this.f315668j, this.f315669k, this.f315670l, this.f315671m, this.f315672n, this.f315673o, this.f315674p, this.f315675q, this.f315676r, this.f315677s, this.f315678t, this.f315679u, this.f315680v, interfaceC3048a, C53512x1.m167679a(this.f315681w | 1), C53512x1.m167679a(this.f315682x), this.f315683y);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$f0 */
    public static final class f0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f315684d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(C3662g c3662g) {
            super(1);
            this.f315684d = c3662g;
        }

        /* renamed from: a */
        public final void m243167a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f315684d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m243167a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final g f315685d = new g();

        public g() {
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

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: v93.b$g0 */
    public static final class g0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315686d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315687e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315688f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f315689g;

        /* compiled from: EGDSTextInputWithLeadingIcon.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: v93.b$g0$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f315690d = new a();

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
        public g0(IconData iconData, boolean z14, boolean z15, Modifier modifier) {
            super(2);
            this.f315686d = iconData;
            this.f315687e = z14;
            this.f315688f = z15;
            this.f315689g = modifier;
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
                C3049b.m12472S(7427060, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputLeadingIcon.<anonymous>.<anonymous> (EGDSTextInputWithLeadingIcon.kt:938)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(this.f315686d.getResId(), interfaceC3048a, 0);
            long jM243183k = C77496c.f315887a.m243183k(this.f315687e, this.f315688f, interfaceC3048a, 384);
            Modifier modifierM241498f = C77028m.m241498f(this.f315689g, false, a.f315690d, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C2043r1.m7587v(C1998d1.m7352o(modifierM241498f, c18518c.m48434p2(interfaceC3048a, i15), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 10, null), C42759h.m134762p(c18518c.m48410m2(interfaceC3048a, i15) * C79031f.m248097c(interfaceC3048a, 0))), jM243183k, interfaceC3048a, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315691d;

        /* renamed from: e */
        public final /* synthetic */ int f315692e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, int i14) {
            super(2);
            this.f315691d = str;
            this.f315692e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243144d(this.f315691d, interfaceC3048a, C53512x1.m167679a(this.f315692e | 1));
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$h0 */
    public static final class h0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315693d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315694e;

        /* renamed from: f */
        public final /* synthetic */ int f315695f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315696g;

        /* renamed from: h */
        public final /* synthetic */ String f315697h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68191p f315698i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f315699j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h0(IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, kotlin.jvm.functions.Function0<Unit> function0, String str, EnumC68191p enumC68191p, Modifier modifier) {
            super(2);
            this.f315693d = iconData;
            this.f315694e = interfaceC53449i1;
            this.f315695f = i14;
            this.f315696g = function0;
            this.f315697h = str;
            this.f315698i = enumC68191p;
            this.f315699j = modifier;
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
                C3049b.m12472S(-484736317, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputTrailingIcon.<anonymous>.<anonymous> (EGDSTextInputWithLeadingIcon.kt:985)");
            }
            IconData iconData = this.f315693d;
            C77495b.m243157q(this.f315695f, iconData != null ? iconData.getContentDescription() : null, this.f315696g, this.f315697h, this.f315698i, this.f315699j, this.f315694e.getValue().booleanValue(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$i */
    public static final class i extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f315700d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315701e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            super(1);
            this.f315700d = interfaceC42755d;
            this.f315701e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m243168a(long j14) {
            C77495b.m243147g(this.f315701e, this.f315700d.mo6764w(C42769r.m134846g(j14)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m243168a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$i0 */
    public static final class i0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f315702d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315703e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315704f;

        /* renamed from: g */
        public final /* synthetic */ String f315705g;

        /* renamed from: h */
        public final /* synthetic */ String f315706h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(C3662g c3662g, boolean z14, boolean z15, String str, String str2) {
            super(1);
            this.f315702d = c3662g;
            this.f315703e = z14;
            this.f315704f = z15;
            this.f315705g = str;
            this.f315706h = str2;
        }

        /* renamed from: a */
        public final void m243169a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f315702d.getStart(), 0.0f, 0.0f, 6, null);
            boolean z14 = !this.f315703e && this.f315704f;
            String str = this.f315705g;
            boolean z15 = str == null || StringsKt.m130339n0(str);
            if (this.f315706h.length() <= 0 && z15 && !z14) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f315702d.getTop(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m243169a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f315707d;

        /* renamed from: e */
        public final /* synthetic */ String f315708e;

        /* renamed from: f */
        public final /* synthetic */ String f315709f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315710g;

        /* renamed from: h */
        public final /* synthetic */ String f315711h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315712i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315713j;

        /* renamed from: k */
        public final /* synthetic */ String f315714k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315715l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315716m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315717n;

        /* renamed from: o */
        public final /* synthetic */ int f315718o;

        /* renamed from: p */
        public final /* synthetic */ float f315719p;

        /* renamed from: q */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315720q;

        /* renamed from: r */
        public final /* synthetic */ Function1<String, Unit> f315721r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315722s;

        /* renamed from: t */
        public final /* synthetic */ int f315723t;

        /* renamed from: u */
        public final /* synthetic */ int f315724u;

        /* renamed from: v */
        public final /* synthetic */ int f315725v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(EnumC68191p enumC68191p, String str, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3, IconData iconData, IconData iconData2, String str4, boolean z14, boolean z15, boolean z16, int i14, float f14, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super String, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16, int i17) {
            super(2);
            this.f315707d = enumC68191p;
            this.f315708e = str;
            this.f315709f = str2;
            this.f315710g = interfaceC53449i1;
            this.f315711h = str3;
            this.f315712i = iconData;
            this.f315713j = iconData2;
            this.f315714k = str4;
            this.f315715l = z14;
            this.f315716m = z15;
            this.f315717n = z16;
            this.f315718o = i14;
            this.f315719p = f14;
            this.f315720q = function3;
            this.f315721r = function1;
            this.f315722s = function2;
            this.f315723t = i15;
            this.f315724u = i16;
            this.f315725v = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243145e(this.f315707d, this.f315708e, this.f315709f, this.f315710g, this.f315711h, this.f315712i, this.f315713j, this.f315714k, this.f315715l, this.f315716m, this.f315717n, this.f315718o, this.f315719p, this.f315720q, this.f315721r, this.f315722s, interfaceC3048a, C53512x1.m167679a(this.f315723t | 1), C53512x1.m167679a(this.f315724u), this.f315725v);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$j0 */
    public static final class j0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315726d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j0(boolean z14) {
            super(1);
            this.f315726d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f315726d) {
                C77035t.m241675z(semantics);
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.b$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f315727d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C3673l0 c3673l0) {
            super(1);
            this.f315727d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f315727d);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$k0 */
    public static final class k0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f315728d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(C3662g c3662g) {
            super(1);
            this.f315728d = c3662g;
        }

        /* renamed from: a */
        public final void m243170a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f315728d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f315728d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m243170a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.b$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315729d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f315730e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f315731f;

        /* renamed from: g */
        public final /* synthetic */ boolean f315732g;

        /* renamed from: h */
        public final /* synthetic */ String f315733h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315734i;

        /* renamed from: j */
        public final /* synthetic */ String f315735j;

        /* renamed from: k */
        public final /* synthetic */ int f315736k;

        /* renamed from: l */
        public final /* synthetic */ String f315737l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315738m;

        /* renamed from: n */
        public final /* synthetic */ int f315739n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC42755d f315740o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f315741p;

        /* renamed from: q */
        public final /* synthetic */ float f315742q;

        /* renamed from: r */
        public final /* synthetic */ Function3 f315743r;

        /* renamed from: s */
        public final /* synthetic */ int f315744s;

        /* renamed from: t */
        public final /* synthetic */ Function2 f315745t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, boolean z14, String str, boolean z15, String str2, int i15, String str3, boolean z16, int i16, InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, float f14, Function3 function3, int i17, Function2 function2) {
            super(2);
            this.f315730e = constraintLayoutScope;
            this.f315731f = function0;
            this.f315732g = z14;
            this.f315733h = str;
            this.f315734i = z15;
            this.f315735j = str2;
            this.f315736k = i15;
            this.f315737l = str3;
            this.f315738m = z16;
            this.f315739n = i16;
            this.f315740o = interfaceC42755d;
            this.f315741p = interfaceC53449i1;
            this.f315742q = f14;
            this.f315743r = function3;
            this.f315744s = i17;
            this.f315745t = function2;
            this.f315729d = i14;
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
            int helpersHashCode = this.f315730e.getHelpersHashCode();
            this.f315730e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f315730e;
            interfaceC3048a.mo12271u(-1605546362);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            boolean z14 = this.f315732g;
            String str = this.f315733h;
            boolean z15 = this.f315734i;
            String str2 = this.f315735j;
            int i15 = ConstraintLayoutScope.f20191i;
            int i16 = this.f315736k;
            Modifier modifierM243137P = C77495b.m243137P(constraintLayoutScope, c3662gM15583a, c3662gM15585c, z14, str, z15, str2, interfaceC3048a, i15 | 8 | ((i16 >> 15) & 7168) | ((i16 << 6) & 57344) | ((i16 >> 12) & 458752) | ((i16 << 6) & 3670016), 0);
            String str3 = this.f315737l;
            String str4 = this.f315733h;
            boolean z16 = this.f315732g;
            boolean z17 = this.f315738m;
            boolean z18 = this.f315734i;
            String str5 = this.f315735j;
            int i17 = this.f315736k;
            C77495b.m243148h(str3, str4, z16, modifierM243137P, z17, z18, str5, interfaceC3048a, ((this.f315739n << 12) & 57344) | ((i17 >> 3) & 14) | ((i17 >> 3) & 112) | ((i17 >> 18) & 896) | ((i17 >> 12) & 458752) | ((i17 << 6) & 3670016), 0);
            Modifier modifierM243133L = C77495b.m243133L(constraintLayoutScope, c3662gM15585c, c3662gM15583a, interfaceC3048a, i15 | 8);
            interfaceC3048a.mo12271u(-883052035);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f315740o);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(this.f315740o, this.f315741p);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM243133L, (Function1) objMo12199O);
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
            if (C42759h.m134761m(this.f315742q, C77495b.m243146f(this.f315741p)) > 0 && (function3 = this.f315743r) != null) {
                function3.invoke(Integer.valueOf(this.f315744s), C42759h.m134760k(this.f315742q), C42759h.m134760k(C77495b.m243146f(this.f315741p)));
            }
            this.f315745t.invoke(interfaceC3048a, Integer.valueOf((this.f315739n >> 15) & 14));
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-883038022);
            if (this.f315735j.length() > 0 && this.f315733h.length() == 0 && this.f315737l.length() > 0) {
                C77497d.m243185b(this.f315735j, C77495b.m243138Q(constraintLayoutScope, this.f315734i, c3662gM15584b, c3662gM15583a, interfaceC3048a, i15 | 8 | ((this.f315736k >> 24) & 112)), 1, C33529t.INSTANCE.m99604b(), false, interfaceC3048a, ((this.f315736k >> 12) & 14) | 3456, 16);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f315730e.getHelpersHashCode() != helpersHashCode) {
                this.f315731f.invoke();
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$l0 */
    public static final class l0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f315746d;

        /* renamed from: e */
        public final /* synthetic */ IconData f315747e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l0(Function1<? super String, Unit> function1, IconData iconData) {
            super(0);
            this.f315746d = function1;
            this.f315747e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f315746d.invoke("");
            IconData iconData = this.f315747e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315748d;

        /* renamed from: e */
        public final /* synthetic */ String f315749e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315750f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f315751g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315752h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315753i;

        /* renamed from: j */
        public final /* synthetic */ String f315754j;

        /* renamed from: k */
        public final /* synthetic */ int f315755k;

        /* renamed from: l */
        public final /* synthetic */ int f315756l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, String str2, boolean z14, Modifier modifier, boolean z15, boolean z16, String str3, int i14, int i15) {
            super(2);
            this.f315748d = str;
            this.f315749e = str2;
            this.f315750f = z14;
            this.f315751g = modifier;
            this.f315752h = z15;
            this.f315753i = z16;
            this.f315754j = str3;
            this.f315755k = i14;
            this.f315756l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243148h(this.f315748d, this.f315749e, this.f315750f, this.f315751g, this.f315752h, this.f315753i, this.f315754j, interfaceC3048a, C53512x1.m167679a(this.f315755k | 1), this.f315756l);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$m0 */
    public static final class m0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315757d;

        /* renamed from: e */
        public final /* synthetic */ IconData f315758e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m0(InterfaceC53449i1<Boolean> interfaceC53449i1, IconData iconData) {
            super(0);
            this.f315757d = interfaceC53449i1;
            this.f315758e = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            this.f315757d.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            IconData iconData = this.f315758e;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$n */
    public static final class n extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315759d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315760e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z14, kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f315759d = z14;
            this.f315760e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0;
            if (!this.f315759d || (function0 = this.f315760e) == null) {
                return;
            }
            function0.invoke();
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v93.b$n0 */
    public static final class n0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconData f315761d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n0(IconData iconData) {
            super(0);
            this.f315761d = iconData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            kotlin.jvm.functions.Function0<Unit> function0M213995b;
            IconData iconData = this.f315761d;
            if (iconData == null || (function0M213995b = iconData.m213995b()) == null) {
                return;
            }
            function0M213995b.invoke();
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315762d;

        /* renamed from: e */
        public final /* synthetic */ String f315763e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68191p f315764f;

        /* renamed from: g */
        public final /* synthetic */ boolean f315765g;

        /* renamed from: h */
        public final /* synthetic */ String f315766h;

        /* renamed from: i */
        public final /* synthetic */ String f315767i;

        /* renamed from: j */
        public final /* synthetic */ String f315768j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f315769k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315770l;

        /* renamed from: m */
        public final /* synthetic */ IconData f315771m;

        /* renamed from: n */
        public final /* synthetic */ IconData f315772n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315773o;

        /* renamed from: p */
        public final /* synthetic */ boolean f315774p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC0016l f315775q;

        /* renamed from: r */
        public final /* synthetic */ boolean f315776r;

        /* renamed from: s */
        public final /* synthetic */ int f315777s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315778t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315779u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315780v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(String str, String str2, EnumC68191p enumC68191p, boolean z14, String str3, String str4, String str5, Function1<? super String, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3) {
            super(2);
            this.f315762d = str;
            this.f315763e = str2;
            this.f315764f = enumC68191p;
            this.f315765g = z14;
            this.f315766h = str3;
            this.f315767i = str4;
            this.f315768j = str5;
            this.f315769k = function1;
            this.f315770l = z15;
            this.f315771m = iconData;
            this.f315772n = iconData2;
            this.f315773o = z16;
            this.f315774p = z17;
            this.f315775q = interfaceC0016l;
            this.f315776r = z18;
            this.f315777s = i14;
            this.f315778t = c2644v;
            this.f315779u = interfaceC21142b1;
            this.f315780v = function3;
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
                C3049b.m12472S(1478622531, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.TextInput.<anonymous> (EGDSTextInputWithLeadingIcon.kt:447)");
            }
            String str = this.f315762d;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = this.f315763e;
            EnumC68191p enumC68191p = this.f315764f;
            boolean z14 = this.f315765g;
            String str4 = this.f315766h;
            String str5 = this.f315767i;
            String str6 = this.f315768j;
            Function1<String, Unit> function1 = this.f315769k;
            boolean z15 = this.f315770l;
            IconData iconData = this.f315771m;
            IconData iconData2 = this.f315772n;
            boolean z16 = this.f315773o;
            boolean z17 = this.f315774p;
            InterfaceC0016l interfaceC0016l = this.f315775q;
            boolean z18 = this.f315776r;
            int i15 = this.f315777s;
            C2644v c2644v = this.f315778t;
            InterfaceC21142b1 interfaceC21142b1 = this.f315779u;
            Function3<Integer, C42759h, C42759h, Unit> function3 = this.f315780v;
            int i16 = IconData.f272847d;
            C77495b.m243151k(str3, enumC68191p, z14, str4, str5, str6, function1, z15, iconData, iconData2, z16, z17, interfaceC0016l, z18, str2, i15, c2644v, interfaceC21142b1, function3, interfaceC3048a, (i16 << 24) | (i16 << 27), 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: A */
        public final /* synthetic */ int f315781A;

        /* renamed from: B */
        public final /* synthetic */ int f315782B;

        /* renamed from: d */
        public final /* synthetic */ String f315783d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f315784e;

        /* renamed from: f */
        public final /* synthetic */ String f315785f;

        /* renamed from: g */
        public final /* synthetic */ String f315786g;

        /* renamed from: h */
        public final /* synthetic */ String f315787h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315788i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315789j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315790k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315791l;

        /* renamed from: m */
        public final /* synthetic */ String f315792m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315793n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0016l f315794o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f315795p;

        /* renamed from: q */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315796q;

        /* renamed from: r */
        public final /* synthetic */ String f315797r;

        /* renamed from: s */
        public final /* synthetic */ int f315798s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315799t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315800u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315801v;

        /* renamed from: w */
        public final /* synthetic */ boolean f315802w;

        /* renamed from: x */
        public final /* synthetic */ String f315803x;

        /* renamed from: y */
        public final /* synthetic */ int f315804y;

        /* renamed from: z */
        public final /* synthetic */ int f315805z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(String str, EnumC68191p enumC68191p, String str2, String str3, String str4, IconData iconData, IconData iconData2, boolean z14, boolean z15, String str5, boolean z16, InterfaceC0016l interfaceC0016l, Function1<? super String, Unit> function1, kotlin.jvm.functions.Function0<Unit> function0, String str6, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, boolean z17, String str7, int i15, int i16, int i17, int i18) {
            super(2);
            this.f315783d = str;
            this.f315784e = enumC68191p;
            this.f315785f = str2;
            this.f315786g = str3;
            this.f315787h = str4;
            this.f315788i = iconData;
            this.f315789j = iconData2;
            this.f315790k = z14;
            this.f315791l = z15;
            this.f315792m = str5;
            this.f315793n = z16;
            this.f315794o = interfaceC0016l;
            this.f315795p = function1;
            this.f315796q = function0;
            this.f315797r = str6;
            this.f315798s = i14;
            this.f315799t = c2644v;
            this.f315800u = interfaceC21142b1;
            this.f315801v = function3;
            this.f315802w = z17;
            this.f315803x = str7;
            this.f315804y = i15;
            this.f315805z = i16;
            this.f315781A = i17;
            this.f315782B = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243149i(this.f315783d, this.f315784e, this.f315785f, this.f315786g, this.f315787h, this.f315788i, this.f315789j, this.f315790k, this.f315791l, this.f315792m, this.f315793n, this.f315794o, this.f315795p, this.f315796q, this.f315797r, this.f315798s, this.f315799t, this.f315800u, this.f315801v, this.f315802w, this.f315803x, interfaceC3048a, C53512x1.m167679a(this.f315804y | 1), C53512x1.m167679a(this.f315805z), C53512x1.m167679a(this.f315781A), this.f315782B);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$q */
    public static final class q extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315806d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315807e;

        /* renamed from: f */
        public final /* synthetic */ String f315808f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z14, boolean z15, String str) {
            super(1);
            this.f315806d = z14;
            this.f315807e = z15;
            this.f315808f = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f315806d && this.f315807e) {
                C77035t.m241675z(semantics);
            }
            C77035t.m241666u0(semantics, "EGDSTextInputContainer");
            String str = this.f315808f;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f315809d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315810e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f315811f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f315812g;

        /* renamed from: h */
        public final /* synthetic */ boolean f315813h;

        /* renamed from: i */
        public final /* synthetic */ boolean f315814i;

        /* renamed from: j */
        public final /* synthetic */ String f315815j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315816k;

        /* renamed from: l */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315817l;

        /* renamed from: m */
        public final /* synthetic */ String f315818m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f315819n;

        /* renamed from: o */
        public final /* synthetic */ int f315820o;

        /* renamed from: p */
        public final /* synthetic */ int f315821p;

        /* renamed from: q */
        public final /* synthetic */ int f315822q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(boolean z14, boolean z15, Modifier modifier, InterfaceC0016l interfaceC0016l, boolean z16, boolean z17, String str, boolean z18, kotlin.jvm.functions.Function0<Unit> function0, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f315809d = z14;
            this.f315810e = z15;
            this.f315811f = modifier;
            this.f315812g = interfaceC0016l;
            this.f315813h = z16;
            this.f315814i = z17;
            this.f315815j = str;
            this.f315816k = z18;
            this.f315817l = function0;
            this.f315818m = str2;
            this.f315819n = function2;
            this.f315820o = i14;
            this.f315821p = i15;
            this.f315822q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243150j(this.f315809d, this.f315810e, this.f315811f, this.f315812g, this.f315813h, this.f315814i, this.f315815j, this.f315816k, this.f315817l, this.f315818m, this.f315819n, interfaceC3048a, C53512x1.m167679a(this.f315820o | 1), C53512x1.m167679a(this.f315821p), this.f315822q);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$s */
    public static final class s extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315823d;

        /* renamed from: e */
        public final /* synthetic */ boolean f315824e;

        /* renamed from: f */
        public final /* synthetic */ Context f315825f;

        /* renamed from: g */
        public final /* synthetic */ boolean f315826g;

        /* renamed from: h */
        public final /* synthetic */ String f315827h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315828i;

        /* renamed from: j */
        public final /* synthetic */ String f315829j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, boolean z14, Context context, boolean z15, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3) {
            super(1);
            this.f315823d = str;
            this.f315824e = z14;
            this.f315825f = context;
            this.f315826g = z15;
            this.f315827h = str2;
            this.f315828i = interfaceC53449i1;
            this.f315829j = str3;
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
            C79034i.f324407a.m248106a(semantics, this.f315823d);
            C77497d.m243193j(semantics, this.f315824e, this.f315825f);
            if (this.f315826g) {
                C77035t.m241675z(semantics);
            }
            if (!StringsKt.m130339n0(this.f315827h)) {
                C77035t.m241653o(semantics, this.f315827h);
            }
            if (this.f315828i.getValue().booleanValue()) {
                C77035t.m241613O(semantics);
            }
            if (this.f315829j.length() > 0) {
                C77035t.m241632d0(semantics, this.f315829j);
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: v93.b$t */
    public static final class t extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f315830d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f315831e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315832f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<C42759h> interfaceC53449i12) {
            super(1);
            this.f315830d = interfaceC42755d;
            this.f315831e = interfaceC53449i1;
            this.f315832f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m243171a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C77495b.m243153m(this.f315831e, it.getLayoutInput().getText().length());
            C77495b.m243155o(this.f315832f, this.f315830d.mo6764w(C42769r.m134846g(it.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m243171a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$u, reason: from Kotlin metadata */
    public static final class Function0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68191p f315833d;

        /* renamed from: e */
        public final /* synthetic */ String f315834e;

        /* renamed from: f */
        public final /* synthetic */ String f315835f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f315836g;

        /* renamed from: h */
        public final /* synthetic */ String f315837h;

        /* renamed from: i */
        public final /* synthetic */ IconData f315838i;

        /* renamed from: j */
        public final /* synthetic */ IconData f315839j;

        /* renamed from: k */
        public final /* synthetic */ String f315840k;

        /* renamed from: l */
        public final /* synthetic */ boolean f315841l;

        /* renamed from: m */
        public final /* synthetic */ boolean f315842m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315843n;

        /* renamed from: o */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315844o;

        /* renamed from: p */
        public final /* synthetic */ Function1<String, Unit> f315845p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Integer> f315846q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f315847r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Function0(EnumC68191p enumC68191p, String str, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, String str3, IconData iconData, IconData iconData2, String str4, boolean z14, boolean z15, boolean z16, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, Function1<? super String, Unit> function1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC53449i1<C42759h> interfaceC53449i13) {
            super(3);
            this.f315833d = enumC68191p;
            this.f315834e = str;
            this.f315835f = str2;
            this.f315836g = interfaceC53449i1;
            this.f315837h = str3;
            this.f315838i = iconData;
            this.f315839j = iconData2;
            this.f315840k = str4;
            this.f315841l = z14;
            this.f315842m = z15;
            this.f315843n = z16;
            this.f315844o = function3;
            this.f315845p = function1;
            this.f315846q = interfaceC53449i12;
            this.f315847r = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m243172a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-387680751, i15, -1, "com.expediagroup.egds.components.checkout.composables.input.TextInputField.<anonymous> (EGDSTextInputWithLeadingIcon.kt:585)");
            }
            int iM243152l = C77495b.m243152l(this.f315846q);
            float fM243154n = C77495b.m243154n(this.f315847r);
            EnumC68191p enumC68191p = this.f315833d;
            String str = this.f315834e;
            int i16 = i15;
            String str2 = this.f315835f;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f315836g;
            String str3 = this.f315837h;
            IconData iconData = this.f315838i;
            IconData iconData2 = this.f315839j;
            String str4 = this.f315840k;
            boolean z14 = this.f315841l;
            boolean z15 = this.f315842m;
            boolean z16 = this.f315843n;
            Function3<Integer, C42759h, C42759h, Unit> function3 = this.f315844o;
            Function1<String, Unit> function1 = this.f315845p;
            int i17 = IconData.f272847d;
            C77495b.m243145e(enumC68191p, str, str2, interfaceC53449i1, str3, iconData, iconData2, str4, z14, z15, z16, iM243152l, fM243154n, function3, function1, innerTextField, interfaceC3048a, (i17 << 15) | 3072 | (i17 << 18), (i16 << 15) & 458752, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m243172a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$v */
    public static final class v extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f315848d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68191p f315849e;

        /* renamed from: f */
        public final /* synthetic */ boolean f315850f;

        /* renamed from: g */
        public final /* synthetic */ String f315851g;

        /* renamed from: h */
        public final /* synthetic */ String f315852h;

        /* renamed from: i */
        public final /* synthetic */ String f315853i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f315854j;

        /* renamed from: k */
        public final /* synthetic */ boolean f315855k;

        /* renamed from: l */
        public final /* synthetic */ IconData f315856l;

        /* renamed from: m */
        public final /* synthetic */ IconData f315857m;

        /* renamed from: n */
        public final /* synthetic */ boolean f315858n;

        /* renamed from: o */
        public final /* synthetic */ boolean f315859o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f315860p;

        /* renamed from: q */
        public final /* synthetic */ boolean f315861q;

        /* renamed from: r */
        public final /* synthetic */ String f315862r;

        /* renamed from: s */
        public final /* synthetic */ int f315863s;

        /* renamed from: t */
        public final /* synthetic */ C2644v f315864t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC21142b1 f315865u;

        /* renamed from: v */
        public final /* synthetic */ Function3<Integer, C42759h, C42759h, Unit> f315866v;

        /* renamed from: w */
        public final /* synthetic */ int f315867w;

        /* renamed from: x */
        public final /* synthetic */ int f315868x;

        /* renamed from: y */
        public final /* synthetic */ int f315869y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(String str, EnumC68191p enumC68191p, boolean z14, String str2, String str3, String str4, Function1<? super String, Unit> function1, boolean z15, IconData iconData, IconData iconData2, boolean z16, boolean z17, InterfaceC0016l interfaceC0016l, boolean z18, String str5, int i14, C2644v c2644v, InterfaceC21142b1 interfaceC21142b1, Function3<? super Integer, ? super C42759h, ? super C42759h, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f315848d = str;
            this.f315849e = enumC68191p;
            this.f315850f = z14;
            this.f315851g = str2;
            this.f315852h = str3;
            this.f315853i = str4;
            this.f315854j = function1;
            this.f315855k = z15;
            this.f315856l = iconData;
            this.f315857m = iconData2;
            this.f315858n = z16;
            this.f315859o = z17;
            this.f315860p = interfaceC0016l;
            this.f315861q = z18;
            this.f315862r = str5;
            this.f315863s = i14;
            this.f315864t = c2644v;
            this.f315865u = interfaceC21142b1;
            this.f315866v = function3;
            this.f315867w = i15;
            this.f315868x = i16;
            this.f315869y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243151k(this.f315848d, this.f315849e, this.f315850f, this.f315851g, this.f315852h, this.f315853i, this.f315854j, this.f315855k, this.f315856l, this.f315857m, this.f315858n, this.f315859o, this.f315860p, this.f315861q, this.f315862r, this.f315863s, this.f315864t, this.f315865u, this.f315866v, interfaceC3048a, C53512x1.m167679a(this.f315867w | 1), C53512x1.m167679a(this.f315868x), this.f315869y);
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$w */
    public static final class w extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315870d;

        /* renamed from: e */
        public final /* synthetic */ String f315871e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(kotlin.jvm.functions.Function0<Unit> function0, String str) {
            super(1);
            this.f315870d = function0;
            this.f315871e = str;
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
            C77035t.m241654o0(semantics, this.f315870d != null ? C77024i.INSTANCE.m241445a() : C77024i.INSTANCE.m241448d());
            String str = this.f315871e;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: v93.b$x */
    public static final class x extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final x f315872d = new x();

        public x() {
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

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$y */
    public static final class y extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f315873d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315874e;

        /* renamed from: f */
        public final /* synthetic */ int f315875f;

        /* renamed from: g */
        public final /* synthetic */ String f315876g;

        /* renamed from: h */
        public final /* synthetic */ int f315877h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(Modifier modifier, kotlin.jvm.functions.Function0<Unit> function0, int i14, String str, int i15) {
            super(2);
            this.f315873d = modifier;
            this.f315874e = function0;
            this.f315875f = i14;
            this.f315876g = str;
            this.f315877h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77495b.m243156p(this.f315873d, this.f315874e, this.f315875f, this.f315876g, interfaceC3048a, C53512x1.m167679a(this.f315877h | 1));
        }
    }

    /* compiled from: EGDSTextInputWithLeadingIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v93.b$z */
    public static final class z extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f315878d;

        /* renamed from: e */
        public final /* synthetic */ String f315879e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f315880f;

        /* renamed from: g */
        public final /* synthetic */ String f315881g;

        /* renamed from: h */
        public final /* synthetic */ EnumC68191p f315882h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f315883i;

        /* renamed from: j */
        public final /* synthetic */ boolean f315884j;

        /* renamed from: k */
        public final /* synthetic */ int f315885k;

        /* renamed from: l */
        public final /* synthetic */ int f315886l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(int i14, String str, kotlin.jvm.functions.Function0<Unit> function0, String str2, EnumC68191p enumC68191p, Modifier modifier, boolean z14, int i15, int i16) {
            super(2);
            this.f315878d = i14;
            this.f315879e = str;
            this.f315880f = function0;
            this.f315881g = str2;
            this.f315882h = enumC68191p;
            this.f315883i = modifier;
            this.f315884j = z14;
            this.f315885k = i15;
            this.f315886l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C77495b.m243157q(this.f315878d, this.f315879e, this.f315880f, this.f315881g, this.f315882h, this.f315883i, this.f315884j, interfaceC3048a, C53512x1.m167679a(this.f315885k | 1), this.f315886l);
        }
    }

    /* renamed from: K */
    public static final boolean m243132K(kotlin.jvm.functions.Function0<Unit> function0, EnumC68191p enumC68191p, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1852840765);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1852840765, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.fakeInput (EGDSTextInputWithLeadingIcon.kt:1385)");
        }
        boolean z14 = function0 != null && (enumC68191p == EnumC68191p.f272825m || enumC68191p == EnumC68191p.f272824l);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: L */
    public static final Modifier m243133L(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1151334162);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1151334162, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.innerTextFieldModifier (EGDSTextInputWithLeadingIcon.kt:906)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(1134197524);
        boolean z14 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 384) == 256;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new f0(c3662g2);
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

    /* renamed from: M */
    public static final Function2<InterfaceC3048a, Integer, Unit> m243134M(IconData iconData, boolean z14, boolean z15, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(606011291);
        if ((i15 & 8) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(606011291, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputLeadingIcon (EGDSTextInputWithLeadingIcon.kt:935)");
        }
        InterfaceC76973a interfaceC76973aM241308e = iconData == null ? null : C76975c.m241308e(7427060, true, new g0(iconData, z14, z15, modifier), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: N */
    public static final Function2<InterfaceC3048a, Integer, Unit> m243135N(IconData iconData, EnumC68191p enumC68191p, String str, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-951201792);
        Modifier modifier2 = (i15 & 32) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 64) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-951201792, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.inputTrailingIcon (EGDSTextInputWithLeadingIcon.kt:970)");
        }
        boolean z16 = enumC68191p == EnumC68191p.f272824l && z15;
        int i16 = i14 >> 3;
        kotlin.jvm.functions.Function0<Unit> function0M243140S = m243140S(enumC68191p, function1, iconData, interfaceC53449i1, interfaceC3048a, ((i14 << 6) & 896) | (i16 & 14) | ((i14 >> 6) & 112) | (IconData.f272847d << 6) | (i16 & 7168));
        Integer numM243139R = m243139R(enumC68191p, interfaceC53449i1.getValue().booleanValue(), iconData, z16);
        InterfaceC76973a interfaceC76973aM241308e = numM243139R == null ? null : C76975c.m241308e(-484736317, true, new h0(iconData, interfaceC53449i1, numM243139R.intValue(), function0M243140S, str, enumC68191p, modifier2), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    /* renamed from: O */
    public static final int m243136O(EnumC68191p enumC68191p) {
        int i14 = e0.f315661a[enumC68191p.ordinal()];
        return i14 != 3 ? i14 != 5 ? (i14 == 6 || i14 == 7) ? C21187y.INSTANCE.m62262d() : i14 != 8 ? C21187y.INSTANCE.m62266h() : C21187y.INSTANCE.m62261c() : C21187y.INSTANCE.m62265g() : C21187y.INSTANCE.m62264f();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5 A[PHI: r8
  0x00a5: PHI (r8v17 java.lang.String) = (r8v14 java.lang.String), (r8v18 java.lang.String) binds: [B:52:0x00a3, B:48:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d1  */
    @android.annotation.SuppressLint({"ComposableModifierFactory", "ModifierFactoryExtensionFunction"})
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.p019ui.Modifier m243137P(androidx.constraintlayout.compose.ConstraintLayoutScope r12, androidx.constraintlayout.compose.C3662g r13, androidx.constraintlayout.compose.C3662g r14, boolean r15, java.lang.String r16, boolean r17, java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243137P(androidx.constraintlayout.compose.ConstraintLayoutScope, androidx.constraintlayout.compose.g, androidx.constraintlayout.compose.g, boolean, java.lang.String, boolean, java.lang.String, androidx.compose.runtime.a, int, int):androidx.compose.ui.Modifier");
    }

    /* renamed from: Q */
    public static final Modifier m243138Q(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-674072056);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-674072056, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.placeHolderModifier (EGDSTextInputWithLeadingIcon.kt:918)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(1004968244);
        boolean z15 = true;
        boolean z16 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new j0(z14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
        interfaceC3048a.mo12271u(1004971799);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(c3662g2)) && (i14 & 3072) != 2048) {
            z15 = false;
        }
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new k0(c3662g2);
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

    /* renamed from: R */
    public static final Integer m243139R(EnumC68191p enumC68191p, boolean z14, IconData iconData, boolean z15) {
        if (z15) {
            return null;
        }
        int i14 = e0.f315661a[enumC68191p.ordinal()];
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

    /* renamed from: S */
    public static final kotlin.jvm.functions.Function0<Unit> m243140S(EnumC68191p enumC68191p, Function1<? super String, Unit> function1, IconData iconData, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1485277274);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1485277274, i14, -1, "com.expediagroup.egds.components.checkout.composables.input.trailingIconClick (EGDSTextInputWithLeadingIcon.kt:1296)");
        }
        int i15 = e0.f315661a[enumC68191p.ordinal()];
        kotlin.jvm.functions.Function0<Unit> n0Var = i15 != 2 ? i15 != 3 ? i15 != 4 ? new n0(iconData) : null : new m0(interfaceC53449i1, iconData) : new l0(function1, iconData);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return n0Var;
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
    /* JADX WARN: Removed duplicated region for block: B:276:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05fc  */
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
    public static final void m243141a(@org.jetbrains.annotations.NotNull java.lang.String r54, androidx.compose.p019ui.Modifier r55, sb3.EnumC68191p r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, sb3.IconData r61, sb3.IconData r62, boolean r63, boolean r64, boolean r65, int r66, androidx.compose.foundation.text.C2644v r67, p166d2.InterfaceC21142b1 r68, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, java.lang.String r71, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r72, androidx.compose.runtime.InterfaceC3048a r73, int r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 1554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243141a(java.lang.String, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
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
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243142b(@org.jetbrains.annotations.NotNull java.lang.String r42, androidx.compose.p019ui.Modifier r43, sb3.EnumC68191p r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, sb3.IconData r49, sb3.IconData r50, boolean r51, boolean r52, boolean r53, int r54, androidx.compose.foundation.text.C2644v r55, p166d2.InterfaceC21142b1 r56, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r57, kotlin.jvm.functions.Function0<kotlin.Unit> r58, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, androidx.compose.runtime.InterfaceC3048a r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243142b(java.lang.String, androidx.compose.ui.Modifier, sb3.p, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, boolean, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final boolean m243143c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final void m243144d(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1900014536);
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
                C3049b.m12472S(-1900014536, i15, -1, "com.expediagroup.egds.components.checkout.composables.input.InputInstructions (EGDSTextInputWithLeadingIcon.kt:1225)");
            }
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C77028m.m241498f(Modifier.INSTANCE, false, g.f315685d, 1, null), C77496c.f315887a.m243176d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228479V(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 0, 65528);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(str, i14));
        }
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
    /* JADX WARN: Removed duplicated region for block: B:204:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0470  */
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
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243145e(sb3.EnumC68191p r43, java.lang.String r44, java.lang.String r45, kotlin.InterfaceC53449i1<java.lang.Boolean> r46, java.lang.String r47, sb3.IconData r48, sb3.IconData r49, java.lang.String r50, boolean r51, boolean r52, boolean r53, int r54, float r55, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r56, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r57, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.InterfaceC3048a r59, int r60, int r61, int r62) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243145e(sb3.p, java.lang.String, java.lang.String, n0.i1, java.lang.String, sb3.s, sb3.s, java.lang.String, boolean, boolean, boolean, int, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final float m243146f(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: g */
    public static final void m243147g(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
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
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243148h(java.lang.String r20, java.lang.String r21, boolean r22, androidx.compose.p019ui.Modifier r23, boolean r24, boolean r25, java.lang.String r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243148h(java.lang.String, java.lang.String, boolean, androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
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
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243149i(java.lang.String r36, sb3.EnumC68191p r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, sb3.IconData r41, sb3.IconData r42, boolean r43, boolean r44, java.lang.String r45, boolean r46, p002a0.InterfaceC0016l r47, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, java.lang.String r50, int r51, androidx.compose.foundation.text.C2644v r52, p166d2.InterfaceC21142b1 r53, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r54, boolean r55, java.lang.String r56, androidx.compose.runtime.InterfaceC3048a r57, int r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243149i(java.lang.String, sb3.p, java.lang.String, java.lang.String, java.lang.String, sb3.s, sb3.s, boolean, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, boolean, java.lang.String, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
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
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243150j(boolean r35, boolean r36, androidx.compose.p019ui.Modifier r37, p002a0.InterfaceC0016l r38, boolean r39, boolean r40, java.lang.String r41, boolean r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, java.lang.String r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243150j(boolean, boolean, androidx.compose.ui.Modifier, a0.l, boolean, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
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
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243151k(java.lang.String r42, sb3.EnumC68191p r43, boolean r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, boolean r49, sb3.IconData r50, sb3.IconData r51, boolean r52, boolean r53, p002a0.InterfaceC0016l r54, boolean r55, java.lang.String r56, int r57, androidx.compose.foundation.text.C2644v r58, p166d2.InterfaceC21142b1 r59, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super p396l2.C42759h, ? super p396l2.C42759h, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243151k(java.lang.String, sb3.p, boolean, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, boolean, sb3.s, sb3.s, boolean, boolean, a0.l, boolean, java.lang.String, int, androidx.compose.foundation.text.v, d2.b1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: l */
    public static final int m243152l(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: m */
    public static final void m243153m(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: n */
    public static final float m243154n(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: o */
    public static final void m243155o(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: p */
    public static final void m243156p(Modifier modifier, kotlin.jvm.functions.Function0<Unit> function0, int i14, String str, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-188862638);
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
                C3049b.m12472S(-188862638, i17, -1, "com.expediagroup.egds.components.checkout.composables.input.TrailingIcon (EGDSTextInputWithLeadingIcon.kt:1105)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(modifier, C42759h.m134762p(c18518c.m48426o2(interfaceC3048aMo12172C, i18) * C79031f.m248097c(interfaceC3048aMo12172C, 0)));
            interfaceC3048aMo12172C.mo12271u(-966237161);
            boolean z14 = ((i17 & 112) == 32) | ((i17 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new w(function0, str);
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
            C2801r1.m11139a(C71326e.m223049c(i14, interfaceC3048aMo12172C, (i17 >> 6) & 14), "", C77028m.m241495c(C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(c18518c.m48418n2(interfaceC3048aMo12172C, i18) * C79031f.m248097c(interfaceC3048aMo12172C, 0))), x.f315872d), C77496c.f315887a.m243180h(interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, 56, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new y(modifier, function0, i14, str, i15));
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
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243157q(int r15, java.lang.String r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, java.lang.String r18, sb3.EnumC68191p r19, androidx.compose.p019ui.Modifier r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77495b.m243157q(int, java.lang.String, kotlin.jvm.functions.Function0, java.lang.String, sb3.p, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final void m243158r(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1315225126);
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
                C3049b.m12472S(1315225126, i16, -1, "com.expediagroup.egds.components.checkout.composables.input.TrailingPaymentType (EGDSTextInputWithLeadingIcon.kt:1140)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM241497e = C77028m.m241497e(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48434p2(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), true, a0.f315629d);
            interfaceC3048aMo12172C.mo12271u(-1337542008);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b0(str);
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
            C18437j0.m46037a(new AbstractC85217a.b(AbstractC85220d.b.f350840b), i14, C77028m.m241495c(companion, c0.f315653d), "", interfaceC3048aMo12172C, (i16 & 112) | 3072, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d0(str, i14, i15));
        }
    }
}
