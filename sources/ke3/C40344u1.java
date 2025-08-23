package ke3;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.text.C2370c;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2797q1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cb3.C7835a;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.components.maps.C18502R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.accompanist.flowlayout.FlowKt;
import dd3.EnumC21643f;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import ke3.C40344u1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import me3.C52150a;
import me3.EGDSTypeheadMultiselectWithClearAttributes;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.EGDSTypeaheadNestedListItem;
import od3.EmptyResultAttributes;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import pc3.EnumC59867a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zc3.AbstractC87105b;

/* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÏ\u0001\u0010\u001a\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u008b\u0001\u0010\u001c\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010\"\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\"\u0010 \u001a\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001a/\u0010'\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010%\u001a\u00020\u000f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b'\u0010(\u001a%\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b,\u0010-\u001as\u00100\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0003¢\u0006\u0004\b0\u00101\u001a!\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0003¢\u0006\u0004\b3\u00104\u001a\u000f\u00105\u001a\u00020\u000fH\u0003¢\u0006\u0004\b5\u00106\u001a1\u0010;\u001a\u00020\u0006*\u0002072\u0006\u00109\u001a\u0002082\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b;\u0010<\u001a\u000f\u0010=\u001a\u00020\u0006H\u0003¢\u0006\u0004\b=\u0010>\u001a\u0019\u0010?\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0003¢\u0006\u0004\b?\u0010@\u001a\u0019\u0010A\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0003¢\u0006\u0004\bA\u0010@\u001a;\u0010C\u001a\u00020\u00062\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bC\u0010D\u001a=\u0010H\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00012\u0006\u0010G\u001a\u00020F2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bH\u0010I\u001a5\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020J2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bL\u0010M\u001a\u001b\u0010O\u001a\u00020\u0006*\u0002072\u0006\u0010N\u001a\u000208H\u0003¢\u0006\u0004\bO\u0010P\u001aC\u0010S\u001a\u00020\u0006*\u0002072\u0006\u0010Q\u001a\u0002082\u0006\u0010R\u001a\u0002082\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\bS\u0010T\u001a\u000f\u0010V\u001a\u00020UH\u0003¢\u0006\u0004\bV\u0010W\u001a#\u0010Z\u001a\u00020\f*\u0002072\u0006\u0010X\u001a\u0002082\u0006\u0010Y\u001a\u000208H\u0003¢\u0006\u0004\bZ\u0010[\u001a3\u0010]\u001a\u00020\f*\u0002072\u0006\u0010\\\u001a\u00020\u000f2\u0006\u0010R\u001a\u0002082\u0006\u0010N\u001a\u0002082\u0006\u0010Q\u001a\u000208H\u0003¢\u0006\u0004\b]\u0010^\u001a\u000f\u0010_\u001a\u00020UH\u0003¢\u0006\u0004\b_\u0010W\u001a\u0017\u0010a\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u0012H\u0003¢\u0006\u0004\ba\u0010b\u001a'\u0010f\u001a\u00020\u00122\u0006\u0010d\u001a\u00020c2\u0006\u0010\\\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020\u0012H\u0002¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010i\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u0012H\u0003¢\u0006\u0004\bi\u0010b\u001a%\u0010l\u001a\u00020\u00122\u0006\u0010k\u001a\u00020j2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\bl\u0010m\u001a'\u0010o\u001a\u00020\u00122\u0006\u0010d\u001a\u00020c2\u0006\u0010`\u001a\u00020\u00122\u0006\u0010n\u001a\u00020\u0012H\u0002¢\u0006\u0004\bo\u0010p\u001a\u001f\u0010q\u001a\u00020\u00122\u0006\u0010d\u001a\u00020c2\u0006\u0010`\u001a\u00020\u0012H\u0002¢\u0006\u0004\bq\u0010r\u001a+\u0010w\u001a\u00020\f*\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020s2\u0006\u0010v\u001a\u00020uH\u0003¢\u0006\u0004\bw\u0010x¨\u0006y"}, m122960d2 = {"", "Lod3/d;", "items", "Lod3/b;", "defaultAttributes", "Lkotlin/Function0;", "", "onDismissRequest", "onMyLocationClick", "Lkotlin/Function1;", "Lod3/c;", "onItemClick", "Landroidx/compose/ui/Modifier;", "modifier", "defaultItems", "", "showTypeahead", "googleAttribution", "", "onInputChange", "showLoadingContent", "inputText", "Lme3/c;", "multiSelectAttributes", "focusInputWhenShown", "showSearchInputTextItem", "P", "(Ljava/util/List;Lod3/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;ZLjava/lang/String;Lme3/c;ZZLandroidx/compose/runtime/a;III)V", "s0", "(Ljava/util/List;Lod3/b;Ljava/util/List;Ljava/lang/String;Lme3/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZZZLandroidx/compose/runtime/a;II)V", "placeholder", "K0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "inputPlaceholder", "F0", "Y", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "usesGoogleApi", "googleAttributeDescription", "C0", "(Lme3/c;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "myLocationText", "j0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "o0", "(Lme3/c;Landroidx/compose/runtime/a;I)V", "Lod3/h;", "emptyResultAttributes", "v0", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Lod3/h;Lme3/c;ZLandroidx/compose/runtime/a;II)V", "isInputEmpty", "W", "(ZLod3/h;Landroidx/compose/runtime/a;I)V", "j1", "(Landroidx/compose/runtime/a;I)Z", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "inputCloseBtnRef", "onClearClick", "M", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "h0", "(Landroidx/compose/runtime/a;I)V", "S", "(Lod3/h;Landroidx/compose/runtime/a;I)V", "U", "listItems", "a0", "(Ljava/util/List;Lme3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "dataItem", "Lod3/e;", "listItem", "e0", "(Lod3/d;Lod3/e;Lme3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lod3/g;", "nestedListItem", "l0", "(Lod3/g;Lme3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "inputDividerRef", "H0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)V", "bottomRef", "innerContentRef", "y0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLme3/c;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "m1", "(Landroidx/compose/runtime/a;I)F", "inputTextRef", "clearInputRef", "h1", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "multiSelect", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "n1", "selectedItemsTitle", "q0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", TextNodeElement.JSON_PROPERTY_TEXT, "l1", "(Landroid/content/Context;ZLjava/lang/String;)Ljava/lang/String;", "triggerLabel", "K", "Landroid/content/res/Resources;", "resources", "g1", "(Landroid/content/res/Resources;Ljava/util/List;)Ljava/lang/String;", "item", "k1", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b1", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "La0/l;", "interactionSource", "Landroidx/compose/ui/focus/y;", "focusRequester", "c1", "(Landroidx/compose/ui/Modifier;ZLa0/l;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "maps_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ke3.u1 */
/* loaded from: classes8.dex */
public final class C40344u1 {

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f156897d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f156898e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f156899f;

        /* renamed from: g */
        public final /* synthetic */ boolean f156900g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function1<? super String, Unit> function1, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, boolean z14) {
            this.f156897d = str;
            this.f156898e = function1;
            this.f156899f = eGDSTypeaheadDefaultAttributes;
            this.f156900g = z14;
        }

        /* renamed from: a */
        public final void m121229a(InterfaceC2035o1 ToolbarV2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ToolbarV2, "$this$ToolbarV2");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1313293875, i14, -1, "com.expediagroup.egds.components.maps.composables.EGDSTypeheadMultiselectWithClear.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:157)");
            }
            C40344u1.m121132K0(this.f156897d, this.f156898e, this.f156899f.getInputPlaceholder(), this.f156900g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m121229a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTypeaheadList> f156901d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f156902e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTypeaheadList> f156903f;

        /* renamed from: g */
        public final /* synthetic */ String f156904g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTypeheadMultiselectWithClearAttributes f156905h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f156906i;

        /* renamed from: j */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f156907j;

        /* renamed from: k */
        public final /* synthetic */ boolean f156908k;

        /* renamed from: l */
        public final /* synthetic */ boolean f156909l;

        /* renamed from: m */
        public final /* synthetic */ boolean f156910m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTypeaheadList> list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list2, String str, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function0<Unit> function0, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, boolean z15, boolean z16) {
            this.f156901d = list;
            this.f156902e = eGDSTypeaheadDefaultAttributes;
            this.f156903f = list2;
            this.f156904g = str;
            this.f156905h = eGDSTypeheadMultiselectWithClearAttributes;
            this.f156906i = function0;
            this.f156907j = function1;
            this.f156908k = z14;
            this.f156909l = z15;
            this.f156910m = z16;
        }

        /* renamed from: a */
        public final void m121230a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2126123725, i14, -1, "com.expediagroup.egds.components.maps.composables.EGDSTypeheadMultiselectWithClear.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:165)");
            }
            C40344u1.m121214s0(this.f156901d, this.f156902e, this.f156903f, this.f156904g, this.f156905h, this.f156906i, this.f156907j, this.f156908k, this.f156909l, this.f156910m, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121230a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f156911d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f156912e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f156913f;

        /* renamed from: g */
        public final /* synthetic */ boolean f156914g;

        /* renamed from: h */
        public final /* synthetic */ List<EGDSTypeaheadList> f156915h;

        /* renamed from: i */
        public final /* synthetic */ List<EGDSTypeaheadList> f156916i;

        /* renamed from: j */
        public final /* synthetic */ EGDSTypeheadMultiselectWithClearAttributes f156917j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f156918k;

        /* renamed from: l */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f156919l;

        /* renamed from: m */
        public final /* synthetic */ boolean f156920m;

        /* renamed from: n */
        public final /* synthetic */ boolean f156921n;

        /* renamed from: o */
        public final /* synthetic */ boolean f156922o;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Function1<? super String, Unit> function1, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, boolean z14, List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function0<Unit> function0, Function1<? super InterfaceC57374c, Unit> function12, boolean z15, boolean z16, boolean z17) {
            this.f156911d = str;
            this.f156912e = function1;
            this.f156913f = eGDSTypeaheadDefaultAttributes;
            this.f156914g = z14;
            this.f156915h = list;
            this.f156916i = list2;
            this.f156917j = eGDSTypeheadMultiselectWithClearAttributes;
            this.f156918k = function0;
            this.f156919l = function12;
            this.f156920m = z15;
            this.f156921n = z16;
            this.f156922o = z17;
        }

        /* renamed from: a */
        public final void m121231a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(409048772, i14, -1, "com.expediagroup.egds.components.maps.composables.EGDSTypeheadMultiselectWithClear.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:185)");
            }
            String str = this.f156911d;
            Function1<String, Unit> function1 = this.f156912e;
            EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes = this.f156913f;
            boolean z14 = this.f156914g;
            List<EGDSTypeaheadList> list = this.f156915h;
            List<EGDSTypeaheadList> list2 = this.f156916i;
            EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes = this.f156917j;
            Function0<Unit> function0 = this.f156918k;
            Function1<InterfaceC57374c, Unit> function12 = this.f156919l;
            boolean z15 = this.f156920m;
            boolean z16 = this.f156921n;
            boolean z17 = this.f156922o;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C40344u1.m121132K0(str, function1, eGDSTypeaheadDefaultAttributes.getInputPlaceholder(), z14, interfaceC3048a, 0);
            C40344u1.m121214s0(list, eGDSTypeaheadDefaultAttributes, list2, str, eGDSTypeheadMultiselectWithClearAttributes, function0, function12, z15, z16, z17, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121231a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f156923d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59867a f156924e;

        /* renamed from: f */
        public final /* synthetic */ String f156925f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTypeaheadListItem f156926g;

        public d(int i14, EnumC59867a enumC59867a, String str, EGDSTypeaheadListItem eGDSTypeaheadListItem) {
            this.f156923d = i14;
            this.f156924e = enumC59867a;
            this.f156925f = str;
            this.f156926g = eGDSTypeaheadListItem;
        }

        /* renamed from: a */
        public final void m121232a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-825070905, i14, -1, "com.expediagroup.egds.components.maps.composables.ListItems.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:738)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion2, 0.0f, 1, null), C40344u1.m121204n1(interfaceC3048a, 0), 0.0f, 2, null);
            int i15 = this.f156923d;
            EnumC59867a enumC59867a = this.f156924e;
            String str = this.f156925f;
            EGDSTypeaheadListItem eGDSTypeaheadListItem = this.f156926g;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strValueOf = String.valueOf(str);
            C52150a c52150a = C52150a.f208644a;
            C18470y.m46503d(i15, enumC59867a, null, strValueOf, c52150a.m163979f(interfaceC3048a, 6), interfaceC3048a, 0, 4);
            C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = eGDSTypeaheadListItem.getText();
            long jM163985l = c52150a.m163985l(interfaceC3048a, 6);
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            C2711a4.m10603b(text, null, jM163985l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228471P0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            String subtext = eGDSTypeaheadListItem.getSubtext();
            interfaceC3048a.mo12271u(-1550050178);
            if (subtext != null) {
                C2711a4.m10603b(subtext, null, c52150a.m163984k(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228473Q0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121232a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f156927d;

        public e(String str) {
            this.f156927d = str;
        }

        /* renamed from: a */
        public final void m121233a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(556176288, i14, -1, "com.expediagroup.egds.components.maps.composables.MyLocationItem.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:410)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C40344u1.m121204n1(interfaceC3048a, 0), 0.0f, 2, null);
            String str = this.f156927d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            AbstractC31158c abstractC31158cM48535D = C18522g.f60324a.m48535D(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C52150a c52150a = C52150a.f208644a;
            C18470y.m46502c(abstractC31158cM48535D, enumC59867a, c52150a.m163980g(interfaceC3048a, 6), null, null, interfaceC3048a, 48, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(str, null, c52150a.m163981h(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121233a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTypeaheadNestedListItem f156928d;

        public f(EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem) {
            this.f156928d = eGDSTypeaheadNestedListItem;
        }

        /* renamed from: a */
        public final void m121234a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1274679709, i14, -1, "com.expediagroup.egds.components.maps.composables.NestedListItems.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:794)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, C42759h.m134762p(c18518c.m48233P6(interfaceC3048a, i15) + C40344u1.m121204n1(interfaceC3048a, 0)), 0.0f, 2, null);
            EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem = this.f156928d;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM48546O = C18522g.f60324a.m48546O(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C52150a c52150a = C52150a.f208644a;
            C18470y.m46502c(abstractC31158cM48546O, enumC59867a, c52150a.m163982i(interfaceC3048a, 6), null, null, interfaceC3048a, 48, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48225O6(interfaceC3048a, i15)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = eGDSTypeaheadNestedListItem.getText();
            long jM163983j = c52150a.m163983j(interfaceC3048a, 6);
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            C2711a4.m10603b(text, null, jM163983j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228471P0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            C2711a4.m10603b(eGDSTypeaheadNestedListItem.getSubtext(), null, c52150a.m163984k(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(c72522f.m228473Q0(interfaceC3048a, i16), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121234a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC57374c> f156929d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeheadMultiselectWithClearAttributes f156930e;

        /* renamed from: f */
        public final /* synthetic */ View f156931f;

        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends InterfaceC57374c> list, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, View view) {
            this.f156929d = list;
            this.f156930e = eGDSTypeheadMultiselectWithClearAttributes;
            this.f156931f = view;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final kotlin.Unit m121237i(me3.EGDSTypeheadMultiselectWithClearAttributes r4, od3.InterfaceC57374c r5, android.view.View r6) {
            /*
                kotlin.jvm.functions.Function1 r0 = r4.m163992d()
                r0.invoke(r5)
                android.content.Context r0 = r6.getContext()
                java.lang.String r1 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                java.lang.String r4 = r4.getSelectedItemsTitle()
                java.lang.String r1 = r5.getText()
                java.lang.String r5 = r5.getSubtext()
                if (r5 == 0) goto L31
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = " "
                r2.append(r3)
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                if (r5 != 0) goto L33
            L31:
                java.lang.String r5 = ""
            L33:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r1)
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                java.lang.String r4 = ke3.C40344u1.m121162Z0(r0, r4, r5)
                r6.announceForAccessibility(r4)
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ke3.C40344u1.g.m121237i(me3.c, od3.c, android.view.View):kotlin.Unit");
        }

        /* renamed from: k */
        public static final Unit m121238k(EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, View view) {
            eGDSTypeheadMultiselectWithClearAttributes.m163990b().invoke();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.announceForAccessibility(C40344u1.m121168b1(context, eGDSTypeheadMultiselectWithClearAttributes.getSelectedItemsTitle()));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m121239h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1860428876, i14, -1, "com.expediagroup.egds.components.maps.composables.SelectedItems.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:453)");
            }
            interfaceC3048a2.mo12271u(-58656284);
            List<InterfaceC57374c> list = this.f156929d;
            final EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes = this.f156930e;
            final View view = this.f156931f;
            for (final InterfaceC57374c interfaceC57374c : list) {
                String text = interfaceC57374c.getText();
                AbstractC87105b.a aVar = AbstractC87105b.a.f360154b;
                interfaceC3048a2.mo12271u(-891340282);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes) | interfaceC3048a2.mo12203Q(interfaceC57374c) | interfaceC3048a2.mo12203Q(view);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ke3.v1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40344u1.g.m121237i(eGDSTypeheadMultiselectWithClearAttributes, interfaceC57374c, view);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C18439k0.m46043b(text, null, null, aVar, false, (Function0) objMo12199O, null, false, null, null, interfaceC3048a, 3072, 982);
                interfaceC3048a2 = interfaceC3048a;
                view = view;
            }
            interfaceC3048a2.mo12262r();
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
            AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
            String strM223057b = C71330i.m223057b(C18502R.string.typeahead_clear_all, interfaceC3048a2, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48427o3(interfaceC3048a2, C18518c.f60318b)), "TypeaheadSelectedContentClearButton");
            interfaceC3048a2.mo12271u(-58623094);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(this.f156930e) | interfaceC3048a2.mo12203Q(this.f156931f);
            final EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes2 = this.f156930e;
            final View view2 = this.f156931f;
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ke3.w1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40344u1.g.m121238k(eGDSTypeheadMultiselectWithClearAttributes2, view2);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O2, modifierM15206a, dVar, strM223057b, null, false, false, false, null, interfaceC3048a2, 3078, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m121239h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$h */
    public static final class h implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f156932d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypeheadMultiselectWithClearAttributes f156933e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f156934f;

        /* renamed from: g */
        public final /* synthetic */ List<EGDSTypeaheadList> f156935g;

        /* renamed from: h */
        public final /* synthetic */ List<EGDSTypeaheadList> f156936h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f156937i;

        /* renamed from: j */
        public final /* synthetic */ boolean f156938j;

        /* renamed from: k */
        public final /* synthetic */ String f156939k;

        /* renamed from: l */
        public final /* synthetic */ boolean f156940l;

        /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ke3.u1$h$a */
        public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f156941d;

            /* renamed from: e */
            public final /* synthetic */ EGDSTypeheadMultiselectWithClearAttributes f156942e;

            /* renamed from: f */
            public final /* synthetic */ EGDSTypeaheadDefaultAttributes f156943f;

            /* renamed from: g */
            public final /* synthetic */ List<EGDSTypeaheadList> f156944g;

            /* renamed from: h */
            public final /* synthetic */ List<EGDSTypeaheadList> f156945h;

            /* renamed from: i */
            public final /* synthetic */ Function1<InterfaceC57374c, Unit> f156946i;

            /* renamed from: j */
            public final /* synthetic */ boolean f156947j;

            /* renamed from: k */
            public final /* synthetic */ String f156948k;

            /* renamed from: l */
            public final /* synthetic */ boolean f156949l;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function0<Unit> function0, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, String str, boolean z15) {
                this.f156941d = function0;
                this.f156942e = eGDSTypeheadMultiselectWithClearAttributes;
                this.f156943f = eGDSTypeaheadDefaultAttributes;
                this.f156944g = list;
                this.f156945h = list2;
                this.f156946i = function1;
                this.f156947j = z14;
                this.f156948k = str;
                this.f156949l = z15;
            }

            /* renamed from: a */
            public final void m121241a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1963361260, i14, -1, "com.expediagroup.egds.components.maps.composables.Typeahead.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:246)");
                }
                Function0<Unit> function0 = this.f156941d;
                interfaceC3048a.mo12271u(-966927427);
                if (function0 != null) {
                    C40344u1.m121191j0(this.f156943f.getMyLocationLabel(), function0, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes = this.f156942e;
                interfaceC3048a.mo12271u(-966922695);
                if (eGDSTypeheadMultiselectWithClearAttributes != null) {
                    C40344u1.m121206o0(eGDSTypeheadMultiselectWithClearAttributes, interfaceC3048a, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                C40344u1.m121220v0(this.f156944g, this.f156945h, this.f156946i, this.f156947j, this.f156948k, this.f156943f.getEmptyResultAttributes(), this.f156942e, this.f156949l, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                m121241a(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function0<Unit> function0, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List<EGDSTypeaheadList> list, List<EGDSTypeaheadList> list2, Function1<? super InterfaceC57374c, Unit> function1, boolean z14, String str, boolean z15) {
            this.f156932d = function0;
            this.f156933e = eGDSTypeheadMultiselectWithClearAttributes;
            this.f156934f = eGDSTypeaheadDefaultAttributes;
            this.f156935g = list;
            this.f156936h = list2;
            this.f156937i = function1;
            this.f156938j = z14;
            this.f156939k = str;
            this.f156940l = z15;
        }

        /* renamed from: a */
        public final void m121240a(InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1963361260, true, new a(this.f156932d, this.f156933e, this.f156934f, this.f156935g, this.f156936h, this.f156937i, this.f156938j, this.f156939k, this.f156940l)), 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            m121240a(interfaceC2252x);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$i */
    public static final class i extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f156950d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3673l0 c3673l0) {
            super(1);
            this.f156950d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f156950d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f156951d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f156952e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f156953f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTypeheadMultiselectWithClearAttributes f156954g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f156955h;

        /* renamed from: i */
        public final /* synthetic */ EGDSTypeaheadDefaultAttributes f156956i;

        /* renamed from: j */
        public final /* synthetic */ List f156957j;

        /* renamed from: k */
        public final /* synthetic */ List f156958k;

        /* renamed from: l */
        public final /* synthetic */ Function1 f156959l;

        /* renamed from: m */
        public final /* synthetic */ boolean f156960m;

        /* renamed from: n */
        public final /* synthetic */ String f156961n;

        /* renamed from: o */
        public final /* synthetic */ boolean f156962o;

        /* renamed from: p */
        public final /* synthetic */ boolean f156963p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function0 function02, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List list, List list2, Function1 function1, boolean z14, String str, boolean z15, boolean z16) {
            super(2);
            this.f156952e = constraintLayoutScope;
            this.f156953f = function0;
            this.f156954g = eGDSTypeheadMultiselectWithClearAttributes;
            this.f156955h = function02;
            this.f156956i = eGDSTypeaheadDefaultAttributes;
            this.f156957j = list;
            this.f156958k = list2;
            this.f156959l = function1;
            this.f156960m = z14;
            this.f156961n = str;
            this.f156962o = z15;
            this.f156963p = z16;
            this.f156951d = i14;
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
            int helpersHashCode = this.f156952e.getHelpersHashCode();
            this.f156952e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f156952e;
            interfaceC3048a.mo12271u(1418285397);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            int i15 = ConstraintLayoutScope.f20191i;
            C40344u1.m121126H0(constraintLayoutScope, c3662gM15583a, interfaceC3048a, i15 | 8);
            Modifier modifierM121174d1 = C40344u1.m121174d1(constraintLayoutScope, this.f156954g != null, c3662gM15584b, c3662gM15583a, c3662gM15585c, interfaceC3048a, i15 | 8);
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 1, null);
            interfaceC3048a.mo12271u(322859958);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f156955h) | interfaceC3048a.mo12268t(this.f156956i) | interfaceC3048a.mo12203Q(this.f156954g) | interfaceC3048a.mo12203Q(this.f156957j) | interfaceC3048a.mo12203Q(this.f156958k) | interfaceC3048a.mo12268t(this.f156959l) | interfaceC3048a.mo12274v(this.f156960m) | interfaceC3048a.mo12268t(this.f156961n) | interfaceC3048a.mo12274v(this.f156962o);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(this.f156955h, this.f156954g, this.f156956i, this.f156957j, this.f156958k, this.f156959l, this.f156960m, this.f156961n, this.f156962o);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM121174d1, null, interfaceC2006f1M7340c, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
            C40344u1.m121226y0(constraintLayoutScope, c3662gM15585c, c3662gM15584b, this.f156963p, this.f156954g, this.f156956i.getGoogleAttributeDescription(), interfaceC3048a, i15 | 8, 0);
            interfaceC3048a.mo12262r();
            if (this.f156952e.getHelpersHashCode() != helpersHashCode) {
                this.f156953f.invoke();
            }
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$k */
    public static final class k implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC57374c, Unit> f156964d;

        /* renamed from: e */
        public final /* synthetic */ String f156965e;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super InterfaceC57374c, Unit> function1, String str) {
            this.f156964d = function1;
            this.f156965e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m121244i(Function1 function1, String str) {
            function1.invoke(new EGDSTypeaheadListItem(str, null, null, 6, null));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m121245k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "TypeaheadSearchContentRow");
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m121246h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1966655365, i14, -1, "com.expediagroup.egds.components.maps.composables.TypeaheadContent.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:524)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C40344u1.m121204n1(interfaceC3048a, 0), 0.0f, 2, null);
            interfaceC3048a.mo12271u(556395315);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f156964d) | interfaceC3048a.mo12268t(this.f156965e);
            final Function1<InterfaceC57374c, Unit> function1 = this.f156964d;
            final String str = this.f156965e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ke3.x1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40344u1.k.m121244i(function1, str);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7350m, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048a.mo12271u(556400281);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ke3.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40344u1.k.m121245k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null);
            String str2 = this.f156965e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            AbstractC31158c abstractC31158cM48543L = C18522g.f60324a.m48543L(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C52150a c52150a = C52150a.f208644a;
            C18470y.m46502c(abstractC31158cM48543L, enumC59867a, c52150a.m163982i(interfaceC3048a, 6), null, null, interfaceC3048a, 48, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(C71330i.m223057b(C18502R.string.typeahead_search, interfaceC3048a, 0) + " \"" + str2 + "\"", null, c52150a.m163985l(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m121246h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f156966d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C3673l0 c3673l0) {
            super(1);
            this.f156966d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f156966d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ke3.u1$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f156967d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f156968e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f156969f;

        /* renamed from: g */
        public final /* synthetic */ String f156970g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f156971h;

        /* renamed from: i */
        public final /* synthetic */ boolean f156972i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f156973j;

        /* renamed from: k */
        public final /* synthetic */ C3143y f156974k;

        /* renamed from: l */
        public final /* synthetic */ String f156975l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, Function1 function1, boolean z14, InterfaceC0016l interfaceC0016l, C3143y c3143y, String str2) {
            super(2);
            this.f156968e = constraintLayoutScope;
            this.f156969f = function0;
            this.f156970g = str;
            this.f156971h = function1;
            this.f156972i = z14;
            this.f156973j = interfaceC0016l;
            this.f156974k = c3143y;
            this.f156975l = str2;
            this.f156967d = i14;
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
            int helpersHashCode = this.f156968e.getHelpersHashCode();
            this.f156968e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f156968e;
            interfaceC3048a.mo12271u(-1489063492);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            String str = this.f156970g;
            interfaceC3048a.mo12271u(1337441017);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f156971h);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n(this.f156971h);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            int i15 = ConstraintLayoutScope.f20191i;
            C40344u1.m121135M(constraintLayoutScope, c3662gM15584b, str, (Function0) objMo12199O, interfaceC3048a, i15 | 8);
            TextStyle textStyleM228469O0 = C72522f.f292892a.m228469O0(interfaceC3048a, C72522f.f292893b);
            C52150a c52150a = C52150a.f208644a;
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228469O0, c52150a.m163978e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16252926, null);
            SolidColor solidColor = new SolidColor(c52150a.m163974a(interfaceC3048a, 6), null);
            Modifier modifierM121171c1 = C40344u1.m121171c1(C40344u1.m121186h1(constraintLayoutScope, c3662gM15583a, c3662gM15584b, interfaceC3048a, i15 | 8), this.f156972i, this.f156973j, this.f156974k, interfaceC3048a, 3456);
            String str2 = this.f156970g;
            interfaceC3048a.mo12271u(1337445041);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f156971h);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new o(this.f156971h);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2370c.m8914d(str2, (Function1) objMo12199O2, modifierM121171c1, false, false, textStyleM257796c, null, null, true, 0, 0, null, null, this.f156973j, solidColor, C76975c.m241308e(1463902172, true, new p(this.f156970g, this.f156975l), interfaceC3048a, 54), interfaceC3048a, 100663296, 199680, 7896);
            interfaceC3048a.mo12262r();
            if (this.f156968e.getHelpersHashCode() != helpersHashCode) {
                this.f156969f.invoke();
            }
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$n */
    public static final class n implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f156976d;

        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super String, Unit> function1) {
            this.f156976d = function1;
        }

        /* renamed from: a */
        public final void m121247a() {
            this.f156976d.invoke("");
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m121247a();
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$o */
    public static final class o implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f156977d;

        /* JADX WARN: Multi-variable type inference failed */
        public o(Function1<? super String, Unit> function1) {
            this.f156977d = function1;
        }

        /* renamed from: a */
        public final void m121248a(String newText) {
            Intrinsics.checkNotNullParameter(newText, "newText");
            this.f156977d.invoke(newText);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m121248a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.u1$p */
    public static final class p implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f156978d;

        /* renamed from: e */
        public final /* synthetic */ String f156979e;

        public p(String str, String str2) {
            this.f156978d = str;
            this.f156979e = str2;
        }

        /* renamed from: a */
        public final void m121249a(Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12203Q(innerTextField) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1463902172, i14, -1, "com.expediagroup.egds.components.maps.composables.TypeaheadInput.<anonymous>.<anonymous> (EGDSTypeaheadMultiselectWithClear.kt:323)");
            }
            C40344u1.m121159Y(this.f156978d, this.f156979e, interfaceC3048a, 0);
            innerTextField.invoke(interfaceC3048a, Integer.valueOf(i14 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m121249a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTypeaheadMultiselectWithClear.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.maps.composables.EGDSTypeaheadMultiselectWithClearKt$TypeaheadInput$2$1", m123675f = "EGDSTypeaheadMultiselectWithClear.kt", m123676l = {341}, m123677m = "invokeSuspend")
    /* renamed from: ke3.u1$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f156980d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f156981e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3514p2 f156982f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C3143y c3143y, InterfaceC3514p2 interfaceC3514p2, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f156981e = c3143y;
            this.f156982f = interfaceC3514p2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f156981e, this.f156982f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f156980d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f156981e.m13095g();
                this.f156980d = 1;
                if (C84143y0.m264760b(100L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC3514p2 interfaceC3514p2 = this.f156982f;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14994a();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((q) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final Unit m121112A0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m121114B0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m121226y0(constraintLayoutScope, c3662g, c3662g2, z14, eGDSTypeheadMultiselectWithClearAttributes, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121116C0(final me3.EGDSTypeheadMultiselectWithClearAttributes r19, boolean r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40344u1.m121116C0(me3.c, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D0 */
    public static final Unit m121118D0(EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes) {
        eGDSTypeheadMultiselectWithClearAttributes.m163991c().invoke();
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m121120E0(EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, boolean z14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m121116C0(eGDSTypeheadMultiselectWithClearAttributes, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final void m121122F0(final String str, final Function1<? super String, Unit> function1, final String str2, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        String str3;
        int i15;
        Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1682619318);
        if ((i14 & 6) == 0) {
            str3 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str3) ? 4 : 2) | i14;
        } else {
            str3 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1682619318, i15, -1, "com.expediagroup.egds.components.maps.composables.TypeaheadInput (EGDSTypeaheadMultiselectWithClear.kt:301)");
            }
            interfaceC3048aMo12172C.mo12271u(-1478499890);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1478498024);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O4;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O5, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new l(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new m(constraintLayoutScope, 6, pairM15574j.m122968b(), str3, function12, z14, interfaceC0016l, c3143y, str2)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (z14) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-1478454615);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC3514p2);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new q(c3143y, interfaceC3514p2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O6, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121124G0(str, function1, str2, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G0 */
    public static final Unit m121124G0(String str, Function1 function1, String str2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121122F0(str, function1, str2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final void m121126H0(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(109671394);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(109671394, i15, -1, "com.expediagroup.egds.components.maps.composables.TypeaheadInputDivider (EGDSTypeaheadMultiselectWithClear.kt:830)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-2050099906);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ke3.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40344u1.m121128I0((C3660f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C2043r1.m7573h(C2043r1.m7574i(C1882e.m6778d(constraintLayoutScope.m15580o(companion, c3662g, (Function1) objMo12199O), C52150a.f208644a.m163987n(interfaceC3048aMo12172C, 6), null, 2, null), C18518c.f60317a.m48241Q6(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121130J0(constraintLayoutScope, c3662g, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I0 */
    public static final Unit m121128I0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m121130J0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121126H0(constraintLayoutScope, c3662g, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m121131K(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-310072106);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-310072106, i15, -1, "com.expediagroup.egds.components.maps.composables.AnnounceTypeaheadShown (EGDSTypeaheadMultiselectWithClear.kt:986)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            view.announceForAccessibility(C37921a.m113651c(view.getContext(), C18502R.string.accessibility_typeahead_open).m113662l(PillElement.JSON_PROPERTY_LABEL, str).m113657b().toString());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121133L(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K0 */
    public static final void m121132K0(String str, Function1<? super String, Unit> function1, String str2, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        final Function1<? super String, Unit> function12;
        final String str4;
        final boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1701132947);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            str4 = str2;
            function12 = function1;
            str3 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1701132947, i15, -1, "com.expediagroup.egds.components.maps.composables.TypeaheadToolbarInput (EGDSTypeaheadMultiselectWithClear.kt:280)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, m121201m1(interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            m121122F0(str, function1, str2, z14, interfaceC3048aMo12172C, i15 & 8190);
            str3 = str;
            function12 = function1;
            str4 = str2;
            z15 = z14;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121134L0(str3, function12, str4, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m121133L(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121131K(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m121134L0(String str, Function1 function1, String str2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121132K0(str, function1, str2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m121135M(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, final String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-7235238);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-7235238, i15, -1, "com.expediagroup.egds.components.maps.composables.ClearInputButton (EGDSTypeaheadMultiselectWithClear.kt:591)");
            }
            if (str.length() > 0) {
                Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12271u(1058232891);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ke3.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40344u1.m121137N((C3660f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2797q1.m11118a(function0, C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7587v, c3662g, (Function1) objMo12199O), "TypeaheadClearInputButton"), false, null, C40285b.f156714a.m121020a(), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 24576, 12);
                function02 = function0;
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121139O(constraintLayoutScope, c3662g, str, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m121137N(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m121139O(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121135M(constraintLayoutScope, c3662g, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121141P(@org.jetbrains.annotations.NotNull final java.util.List<od3.EGDSTypeaheadList> r34, @org.jetbrains.annotations.NotNull final od3.EGDSTypeaheadDefaultAttributes r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super od3.InterfaceC57374c, kotlin.Unit> r38, androidx.compose.p019ui.Modifier r39, java.util.List<od3.EGDSTypeaheadList> r40, boolean r41, boolean r42, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43, boolean r44, java.lang.String r45, me3.EGDSTypeheadMultiselectWithClearAttributes r46, boolean r47, boolean r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40344u1.m121141P(java.util.List, od3.b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.util.List, boolean, boolean, kotlin.jvm.functions.Function1, boolean, java.lang.String, me3.c, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: Q */
    public static final Unit m121143Q(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m121145R(List list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, Function0 function0, Function0 function02, Function1 function1, Modifier modifier, List list2, boolean z14, boolean z15, Function1 function12, boolean z16, String str, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, boolean z17, boolean z18, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m121141P(list, eGDSTypeaheadDefaultAttributes, function0, function02, function1, modifier, list2, z14, z15, function12, z16, str, eGDSTypeheadMultiselectWithClearAttributes, z17, z18, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m121147S(final EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1956134295);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1956134295, i15, -1, "com.expediagroup.egds.components.maps.composables.EmptyResultFallback (EGDSTypeaheadMultiselectWithClear.kt:630)");
            }
            if (emptyResultAttributes != null) {
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C52150a.f208644a.m163979f(interfaceC3048aMo12172C, 6), null, null, interfaceC3048aMo12172C, 48, 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                String emptyResultsMessage1 = emptyResultAttributes.getEmptyResultsMessage1();
                C33519j.Companion companion = C33519j.INSTANCE;
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(emptyResultsMessage1, null, false, null, null, companion.m99525a(), 30, null);
                AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                int i16 = EGDSTypographyAttributes.f58720g;
                int i17 = AbstractC52077e.p.f208309k;
                C18400a1.m45685a(companion2, eGDSTypographyAttributes, pVar, interfaceC3048aMo12172C, (i17 << 6) | (i16 << 3) | 6, 0);
                C18400a1.m45685a(companion2, new EGDSTypographyAttributes(emptyResultAttributes.getEmptyResultsMessage2(), null, false, null, null, companion.m99525a(), 30, null), pVar, interfaceC3048aMo12172C, (i16 << 3) | 6 | (i17 << 6), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121149T(emptyResultAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m121149T(EmptyResultAttributes emptyResultAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121147S(emptyResultAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m121151U(final EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1912163774);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1912163774, i15, -1, "com.expediagroup.egds.components.maps.composables.EmptyResultPlaceHolder (EGDSTypeaheadMultiselectWithClear.kt:658)");
            }
            if (emptyResultAttributes != null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C52150a.f208644a.m163979f(interfaceC3048aMo12172C, 6), null, null, interfaceC3048a2, 48, 24);
                C18400a1.m45685a(null, new EGDSTypographyAttributes(emptyResultAttributes.getEmptyResultsPlaceholder(), null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null), AbstractC52077e.p.f208300b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.p.f208309k << 6), 1);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121153V(emptyResultAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m121153V(EmptyResultAttributes emptyResultAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121151U(emptyResultAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m121155W(final boolean z14, final EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(948269282);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(948269282, i15, -1, "com.expediagroup.egds.components.maps.composables.EmptyResults (EGDSTypeaheadMultiselectWithClear.kt:558)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7571f, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i16) + m121204n1(interfaceC3048aMo12172C, 0)), c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-140750841);
                m121151U(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-140676534);
                m121147S(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121157X(z14, emptyResultAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m121157X(boolean z14, EmptyResultAttributes emptyResultAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121155W(z14, emptyResultAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m121159Y(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1652688339);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1652688339, i15, -1, "com.expediagroup.egds.components.maps.composables.InputPlaceholder (EGDSTypeaheadMultiselectWithClear.kt:350)");
            }
            if (str.length() == 0) {
                TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228469O0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str2, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadInputPlaceholder"), 0.0f, 0.0f, C18518c.f60317a.m48201L6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), C52150a.f208644a.m163977d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, textStyleM32277c, interfaceC3048a2, (i15 >> 3) & 14, 3120, 55288);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121161Z(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m121161Z(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121159Y(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m121164a0(final List<EGDSTypeaheadList> list, final EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, final Function1<? super InterfaceC57374c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(636725818);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(636725818, i16, -1, "com.expediagroup.egds.components.maps.composables.ListContent (EGDSTypeaheadMultiselectWithClear.kt:680)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadContent");
            int i17 = 0;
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
            interfaceC3048aMo12172C.mo12271u(-1516128586);
            for (EGDSTypeaheadList eGDSTypeaheadList : list) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1519254846);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = new Function1() { // from class: ke3.d1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40344u1.m121167b0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(companion2, true, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i17);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                String listTitle = eGDSTypeaheadList.getListTitle();
                interfaceC3048aMo12172C.mo12271u(-526956049);
                if (listTitle == null) {
                    i15 = 0;
                } else {
                    long jM163986m = C52150a.f208644a.m163986m(interfaceC3048aMo12172C, 6);
                    TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228475R0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    Modifier modifierM7349l = C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i18) + m121204n1(interfaceC3048aMo12172C, 0)), c18518c.m48120B5(interfaceC3048aMo12172C, i18));
                    interfaceC3048aMo12172C.mo12271u(546540567);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == companion3.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: ke3.e1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C40344u1.m121170c0((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i15 = 0;
                    C2711a4.m10603b(listTitle, C77028m.m241498f(modifierM7349l, false, (Function1) objMo12199O2, 1, null), jM163986m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048aMo12172C, 0, 0, 65528);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-526930823);
                Iterator<T> it = eGDSTypeaheadList.m179181f().iterator();
                while (it.hasNext()) {
                    int i19 = i16 << 3;
                    m121176e0(eGDSTypeaheadList, (EGDSTypeaheadListItem) it.next(), eGDSTypeheadMultiselectWithClearAttributes, function1, interfaceC3048aMo12172C, EGDSTypeaheadList.f227995f | (EGDSTypeaheadListItem.f228001d << 3) | (i19 & 896) | (i19 & 7168));
                    i16 = i16;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                i17 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121173d0(list, eGDSTypeheadMultiselectWithClearAttributes, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m121167b0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "TypeaheadContentList");
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final String m121168b1(Context context, String str) {
        return C37921a.m113651c(context, C18502R.string.accessibility_typeahead_clear_all_select).m113662l("list_item_title", str).m113657b().toString();
    }

    /* renamed from: c0 */
    public static final Unit m121170c0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final Modifier m121171c1(Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, C3143y c3143y, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(391905987);
        if (C3049b.m12463J()) {
            C3049b.m12472S(391905987, i14, -1, "com.expediagroup.egds.components.maps.composables.configureFocusRequester (EGDSTypeaheadMultiselectWithClear.kt:1037)");
        }
        if (z14) {
            modifier = C3144z.m13102a(FocusableKt.m6656b(modifier, true, interfaceC0016l), c3143y);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: d0 */
    public static final Unit m121173d0(List list, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121164a0(list, eGDSTypeheadMultiselectWithClearAttributes, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final Modifier m121174d1(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, final C3662g c3662g2, final C3662g c3662g3, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM15580o;
        interfaceC3048a.mo12271u(1015416555);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1015416555, i14, -1, "com.expediagroup.egds.components.maps.composables.contentModifier (EGDSTypeaheadMultiselectWithClear.kt:927)");
        }
        if (m121192j1(interfaceC3048a, 0) || z14) {
            interfaceC3048a.mo12271u(-626163269);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-1959858375);
            boolean z15 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(c3662g3)) || (i14 & 24576) == 16384);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ke3.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40344u1.m121180f1(c3662g2, c3662g3, (C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7571f, c3662g, (Function1) objMo12199O);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-626406061);
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null);
            interfaceC3048a.mo12271u(-1959866083);
            boolean z16 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(c3662g3)) || (i14 & 24576) == 16384);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ke3.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40344u1.m121177e1(c3662g2, c3662g3, (C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7563G, c3662g, (Function1) objMo12199O2);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15580o;
    }

    /* renamed from: e0 */
    public static final void m121176e0(final EGDSTypeaheadList eGDSTypeaheadList, final EGDSTypeaheadListItem eGDSTypeaheadListItem, final EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, final Function1<? super InterfaceC57374c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1865953764);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSTypeaheadList) : interfaceC3048aMo12172C.mo12203Q(eGDSTypeaheadList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSTypeaheadListItem) : interfaceC3048aMo12172C.mo12203Q(eGDSTypeaheadListItem) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1865953764, i15, -1, "com.expediagroup.egds.components.maps.composables.ListItems (EGDSTypeaheadMultiselectWithClear.kt:723)");
            }
            int listItemIcon = eGDSTypeaheadList.getListItemIcon();
            EnumC59867a listItemIconSize = eGDSTypeaheadList.getListItemIconSize();
            String listItemIconContentDescription = eGDSTypeaheadList.getListItemIconContentDescription();
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            interfaceC3048aMo12172C.mo12271u(-959086450);
            boolean z14 = false;
            boolean z15 = (i15 & 7168) == 2048;
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(eGDSTypeaheadListItem))) {
                z14 = true;
            }
            boolean zMo12203Q = z15 | z14 | interfaceC3048aMo12172C.mo12203Q(view) | interfaceC3048aMo12172C.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ke3.i1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40344u1.m121179f0(function1, eGDSTypeaheadListItem, view, eGDSTypeheadMultiselectWithClearAttributes);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-825070905, true, new d(listItemIcon, listItemIconSize, listItemIconContentDescription, eGDSTypeaheadListItem), interfaceC3048aMo12172C, 54);
            int i16 = i15;
            C18429g.m45916c(null, null, false, false, false, (Function0) objMo12199O, interfaceC76973aM241308e, interfaceC3048aMo12172C, 1572864, 31);
            Iterator<T> it = eGDSTypeaheadListItem.m179183b().iterator();
            while (it.hasNext()) {
                int i17 = i16 >> 3;
                m121197l0((EGDSTypeaheadNestedListItem) it.next(), eGDSTypeheadMultiselectWithClearAttributes, function1, interfaceC3048aMo12172C, EGDSTypeaheadNestedListItem.f228005c | (i17 & 112) | (i17 & 896));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121182g0(eGDSTypeaheadList, eGDSTypeaheadListItem, eGDSTypeheadMultiselectWithClearAttributes, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e1 */
    public static final Unit m121177e1(C3662g c3662g, C3662g c3662g2, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), c3662g2.getTop(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m121179f0(Function1 function1, EGDSTypeaheadListItem eGDSTypeaheadListItem, View view, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes) {
        function1.invoke(eGDSTypeaheadListItem);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.announceForAccessibility(m121198l1(context, eGDSTypeheadMultiselectWithClearAttributes != null, eGDSTypeaheadListItem.getText()));
        return Unit.f159932a;
    }

    /* renamed from: f1 */
    public static final Unit m121180f1(C3662g c3662g, C3662g c3662g2, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), c3662g2.getTop(), 0.0f, 0.0f, 6, null);
        constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m121182g0(EGDSTypeaheadList eGDSTypeaheadList, EGDSTypeaheadListItem eGDSTypeaheadListItem, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121176e0(eGDSTypeaheadList, eGDSTypeaheadListItem, eGDSTypeheadMultiselectWithClearAttributes, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g1 */
    public static final String m121183g1(Resources resources, List<EGDSTypeaheadList> list) throws Resources.NotFoundException {
        List<EGDSTypeaheadList> list2 = list;
        String quantityString = resources.getQuantityString(C18502R.plurals.accessibility_typeahead_content_results_TEMPLATE, list2.size());
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return C37921a.m113653e(quantityString).m113661k("count", list2.size()).m113657b().toString();
    }

    /* renamed from: h0 */
    public static final void m121185h0(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(129286129);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(129286129, i14, -1, "com.expediagroup.egds.components.maps.composables.LoadingContent (EGDSTypeaheadMultiselectWithClear.kt:613)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadLoadingContent");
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
            interfaceC3048aMo12172C.mo12271u(-1020718183);
            for (int i15 = 0; i15 < 3; i15++) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i16) + m121204n1(interfaceC3048aMo12172C, 0)), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121188i0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h1 */
    public static final Modifier m121186h1(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, final C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1282890050);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1282890050, i14, -1, "com.expediagroup.egds.components.maps.composables.inputTextModifier (EGDSTypeaheadMultiselectWithClear.kt:903)");
        }
        boolean z14 = true;
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48209M6(interfaceC3048a, i15), 0.0f, c18518c.m48217N6(interfaceC3048a, i15), 0.0f, 10, null);
        interfaceC3048a.mo12271u(202647923);
        if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(c3662g2)) && (i14 & 384) != 256) {
            z14 = false;
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: ke3.c1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C40344u1.m121189i1(c3662g2, (C3660f) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7352o, c3662g, (Function1) objMo12199O), "TypeaheadInput");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* renamed from: i0 */
    public static final Unit m121188i0(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121185h0(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i1 */
    public static final Unit m121189i1(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), c3662g.getStart(), 0.0f, 0.0f, 6, null);
        C3660f.m15635e(constrainAs, c3662g, 0.0f, 2, null);
        constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m121191j0(final String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2111115797);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2111115797, i15, -1, "com.expediagroup.egds.components.maps.composables.MyLocationItem (EGDSTypeaheadMultiselectWithClear.kt:405)");
            }
            function02 = function0;
            C18429g.m45916c(C3519q2.m15206a(Modifier.INSTANCE, "TypeaheadMyLocation"), null, false, false, false, function02, C76975c.m241308e(556176288, true, new e(str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 12) & 458752) | 1572870, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121194k0(str, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j1 */
    public static final boolean m121192j1(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(694989836);
        if (C3049b.m12463J()) {
            C3049b.m12472S(694989836, i14, -1, "com.expediagroup.egds.components.maps.composables.isSmallScreenSize (EGDSTypeaheadMultiselectWithClear.kt:579)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp <= ((int) C18518c.f60317a.m48234Q(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: k0 */
    public static final Unit m121194k0(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121191j0(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k1 */
    public static final String m121195k1(Context context, String str, String str2) {
        return C37921a.m113651c(context, C18502R.string.accessibility_typeahead_pill_select_remove_TEMPLATE).m113662l("list_item_title", str).m113662l("list_item", str2).m113657b().toString();
    }

    /* renamed from: l0 */
    public static final void m121197l0(final EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem, final EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, final Function1<? super InterfaceC57374c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2020243372);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSTypeaheadNestedListItem) : interfaceC3048aMo12172C.mo12203Q(eGDSTypeaheadNestedListItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2020243372, i15, -1, "com.expediagroup.egds.components.maps.composables.NestedListItems (EGDSTypeaheadMultiselectWithClear.kt:781)");
            }
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(-261624538);
            boolean zMo12203Q = ((i15 & 896) == 256) | ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(eGDSTypeaheadNestedListItem))) | interfaceC3048aMo12172C.mo12203Q(view) | interfaceC3048aMo12172C.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ke3.l1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40344u1.m121200m0(function1, eGDSTypeaheadNestedListItem, view, eGDSTypeheadMultiselectWithClearAttributes);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18429g.m45916c(null, null, false, false, false, (Function0) objMo12199O, C76975c.m241308e(-1274679709, true, new f(eGDSTypeaheadNestedListItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121203n0(eGDSTypeaheadNestedListItem, eGDSTypeheadMultiselectWithClearAttributes, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l1 */
    public static final String m121198l1(Context context, boolean z14, String str) {
        return z14 ? C37921a.m113651c(context, C18502R.string.accessibility_typeahead_item_selected_multi_select).m113662l("list_item", str).m113657b().toString() : C37921a.m113651c(context, C18502R.string.accessibility_typeahead_item_selected_default).m113662l("list_item", str).m113657b().toString();
    }

    /* renamed from: m0 */
    public static final Unit m121200m0(Function1 function1, EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem, View view, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes) {
        function1.invoke(eGDSTypeaheadNestedListItem);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.announceForAccessibility(m121198l1(context, eGDSTypeheadMultiselectWithClearAttributes != null, eGDSTypeaheadNestedListItem.getText()));
        return Unit.f159932a;
    }

    /* renamed from: m1 */
    public static final float m121201m1(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48444q4;
        interfaceC3048a.mo12271u(-2021952710);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2021952710, i14, -1, "com.expediagroup.egds.components.maps.composables.toolBarMinHeight (EGDSTypeaheadMultiselectWithClear.kt:895)");
        }
        if (m121192j1(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1672441493);
            fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(1672439979);
            fM48444q4 = C18518c.f60317a.m48249R6(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    /* renamed from: n0 */
    public static final Unit m121203n0(EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121197l0(eGDSTypeaheadNestedListItem, eGDSTypeheadMultiselectWithClearAttributes, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n1 */
    public static final float m121204n1(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-676702565);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-676702565, i14, -1, "com.expediagroup.egds.components.maps.composables.typeaheadContentInnerSpacing (EGDSTypeaheadMultiselectWithClear.kt:949)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM134762p = C42759h.m134762p(c18518c.m48209M6(interfaceC3048a, i15) - c18518c.m48343e(interfaceC3048a, i15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: o0 */
    public static final void m121206o0(final EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(154082793);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSTypeheadMultiselectWithClearAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(154082793, i15, -1, "com.expediagroup.egds.components.maps.composables.SelectedItems (EGDSTypeaheadMultiselectWithClear.kt:435)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            List<InterfaceC57374c> listM163993e = eGDSTypeheadMultiselectWithClearAttributes.m163993e();
            if (!listM163993e.isEmpty()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(companion, m121204n1(interfaceC3048aMo12172C, 0), 0.0f, 2, null), "TypeaheadSelectedContent");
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
                C2044s c2044s = C2044s.f10280a;
                m121210q0(eGDSTypeheadMultiselectWithClearAttributes.getSelectedItemsTitle(), interfaceC3048aMo12172C, 0);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                FlowKt.m49506c(C1998d1.m7349l(companion, c18518c.m48343e(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), null, null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), null, C76975c.m241308e(-1860428876, true, new g(listM163993e, eGDSTypeheadMultiselectWithClearAttributes, view), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 86);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121208p0(eGDSTypeheadMultiselectWithClearAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m121208p0(EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121206o0(eGDSTypeheadMultiselectWithClearAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final void m121210q0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-96543754);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-96543754, i15, -1, "com.expediagroup.egds.components.maps.composables.SelectedItemsTitle (EGDSTypeaheadMultiselectWithClear.kt:957)");
            }
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228475R0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
            long jM163986m = C52150a.f208644a.m163986m(interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C1998d1.m7349l(companion, c18518c.m48343e(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "TypeaheadSelectedContentTitle"), jM163986m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40344u1.m121212r0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final Unit m121212r0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121210q0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121214s0(final java.util.List<od3.EGDSTypeaheadList> r28, final od3.EGDSTypeaheadDefaultAttributes r29, final java.util.List<od3.EGDSTypeaheadList> r30, final java.lang.String r31, final me3.EGDSTypeheadMultiselectWithClearAttributes r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super od3.InterfaceC57374c, kotlin.Unit> r34, boolean r35, boolean r36, boolean r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40344u1.m121214s0(java.util.List, od3.b, java.util.List, java.lang.String, me3.c, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t0 */
    public static final Unit m121216t0(InterfaceC57374c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m121218u0(List list, EGDSTypeaheadDefaultAttributes eGDSTypeaheadDefaultAttributes, List list2, String str, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, Function0 function0, Function1 function1, boolean z14, boolean z15, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121214s0(list, eGDSTypeaheadDefaultAttributes, list2, str, eGDSTypeheadMultiselectWithClearAttributes, function0, function1, z14, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110  */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121220v0(final java.util.List<od3.EGDSTypeaheadList> r21, final java.util.List<od3.EGDSTypeaheadList> r22, final kotlin.jvm.functions.Function1<? super od3.InterfaceC57374c, kotlin.Unit> r23, boolean r24, java.lang.String r25, od3.EmptyResultAttributes r26, final me3.EGDSTypeheadMultiselectWithClearAttributes r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40344u1.m121220v0(java.util.List, java.util.List, kotlin.jvm.functions.Function1, boolean, java.lang.String, od3.h, me3.c, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w0 */
    public static final Unit m121222w0(Function1 function1, String str) {
        function1.invoke(new EGDSTypeaheadListItem(str, null, null, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m121224x0(List list, List list2, Function1 function1, boolean z14, String str, EmptyResultAttributes emptyResultAttributes, EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121220v0(list, list2, function1, z14, str, emptyResultAttributes, eGDSTypeheadMultiselectWithClearAttributes, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0135  */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121226y0(final androidx.constraintlayout.compose.ConstraintLayoutScope r31, final androidx.constraintlayout.compose.C3662g r32, final androidx.constraintlayout.compose.C3662g r33, boolean r34, final me3.EGDSTypeheadMultiselectWithClearAttributes r35, java.lang.String r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40344u1.m121226y0(androidx.constraintlayout.compose.ConstraintLayoutScope, androidx.constraintlayout.compose.g, androidx.constraintlayout.compose.g, boolean, me3.c, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z0 */
    public static final Unit m121228z0(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }
}
