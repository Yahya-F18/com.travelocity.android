package com.expedia.trips.provider;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.tnl.TnLSdkAdapter;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import du3.C23268a;
import fw3.C28469j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import xj0.C83042e;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateProviderViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001*B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u0010*\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170#0&8\u0006¢\u0006\f\n\u0004\b\u0018\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateProviderViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/services/template/TemplateRepo;", "templateRepo", "Lxj0/e;", "coreTemplateRepo", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "networkUtil", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "tnlAdapter", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "<init>", "(Lcom/expedia/bookings/services/template/TemplateRepo;Lxj0/e;Lcom/expedia/offline/util/OfflineNetworkUtil;Lcom/expedia/bookings/tnl/TnLSdkAdapter;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "", "uri", "", "fetchTemplate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destination", "expUserId", "fetchLegacyTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/data/template/Template;", "template", "logExposedTemplateExperiments", "(Lcom/expedia/bookings/tnl/TnLSdkAdapter;Lcom/expedia/bookings/data/template/Template;)Lkotlin/Unit;", "loadTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/services/template/TemplateRepo;", "Lxj0/e;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "_template", "Law3/e0;", "Law3/s0;", "Law3/s0;", "getTemplate", "()Law3/s0;", "Exposure", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateProviderViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<EGResult<Template>> _template;

    @NotNull
    private final C83042e coreTemplateRepo;

    @NotNull
    private final OfflineNetworkUtil networkUtil;

    @NotNull
    private final InterfaceC5625s0<EGResult<Template>> template;

    @NotNull
    private final TemplateRepo templateRepo;

    @NotNull
    private final TnLSdkAdapter tnlAdapter;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    /* compiled from: TripsTemplateProviderViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripsTemplateProviderViewModel$1", m123675f = "TripsTemplateProviderViewModel.kt", m123676l = {48}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.provider.TripsTemplateProviderViewModel$1 */
    public static final class C180861 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180861(Continuation<? super C180861> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsTemplateProviderViewModel.this.new C180861(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(TripsTemplateProviderViewModel.this.userLoginStateChangeListener.getUserLoginStateChanged()));
                final TripsTemplateProviderViewModel tripsTemplateProviderViewModel = TripsTemplateProviderViewModel.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.provider.TripsTemplateProviderViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        Object value;
                        InterfaceC5597e0 interfaceC5597e0 = tripsTemplateProviderViewModel._template;
                        do {
                            value = interfaceC5597e0.getValue();
                        } while (!interfaceC5597e0.compareAndSet(value, new EGResult.Loading(null)));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C180861) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsTemplateProviderViewModel.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0081\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u001b¨\u0006-"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "", "", "id", "bucket", "", "shouldLogExposure", "<init>", "(JJZ)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IJJZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()J", "component2", "component3", "()Z", "copy", "(JJZ)Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getBucket", "Z", "getShouldLogExposure", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Exposure {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final long bucket;
        private final long id;
        private final boolean shouldLogExposure;

        /* compiled from: TripsTemplateProviderViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Exposure> serializer() {
                return TripsTemplateProviderViewModel$Exposure$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ Exposure(int i14, long j14, long j15, boolean z14, C66281s2 c66281s2) {
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, TripsTemplateProviderViewModel$Exposure$$serializer.INSTANCE.getDescriptor());
            }
            this.id = j14;
            this.bucket = j15;
            this.shouldLogExposure = z14;
        }

        public static /* synthetic */ Exposure copy$default(Exposure exposure, long j14, long j15, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                j14 = exposure.id;
            }
            long j16 = j14;
            if ((i14 & 2) != 0) {
                j15 = exposure.bucket;
            }
            long j17 = j15;
            if ((i14 & 4) != 0) {
                z14 = exposure.shouldLogExposure;
            }
            return exposure.copy(j16, j17, z14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$trips_release(Exposure self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            output.mo196978q(serialDesc, 0, self.id);
            output.mo196978q(serialDesc, 1, self.bucket);
            output.mo196970i(serialDesc, 2, self.shouldLogExposure);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final long getBucket() {
            return this.bucket;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getShouldLogExposure() {
            return this.shouldLogExposure;
        }

        @NotNull
        public final Exposure copy(long id4, long bucket, boolean shouldLogExposure) {
            return new Exposure(id4, bucket, shouldLogExposure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Exposure)) {
                return false;
            }
            Exposure exposure = (Exposure) other;
            return this.id == exposure.id && this.bucket == exposure.bucket && this.shouldLogExposure == exposure.shouldLogExposure;
        }

        public final long getBucket() {
            return this.bucket;
        }

        public final long getId() {
            return this.id;
        }

        public final boolean getShouldLogExposure() {
            return this.shouldLogExposure;
        }

        public int hashCode() {
            return (((Long.hashCode(this.id) * 31) + Long.hashCode(this.bucket)) * 31) + Boolean.hashCode(this.shouldLogExposure);
        }

        @NotNull
        public String toString() {
            return "Exposure(id=" + this.id + ", bucket=" + this.bucket + ", shouldLogExposure=" + this.shouldLogExposure + ")";
        }

        public Exposure(long j14, long j15, boolean z14) {
            this.id = j14;
            this.bucket = j15;
            this.shouldLogExposure = z14;
        }
    }

    /* compiled from: TripsTemplateProviderViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripsTemplateProviderViewModel", m123675f = "TripsTemplateProviderViewModel.kt", m123676l = {112}, m123677m = "fetchLegacyTemplate")
    /* renamed from: com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchLegacyTemplate$1 */
    public static final class C180871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C180871(Continuation<? super C180871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsTemplateProviderViewModel.this.fetchLegacyTemplate(null, null, null, this);
        }
    }

    /* compiled from: TripsTemplateProviderViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripsTemplateProviderViewModel", m123675f = "TripsTemplateProviderViewModel.kt", m123676l = {82}, m123677m = "fetchTemplate")
    /* renamed from: com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchTemplate$1 */
    public static final class C180891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C180891(Continuation<? super C180891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsTemplateProviderViewModel.this.fetchTemplate(null, this);
        }
    }

    /* compiled from: TripsTemplateProviderViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripsTemplateProviderViewModel$loadTemplate$1", m123675f = "TripsTemplateProviderViewModel.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, 64}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.provider.TripsTemplateProviderViewModel$loadTemplate$1 */
    public static final class C180911 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $destination;
        final /* synthetic */ String $expUserId;
        final /* synthetic */ String $uri;
        int label;
        final /* synthetic */ TripsTemplateProviderViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C180911(String str, TripsTemplateProviderViewModel tripsTemplateProviderViewModel, String str2, String str3, Continuation<? super C180911> continuation) {
            super(2, continuation);
            this.$uri = str;
            this.this$0 = tripsTemplateProviderViewModel;
            this.$destination = str2;
            this.$expUserId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C180911(this.$uri, this.this$0, this.$destination, this.$expUserId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
        
            if (r7.fetchTemplate(r1, r6) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            if (r7.fetchLegacyTemplate(r1, r3, r4, r6) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.m122984b(r7)
                goto L5e
            L1b:
                kotlin.ResultKt.m122984b(r7)
                java.lang.String r7 = r6.$uri
                boolean r7 = kotlin.text.StringsKt.m130339n0(r7)
                if (r7 != 0) goto L4d
                com.expedia.trips.provider.TripsTemplateProviderViewModel r7 = r6.this$0
                com.expedia.bookings.tnl.TnLSdkAdapter r7 = com.expedia.trips.provider.TripsTemplateProviderViewModel.access$getTnlAdapter$p(r7)
                com.expedia.mobile.egtnl.bucket.ExperimentEvaluator r7 = r7.getEvaluator()
                com.expedia.bookings.data.tnl.TnLMVTValue r1 = com.expedia.bookings.data.tnl.TnLMVTValue.TRIPS_ANDROID_EG_CORE_TEMPLATE_API_MIGRATION
                long r4 = r1.getExperimentId()
                com.expedia.mobile.egtnl.bucket.EvaluationData r7 = r7.getExperimentEvaluation(r4)
                int r7 = r7.getBucketValue()
                if (r7 != r3) goto L4d
                com.expedia.trips.provider.TripsTemplateProviderViewModel r7 = r6.this$0
                java.lang.String r1 = r6.$uri
                r6.label = r3
                java.lang.Object r6 = com.expedia.trips.provider.TripsTemplateProviderViewModel.access$fetchTemplate(r7, r1, r6)
                if (r6 != r0) goto L5e
                goto L5d
            L4d:
                com.expedia.trips.provider.TripsTemplateProviderViewModel r7 = r6.this$0
                java.lang.String r1 = r6.$uri
                java.lang.String r3 = r6.$destination
                java.lang.String r4 = r6.$expUserId
                r6.label = r2
                java.lang.Object r6 = com.expedia.trips.provider.TripsTemplateProviderViewModel.access$fetchLegacyTemplate(r7, r1, r3, r4, r6)
                if (r6 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripsTemplateProviderViewModel.C180911.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C180911) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsTemplateProviderViewModel(@NotNull TemplateRepo templateRepo, @NotNull C83042e coreTemplateRepo, @NotNull OfflineNetworkUtil networkUtil, @NotNull TnLSdkAdapter tnlAdapter, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(templateRepo, "templateRepo");
        Intrinsics.checkNotNullParameter(coreTemplateRepo, "coreTemplateRepo");
        Intrinsics.checkNotNullParameter(networkUtil, "networkUtil");
        Intrinsics.checkNotNullParameter(tnlAdapter, "tnlAdapter");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        this.templateRepo = templateRepo;
        this.coreTemplateRepo = coreTemplateRepo;
        this.networkUtil = networkUtil;
        this.tnlAdapter = tnlAdapter;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        InterfaceC5597e0<EGResult<Template>> interfaceC5597e0M25784a = C5629u0.m25784a(new EGResult.Loading(null));
        this._template = interfaceC5597e0M25784a;
        this.template = interfaceC5597e0M25784a;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C180861(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchLegacyTemplate(java.lang.String r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.expedia.trips.provider.TripsTemplateProviderViewModel.C180871
            if (r0 == 0) goto L13
            r0 = r15
            com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchLegacyTemplate$1 r0 = (com.expedia.trips.provider.TripsTemplateProviderViewModel.C180871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchLegacyTemplate$1 r0 = new com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchLegacyTemplate$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2d:
            kotlin.ResultKt.m122984b(r15)
            goto L73
        L31:
            kotlin.ResultKt.m122984b(r15)
            com.expedia.bookings.services.template.TemplateRepo r15 = r11.templateRepo
            com.expedia.offline.util.OfflineNetworkUtil r2 = r11.networkUtil
            boolean r2 = r2.isTripDetailsOfflineUIEnabled()
            aw3.i r12 = r15.load(r12, r13, r14, r2)
            xv3.o0 r13 = androidx.view.C4089e1.m18680a(r11)
            aw3.o0$a r4 = aw3.InterfaceC5617o0.INSTANCE
            r9 = 3
            r10 = 0
            r5 = 0
            r7 = 0
            aw3.o0 r14 = aw3.InterfaceC5617o0.Companion.m25746b(r4, r5, r7, r9, r10)
            com.expedia.bookings.platformfeatures.result.EGResult$Loading r15 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.data.template.Template>> r2 = r11._template
            java.lang.Object r2 = r2.getValue()
            com.expedia.bookings.platformfeatures.result.EGResult r2 = (com.expedia.bookings.platformfeatures.result.EGResult) r2
            java.lang.Object r2 = r2.getData()
            r15.<init>(r2)
            aw3.s0 r12 = aw3.C5608k.m25683d0(r12, r13, r14, r15)
            com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchLegacyTemplate$2 r13 = new com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchLegacyTemplate$2
            r13.<init>()
            r0.label = r3
            java.lang.Object r11 = r12.collect(r13, r0)
            if (r11 != r1) goto L73
            return r1
        L73:
            kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripsTemplateProviderViewModel.fetchLegacyTemplate(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchTemplate(java.lang.String r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.expedia.trips.provider.TripsTemplateProviderViewModel.C180891
            if (r0 == 0) goto L13
            r0 = r13
            com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchTemplate$1 r0 = (com.expedia.trips.provider.TripsTemplateProviderViewModel.C180891) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchTemplate$1 r0 = new com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchTemplate$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2d:
            kotlin.ResultKt.m122984b(r13)
            goto L70
        L31:
            kotlin.ResultKt.m122984b(r13)
            xj0.e r4 = r11.coreTemplateRepo
            java.util.Map r7 = com.expedia.common.TripsTemplateExtensionsKt.getCoreTemplateHeaders()
            com.eg.android.core.template.models.TemplateRequestInput r6 = new com.eg.android.core.template.models.TemplateRequestInput
            r13 = -1
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r13)
            java.lang.String r2 = "trips-template-redirect"
            r6.<init>(r2, r12, r13)
            r8 = 1
            r9 = 0
            r5 = 0
            aw3.i r12 = xj0.InterfaceC83041d.a.m262182a(r4, r5, r6, r7, r8, r9)
            xv3.o0 r13 = androidx.view.C4089e1.m18680a(r11)
            aw3.o0$a r4 = aw3.InterfaceC5617o0.INSTANCE
            r9 = 3
            r10 = 0
            r5 = 0
            r7 = 0
            aw3.o0 r2 = aw3.InterfaceC5617o0.Companion.m25746b(r4, r5, r7, r9, r10)
            r4 = 0
            aw3.s0 r12 = aw3.C5608k.m25683d0(r12, r13, r2, r4)
            com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchTemplate$2 r13 = new com.expedia.trips.provider.TripsTemplateProviderViewModel$fetchTemplate$2
            r13.<init>()
            r0.label = r3
            java.lang.Object r11 = r12.collect(r13, r0)
            if (r11 != r1) goto L70
            return r1
        L70:
            kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripsTemplateProviderViewModel.fetchTemplate(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit logExposedTemplateExperiments(TnLSdkAdapter tnLSdkAdapter, Template template) {
        List<TemplateComponent> components;
        TemplateComponent templateComponent;
        Map<String, String> config;
        Exposure[] exposures;
        if (template == null || (components = template.getComponents()) == null || (templateComponent = (TemplateComponent) CollectionsKt.m123361v0(components)) == null || (config = templateComponent.getConfig()) == null || (exposures = TripsTemplateConfigExtensionsKt.getExposures(config)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Exposure exposure : exposures) {
            if (exposure.getShouldLogExposure()) {
                arrayList.add(exposure);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tnLSdkAdapter.getEvaluator().getExperimentEvaluationAndLog(((Exposure) it.next()).getId());
        }
        return Unit.f159932a;
    }

    @NotNull
    public final InterfaceC5625s0<EGResult<Template>> getTemplate() {
        return this.template;
    }

    public final void loadTemplate(@NotNull String uri, @NotNull String destination, @NotNull String expUserId) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C180911(uri, this, destination, expUserId, null), 3, null);
    }
}
