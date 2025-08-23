package com.expedia.productdetails.template.view;

import ah1.C0878u;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventMessages;
import com.expedia.productdetails.template.viewmodel.ProductTemplateComponentWrapperViewModel;
import com.expedia.productdetails.template.viewmodel.ProductTemplateComponentWrapperViewModelKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import lz2.C45717s;
import ma.AbstractC46511z;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import tj0.EnumC72667v;
import uz2.AbstractC76863d;

/* compiled from: ProductTemplateComponentWrapper.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a·\u0001\u0010\u0018\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0018\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u000eH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"", "T", "Lma/y0$a;", "R", "", "", "templateConfig", "", "Lma/z;", "selections", "Lma/a;", "delegate", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "dataMapper", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Luz2/d;", "", "templateContent", "Lkotlin/Function0;", "fallbackContent", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "onAction", "ProductTemplateComponentWrapper", "(Ljava/util/Map;Ljava/util/List;Lma/a;Lah1/d;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "getErrorMessage", "(Luz2/d;)Ljava/lang/String;", "", "getError", "(Luz2/d;)Ljava/lang/Throwable;", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductTemplateComponentWrapperKt {
    public static final <T, R extends InterfaceC46510y0.a> void ProductTemplateComponentWrapper(final Map<String, ? extends Object> map, @NotNull final List<? extends AbstractC46511z> selections, @NotNull final InterfaceC46460a<T> delegate, @NotNull final ChoreographyConfig choreographyConfig, @NotNull final Function1<? super T, ? extends R> dataMapper, @NotNull final String identifier, @NotNull final Function3<? super AbstractC76863d<? extends R>, ? super InterfaceC3048a, ? super Integer, Unit> templateContent, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> fallbackContent, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<? extends AbstractC46511z> list;
        InterfaceC46460a<T> interfaceC46460a;
        Function1<? super T, ? extends R> function1;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function2;
        final Function3<? super AbstractC76863d<? extends R>, ? super InterfaceC3048a, ? super Integer, Unit> function3;
        Function1<? super ProductDetailsAction, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(dataMapper, "dataMapper");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(templateContent, "templateContent");
        Intrinsics.checkNotNullParameter(fallbackContent, "fallbackContent");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-340361189);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(map) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(selections) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(delegate) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(choreographyConfig) : interfaceC3048aMo12172C.mo12203Q(choreographyConfig) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dataMapper) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(identifier) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(templateContent) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(fallbackContent) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function3 = templateContent;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function1 = dataMapper;
            function2 = fallbackContent;
            function12 = onAction;
            list = selections;
            interfaceC46460a = delegate;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-340361189, i15, -1, "com.expedia.productdetails.template.view.ProductTemplateComponentWrapper (ProductTemplateComponentWrapper.kt:42)");
            }
            Object obj = map != null ? map.get("prefetchedData") : null;
            interfaceC3048aMo12172C.mo12271u(1338581891);
            if (obj == null) {
                fallbackContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 21) & 14));
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.template.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper$lambda$0(map, selections, delegate, choreographyConfig, dataMapper, identifier, templateContent, fallbackContent, onAction, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            list = selections;
            interfaceC46460a = delegate;
            function1 = dataMapper;
            interfaceC3048aMo12172C.mo12262r();
            final ProductTemplateComponentWrapperViewModel productTemplateComponentWrapperViewModelCreateTemplateComponentWrapperViewModel = ProductTemplateComponentWrapperViewModelKt.createTemplateComponentWrapperViewModel(identifier, null, interfaceC3048aMo12172C, (i15 >> 15) & 14, 2);
            function2 = fallbackContent;
            int i16 = i15;
            function3 = templateContent;
            function12 = onAction;
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(productTemplateComponentWrapperViewModelCreateTemplateComponentWrapperViewModel.getTemplateComponentState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(productTemplateComponentWrapperViewModelCreateTemplateComponentWrapperViewModel.getTemplateComponentDataState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            productTemplateComponentWrapperViewModelCreateTemplateComponentWrapperViewModel.processTemplateResponse$product_details_release(obj, list, interfaceC46460a, function1);
            if (interfaceC53426d3M242495c.getValue() instanceof ProductTemplateComponentWrapperViewModel.ProductComponentTemplateState.PrefetchedData) {
                interfaceC3048aMo12172C.mo12271u(-1452837761);
                int i17 = i16 >> 9;
                C0878u.m2776b(choreographyConfig, new Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends R>>>() { // from class: com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                        return invoke(interfaceC3048a3, num.intValue());
                    }

                    public final InterfaceC5625s0<AbstractC76863d<R>> invoke(InterfaceC3048a interfaceC3048a3, int i18) {
                        interfaceC3048a3.mo12271u(1654398409);
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1654398409, i18, -1, "com.expedia.productdetails.template.view.ProductTemplateComponentWrapper.<anonymous> (ProductTemplateComponentWrapper.kt:64)");
                        }
                        InterfaceC5625s0<AbstractC76863d<R>> templateComponentDataState = productTemplateComponentWrapperViewModelCreateTemplateComponentWrapperViewModel.getTemplateComponentDataState();
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                        interfaceC3048a3.mo12262r();
                        return templateComponentDataState;
                    }
                }, identifier, C76975c.m241308e(1260394565, true, new Function3<AbstractC76863d<? extends R>, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Object obj2, InterfaceC3048a interfaceC3048a3, Integer num) {
                        invoke((AbstractC76863d) obj2, interfaceC3048a3, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(final AbstractC76863d<? extends R> result, InterfaceC3048a interfaceC3048a3, int i18) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if ((i18 & 6) == 0) {
                            i18 |= (i18 & 8) == 0 ? interfaceC3048a3.mo12268t(result) : interfaceC3048a3.mo12203Q(result) ? 4 : 2;
                        }
                        if ((i18 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                            interfaceC3048a3.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1260394565, i18, -1, "com.expedia.productdetails.template.view.ProductTemplateComponentWrapper.<anonymous> (ProductTemplateComponentWrapper.kt:68)");
                        }
                        String str = identifier;
                        InterfaceC53426d3<AbstractC76863d<R>> interfaceC53426d3 = interfaceC53426d3M242495c2;
                        final Function3<AbstractC76863d<? extends R>, InterfaceC3048a, Integer, Unit> function32 = function3;
                        C45717s.m144001l(null, null, str, interfaceC53426d3, C76975c.m241308e(1129487919, true, new Function3<Modifier, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper.3.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a4, Integer num) {
                                invoke(modifier, interfaceC3048a4, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(Modifier it, InterfaceC3048a interfaceC3048a4, int i19) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if ((i19 & 17) == 16 && interfaceC3048a4.mo12229d()) {
                                    interfaceC3048a4.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1129487919, i19, -1, "com.expedia.productdetails.template.view.ProductTemplateComponentWrapper.<anonymous>.<anonymous> (ProductTemplateComponentWrapper.kt:72)");
                                }
                                function32.invoke(result, interfaceC3048a4, Integer.valueOf(AbstractC76863d.f311893d));
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a3, 54), interfaceC3048a3, 24576, 3);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ChoreographyConfig.f4220e | 3072 | (i17 & 14) | (i17 & 896), 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-1452218939);
                function12.invoke(new ProductDetailsAction.LogEventsToDatadog(C41405k.m130407J(C41405k.m130407J(ProductTemplateFailureEventMessages.COMPONENT_PARSING_FAILURE, "{componentName}", identifier, false, 4, null), "{errorMessage}", getErrorMessage((AbstractC76863d) interfaceC53426d3M242495c2.getValue()), false, 4, null), EnumC72667v.f293449e, C41077t.m123590j(), getError((AbstractC76863d) interfaceC53426d3M242495c2.getValue())));
                function2.invoke(interfaceC3048a2, Integer.valueOf((i16 >> 21) & 14));
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final List<? extends AbstractC46511z> list2 = list;
            final InterfaceC46460a<T> interfaceC46460a2 = interfaceC46460a;
            final Function1<? super T, ? extends R> function13 = function1;
            final Function3<? super AbstractC76863d<? extends R>, ? super InterfaceC3048a, ? super Integer, Unit> function32 = function3;
            final Function1<? super ProductDetailsAction, Unit> function14 = function12;
            final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22 = function2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.productdetails.template.view.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper$lambda$1(map, list2, interfaceC46460a2, choreographyConfig, function13, identifier, function32, function22, function14, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductTemplateComponentWrapper$lambda$0(Map map, List list, InterfaceC46460a interfaceC46460a, ChoreographyConfig choreographyConfig, Function1 function1, String str, Function3 function3, Function2 function2, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductTemplateComponentWrapper(map, list, interfaceC46460a, choreographyConfig, function1, str, function3, function2, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductTemplateComponentWrapper$lambda$1(Map map, List list, InterfaceC46460a interfaceC46460a, ChoreographyConfig choreographyConfig, Function1 function1, String str, Function3 function3, Function2 function2, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductTemplateComponentWrapper(map, list, interfaceC46460a, choreographyConfig, function1, str, function3, function2, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final Throwable getError(AbstractC76863d<?> abstractC76863d) {
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            return ((AbstractC76863d.Error) abstractC76863d).getThrowable();
        }
        return null;
    }

    private static final String getErrorMessage(AbstractC76863d<?> abstractC76863d) {
        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
            return ProductTemplateFailureEventMessages.UNKNOWN_ERROR;
        }
        AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
        String localizedMessage = error.getThrowable().getLocalizedMessage();
        if (localizedMessage != null) {
            return localizedMessage;
        }
        String message = error.getThrowable().getMessage();
        return message == null ? ProductTemplateFailureEventMessages.UNKNOWN_ERROR : message;
    }
}
