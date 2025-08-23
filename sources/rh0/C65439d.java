package rh0;

import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import df0.InterfaceC21725e;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SdkCoreExt.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a?\u0010\n\u001a\u00020\t*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b*B\b\u0000\u0010\u0011\"\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u00062\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0006¨\u0006\u0012"}, m122960d2 = {"Ldf0/e;", "Lff0/a;", "", "rumDataWriter", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lkotlin/Function1;", "Lcf0/a;", "eventSource", "Lrh0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;Lff0/a;Lff0/c;Lkotlin/jvm/functions/Function1;)Lrh0/f;", "Lnh0/b;", "Lkotlin/ParameterName;", "name", "rumMonitor", "", "EventOutcomeAction", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rh0.d */
/* loaded from: classes17.dex */
public final class C65439d {
    @NotNull
    /* renamed from: a */
    public static final C65441f m204706a(@NotNull InterfaceC21725e interfaceC21725e, @NotNull InterfaceC27076a<Object> rumDataWriter, @NotNull EnumC27078c eventType, @NotNull Function1<? super DatadogContext, ? extends Object> eventSource) {
        Intrinsics.checkNotNullParameter(interfaceC21725e, "<this>");
        Intrinsics.checkNotNullParameter(rumDataWriter, "rumDataWriter");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        return new C65441f(interfaceC21725e, rumDataWriter, eventType, eventSource);
    }

    /* renamed from: b */
    public static /* synthetic */ C65441f m204707b(InterfaceC21725e interfaceC21725e, InterfaceC27076a interfaceC27076a, EnumC27078c enumC27078c, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC27078c = EnumC27078c.DEFAULT;
        }
        return m204706a(interfaceC21725e, interfaceC27076a, enumC27078c, function1);
    }
}
