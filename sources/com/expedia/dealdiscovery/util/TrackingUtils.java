package com.expedia.dealdiscovery.util;

import ax1.EnumC5664m;
import ax1.InterfaceC5666o;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import dx1.AbstractC23619c0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: TrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/TrackingUtils;", "", "<init>", "()V", "Companion", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TrackingUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String SEARCH_ID = "search_id";

    /* compiled from: TrackingUtils.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/TrackingUtils$Companion;", "", "<init>", "()V", "Ldx1/c0;", "state", "Lorg/json/JSONObject;", "createProperties", "(Ldx1/c0;)Lorg/json/JSONObject;", "", "SEARCH_ID", "Ljava/lang/String;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final JSONObject createProperties(@NotNull AbstractC23619c0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            JSONObject jSONObject = new JSONObject();
            if (!(state instanceof AbstractC23619c0.Success)) {
                if (state instanceof AbstractC23619c0.NoDealResult) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(GrowthMobileProviderImpl.MESSAGE, "NoDealsFound");
                    Unit unit = Unit.f159932a;
                    jSONObject.put("failure", jSONObject2);
                    return jSONObject;
                }
                if (!(state instanceof AbstractC23619c0.Error)) {
                    Unit unit2 = Unit.f159932a;
                    return jSONObject;
                }
                JSONObject jSONObject3 = new JSONObject();
                AbstractC23619c0.Error error = (AbstractC23619c0.Error) state;
                jSONObject3.put(GrowthMobileProviderImpl.MESSAGE, error.getThrowable().getMessage());
                Throwable cause = error.getThrowable().getCause();
                jSONObject3.put("cause", cause != null ? cause.getMessage() : null);
                jSONObject3.put("exceptionClassName", error.getThrowable().getClass().getCanonicalName());
                Unit unit3 = Unit.f159932a;
                jSONObject.put("failure", jSONObject3);
                return jSONObject;
            }
            AbstractC23619c0.Success success = (AbstractC23619c0.Success) state;
            List<InterfaceC5666o> listM69434d = success.getListingResult().m69434d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM69434d) {
                if (((InterfaceC5666o) obj).getItemType() == EnumC5664m.f30167d) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            List<InterfaceC5666o> listM69434d2 = success.getListingResult().m69434d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listM69434d2) {
                if (((InterfaceC5666o) obj2).getItemType() == EnumC5664m.f30169f) {
                    arrayList2.add(obj2);
                }
            }
            int size2 = arrayList2.size();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("dealsOfferCount", size);
            jSONObject4.put("dealsGroupCount", size2);
            Unit unit4 = Unit.f159932a;
            jSONObject.put("success", jSONObject4);
            return jSONObject;
        }

        private Companion() {
        }
    }
}
