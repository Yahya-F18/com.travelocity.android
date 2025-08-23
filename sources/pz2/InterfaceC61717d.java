package pz2;

import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Experiment.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lpz2/d;", "", "", "isControl", "()Z", "isVariant1", "isVariant2", "isVariant3", "", "getExperimentId", "()Ljava/lang/String;", "experimentId", "Lpz2/a;", "getBucketValue", "()Lpz2/a;", "bucketValue", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pz2.d */
/* loaded from: classes2.dex */
public interface InterfaceC61717d {

    /* compiled from: Experiment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pz2.d$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m192510a(@NotNull InterfaceC61717d interfaceC61717d) {
            return interfaceC61717d.getBucketValue().value() < EnumC61722i.f245440g.value();
        }

        @Deprecated
        /* renamed from: b */
        public static boolean m192511b(@NotNull InterfaceC61717d interfaceC61717d) {
            return interfaceC61717d.getBucketValue() == EnumC61722i.f245438e;
        }

        /* renamed from: c */
        public static boolean m192512c(@NotNull InterfaceC61717d interfaceC61717d) {
            return interfaceC61717d.getBucketValue() == EnumC61722i.f245440g;
        }

        /* renamed from: d */
        public static boolean m192513d(@NotNull InterfaceC61717d interfaceC61717d) {
            return interfaceC61717d.getBucketValue() == EnumC61722i.f245441h;
        }

        /* renamed from: e */
        public static boolean m192514e(@NotNull InterfaceC61717d interfaceC61717d) {
            return interfaceC61717d.getBucketValue() == EnumC61722i.f245442i;
        }

        /* renamed from: f */
        public static boolean m192515f(@NotNull InterfaceC61717d interfaceC61717d) {
            return interfaceC61717d.getBucketValue() == EnumC61722i.f245443j;
        }
    }

    @NotNull
    InterfaceC61714a getBucketValue();

    @NotNull
    String getExperimentId();

    boolean isControl();

    boolean isVariant1();

    boolean isVariant2();

    boolean isVariant3();
}
