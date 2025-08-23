package com.p063eg.shareduicomponents.common.typeahead;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.Bounds;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadAction;
import com.p063eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import od3.InterfaceC57374c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: TypeAheadComponent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aQ\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0083\u0001\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b²\u0006\u000e\u0010\u0014\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "typeaheadData", "", "showTypeahead", "Lkotlin/Function0;", "Lcom/expedia/android/maps/api/Bounds;", "visibleBounds", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "", "eventHandler", "TypeAhead", "(Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;", "viewModel", "Landroid/content/Context;", "context", "showSearchInputTextItem", "showTypeAhead", "showLoadingSkeleton", "", "regionId", "hideTypeAhead", "EGDSTypeaheadUi", "(Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;Lkotlin/jvm/functions/Function1;Landroid/content/Context;ZZZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class TypeAheadComponentKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EGDSTypeaheadUi(androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.common.typeahead.TypeaheadAction, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final android.content.Context r39, boolean r40, final boolean r41, final boolean r42, kotlin.jvm.functions.Function0<com.expedia.android.maps.api.Bounds> r43, java.lang.String r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.TypeAheadComponentKt.EGDSTypeaheadUi(androidx.compose.ui.Modifier, com.eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel, kotlin.jvm.functions.Function1, android.content.Context, boolean, boolean, boolean, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSTypeaheadUi$lambda$11$lambda$10(TypeaheadViewModel typeaheadViewModel, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String value = typeaheadViewModel.getInputValue().getValue();
        if (value.length() == 0) {
            value = typeaheadViewModel.getTypeaheadData().getTextFieldPlaceHolder();
        }
        C77035t.m241632d0(semantics, value);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSTypeaheadUi$lambda$13$lambda$12(Function1 function1) {
        function1.invoke(TypeaheadAction.MyLocationSelected.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSTypeaheadUi$lambda$15$lambda$14(Function1 function1, TypeaheadViewModel typeaheadViewModel, Function0 function0) {
        function1.invoke(new TypeaheadAction.RequestDismiss(typeaheadViewModel.getInputValue().getValue().length() == 0));
        typeaheadViewModel.onDismissRequest(function1);
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSTypeaheadUi$lambda$17$lambda$16(TypeaheadViewModel typeaheadViewModel, Function1 function1, Context context, Function0 function0, InterfaceC57374c typeaheadItem) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        typeaheadViewModel.onItemClick(typeaheadItem, function1, resources);
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSTypeaheadUi$lambda$19$lambda$18(TypeaheadViewModel typeaheadViewModel, Context context, Function0 function0, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        typeaheadViewModel.onInputChanged(it);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        typeaheadViewModel.getSuggestions(false, resources, (Bounds) function0.invoke(), str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSTypeaheadUi$lambda$20(Modifier modifier, TypeaheadViewModel typeaheadViewModel, Function1 function1, Context context, boolean z14, boolean z15, boolean z16, Function0 function0, String str, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        EGDSTypeaheadUi(modifier, typeaheadViewModel, function1, context, z14, z15, z16, function0, str, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TypeAhead(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.common.typeahead.TypeaheadData r20, boolean r21, kotlin.jvm.functions.Function0<com.expedia.android.maps.api.Bounds> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.common.typeahead.TypeaheadAction, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.TypeAheadComponentKt.TypeAhead(androidx.compose.ui.Modifier, com.eg.shareduicomponents.common.typeahead.TypeaheadData, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    private static final boolean TypeAhead$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void TypeAhead$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeAhead$lambda$6$lambda$5(TypeaheadData typeaheadData, InterfaceC53449i1 interfaceC53449i1) {
        if (!typeaheadData.getMultiSelect()) {
            TypeAhead$lambda$4(interfaceC53449i1, false);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeAhead$lambda$7(Modifier modifier, TypeaheadData typeaheadData, boolean z14, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        TypeAhead(modifier, typeaheadData, z14, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
