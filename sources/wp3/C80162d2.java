package wp3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.C53447i;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;

/* compiled from: RememberComposeBitmapDescriptor.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"", "", C20312i.a.f69511n, "Lkotlin/Function0;", "", "content", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)Lcom/google/android/gms/maps/model/BitmapDescriptor;", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/compose/runtime/c;", "compositionContext", "e", "(Landroid/view/ViewGroup;Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)Lcom/google/android/gms/maps/model/BitmapDescriptor;", "currentContent", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.d2 */
/* loaded from: classes10.dex */
public final class C80162d2 {
    @NotNull
    /* renamed from: c */
    public static final BitmapDescriptor m253308c(@NotNull Object[] keys, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(content, "content");
        interfaceC3048a.mo12197N(1029749567);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1029749567, i14, -1, "com.google.maps.android.compose.rememberComposeBitmapDescriptor (RememberComposeBitmapDescriptor.kt:22)");
        }
        Object objMo12231e = interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) objMo12231e;
        AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048a, 0);
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(content, interfaceC3048a, (i14 >> 3) & 14);
        SpreadBuilder spreadBuilder = new SpreadBuilder(4);
        spreadBuilder.m123868a(viewGroup);
        spreadBuilder.m123868a(abstractC3050cM167448d);
        spreadBuilder.m123868a(m253309d(interfaceC53426d3M167631r));
        spreadBuilder.m123869b(keys);
        Object[] objArrM123871d = spreadBuilder.m123871d(new Object[spreadBuilder.m123870c()]);
        interfaceC3048a.mo12197N(-568225417);
        boolean zMo12268t = false;
        for (Object obj : objArrM123871d) {
            zMo12268t |= interfaceC3048a.mo12268t(obj);
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m253310e(viewGroup, abstractC3050cM167448d, m253309d(interfaceC53426d3M167631r));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return bitmapDescriptor;
    }

    /* renamed from: d */
    public static final Function2<InterfaceC3048a, Integer, Unit> m253309d(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final BitmapDescriptor m253310e(ViewGroup viewGroup, AbstractC3050c abstractC3050c, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        Canvas canvas = new Canvas();
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setParentCompositionContext(abstractC3050c);
        composeView.setContent(function2);
        viewGroup.addView(composeView);
        composeView.draw(canvas);
        composeView.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), Integer.MIN_VALUE));
        composeView.layout(0, 0, composeView.getMeasuredWidth(), composeView.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(composeView.getMeasuredWidth(), composeView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        composeView.draw(new Canvas(bitmapCreateBitmap));
        viewGroup.removeView(composeView);
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }
}
