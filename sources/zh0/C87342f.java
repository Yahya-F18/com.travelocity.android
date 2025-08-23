package zh0;

import ai0.TelemetryConfigurationEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pg0.EnumC60024b;
import pg0.TracingHeaderTypesSet;

/* compiled from: TracingHeaderTypesSetUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lpg0/c;", "", "Lai0/a$i;", "b", "(Lpg0/c;)Ljava/util/List;", "Lpg0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpg0/b;)Lai0/a$i;", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zh0.f */
/* loaded from: classes17.dex */
public final class C87342f {

    /* compiled from: TracingHeaderTypesSetUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.f$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f361575a;

        static {
            int[] iArr = new int[EnumC60024b.values().length];
            try {
                iArr[EnumC60024b.DATADOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC60024b.B3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC60024b.B3MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC60024b.TRACECONTEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f361575a = iArr;
        }
    }

    /* renamed from: a */
    public static final TelemetryConfigurationEvent.i m274343a(EnumC60024b enumC60024b) {
        int i14 = a.f361575a[enumC60024b.ordinal()];
        if (i14 == 1) {
            return TelemetryConfigurationEvent.i.DATADOG;
        }
        if (i14 == 2) {
            return TelemetryConfigurationEvent.i.B3;
        }
        if (i14 == 3) {
            return TelemetryConfigurationEvent.i.B3MULTI;
        }
        if (i14 == 4) {
            return TelemetryConfigurationEvent.i.TRACECONTEXT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: b */
    public static final List<TelemetryConfigurationEvent.i> m274344b(@NotNull TracingHeaderTypesSet tracingHeaderTypesSet) {
        Intrinsics.checkNotNullParameter(tracingHeaderTypesSet, "<this>");
        Set<EnumC60024b> setM187486a = tracingHeaderTypesSet.m187486a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM187486a, 10));
        Iterator<T> it = setM187486a.iterator();
        while (it.hasNext()) {
            arrayList.add(m274343a((EnumC60024b) it.next()));
        }
        return arrayList;
    }
}
