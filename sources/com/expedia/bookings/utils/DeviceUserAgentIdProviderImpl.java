package com.expedia.bookings.utils;

import android.content.SharedPreferences;
import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.platformfeatures.ForOkHttpUseOnly;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DeviceUserAgentIdProviderImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/utils/DeviceUserAgentIdProviderImpl;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lxv3/o0;", "ioScope", "Landroid/content/SharedPreferences;", "sharedPrefs", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "refreshHelper", "<init>", "(Lxv3/o0;Landroid/content/SharedPreferences;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;)V", "", "setUpId", "()V", "", Element.JSON_PROPERTY_KEY, "value", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "defValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "refreshDuaid", "headerDuaid", "updateDuaidFromHttpResponse", "(Ljava/lang/String;)V", "Lxv3/o0;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "duaidPersistenceKey", "Ljava/lang/String;", "_duaid", "_guid", "", "lock", "Ljava/lang/Object;", "getDuaid", "()Ljava/lang/String;", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "getGuid", "guid", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeviceUserAgentIdProviderImpl implements DeviceUserAgentIdProvider {

    @NotNull
    private static final String DUAID_UPDATED_VIA_RESPONSE_HEADER = "DuaidUpdatedViaResponseHeader";

    @NotNull
    private String _duaid;

    @NotNull
    private String _guid;

    @NotNull
    private final String duaidPersistenceKey;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final Object lock;

    @NotNull
    private final DeviceUserAgentRefreshHelper refreshHelper;

    @NotNull
    private final SharedPreferences sharedPrefs;
    public static final int $stable = 8;

    /* compiled from: DeviceUserAgentIdProviderImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.DeviceUserAgentIdProviderImpl$setUpId$1", m123675f = "DeviceUserAgentIdProviderImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.DeviceUserAgentIdProviderImpl$setUpId$1 */
    public static final class C128271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $persistedDuaid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C128271(Ref.ObjectRef<String> objectRef, Continuation<? super C128271> continuation) {
            super(2, continuation);
            this.$persistedDuaid = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeviceUserAgentIdProviderImpl.this.new C128271(this.$persistedDuaid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DeviceUserAgentIdProviderImpl deviceUserAgentIdProviderImpl = DeviceUserAgentIdProviderImpl.this;
            deviceUserAgentIdProviderImpl.putString(deviceUserAgentIdProviderImpl.duaidPersistenceKey, this.$persistedDuaid.f160328d);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DeviceUserAgentIdProviderImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.DeviceUserAgentIdProviderImpl$updateDuaidFromHttpResponse$1", m123675f = "DeviceUserAgentIdProviderImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.DeviceUserAgentIdProviderImpl$updateDuaidFromHttpResponse$1 */
    public static final class C128281 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C128281(Continuation<? super C128281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeviceUserAgentIdProviderImpl.this.new C128281(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DeviceUserAgentIdProviderImpl deviceUserAgentIdProviderImpl = DeviceUserAgentIdProviderImpl.this;
            deviceUserAgentIdProviderImpl.putString(deviceUserAgentIdProviderImpl.duaidPersistenceKey, DeviceUserAgentIdProviderImpl.this._duaid);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128281) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DeviceUserAgentIdProviderImpl(@NotNull InterfaceC84103o0 ioScope, @NotNull SharedPreferences sharedPrefs, @NotNull DeviceUserAgentRefreshHelper refreshHelper) {
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        this.ioScope = ioScope;
        this.sharedPrefs = sharedPrefs;
        this.refreshHelper = refreshHelper;
        this.duaidPersistenceKey = "PREF_DEVICE_ID";
        this._duaid = "";
        this._guid = "";
        this.lock = new Object();
    }

    private final String getString(String key, String defValue) {
        String string = this.sharedPrefs.getString(key, defValue);
        return string == null ? defValue : string;
    }

    public static /* synthetic */ String getString$default(DeviceUserAgentIdProviderImpl deviceUserAgentIdProviderImpl, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        return deviceUserAgentIdProviderImpl.getString(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void putString(String key, String value) {
        this.sharedPrefs.edit().putString(key, value).commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
    private final void setUpId() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? string$default = getString$default(this, this.duaidPersistenceKey, null, 2, null);
        objectRef.f160328d = string$default;
        if (StringsKt.m130339n0((CharSequence) string$default)) {
            objectRef.f160328d = UUID.randomUUID().toString();
            C84086k.m264625d(this.ioScope, null, null, new C128271(objectRef, null), 3, null);
        }
        T t14 = objectRef.f160328d;
        this._duaid = (String) t14;
        this._guid = C41405k.m130407J((String) t14, FlightsConstants.MINUS_OPERATOR, "", false, 4, null);
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    @NotNull
    public String getDuaid() {
        if (StringsKt.m130339n0(this._duaid)) {
            synchronized (this.lock) {
                try {
                    if (StringsKt.m130339n0(this._duaid)) {
                        setUpId();
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this._duaid;
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    @NotNull
    public String getGuid() {
        if (StringsKt.m130339n0(this._guid)) {
            synchronized (this.lock) {
                try {
                    if (StringsKt.m130339n0(this._guid)) {
                        setUpId();
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this._guid;
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    public void refreshDuaid() {
        String strRefreshDuaid = this.refreshHelper.refreshDuaid(this._duaid);
        this._duaid = strRefreshDuaid;
        this._guid = C41405k.m130407J(strRefreshDuaid, FlightsConstants.MINUS_OPERATOR, "", false, 4, null);
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    @ForOkHttpUseOnly
    public void updateDuaidFromHttpResponse(@NotNull String headerDuaid) {
        Intrinsics.checkNotNullParameter(headerDuaid, "headerDuaid");
        if (Intrinsics.m123810e(headerDuaid, getString$default(this, this.duaidPersistenceKey, null, 2, null))) {
            return;
        }
        this._duaid = headerDuaid;
        this._guid = C41405k.m130407J(headerDuaid, FlightsConstants.MINUS_OPERATOR, "", false, 4, null);
        C84086k.m264625d(this.ioScope, null, null, new C128281(null), 3, null);
    }
}
