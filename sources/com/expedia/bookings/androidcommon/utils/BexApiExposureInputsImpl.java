package com.expedia.bookings.androidcommon.utils;

import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.BexApiExposureInputs;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ExposureInput;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: BexApiExposureInputsImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\t2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/BexApiExposureInputsImpl;", "Lcom/expedia/bookings/utils/BexApiExposureInputs;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "", "Lmd0/lw0;", "abacusOverrides", "", "addForceBucketedAbTests", "(Ljava/util/List;)V", "", "getExposureInputs", "()Ljava/util/List;", "", "", "", "abTestMap", "setForceBucketedAbTestMap", "(Ljava/util/Map;)V", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "getPersistenceProvider", "()Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BexApiExposureInputsImpl implements BexApiExposureInputs {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public BexApiExposureInputsImpl(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    private final void addForceBucketedAbTests(List<ExposureInput> abacusOverrides) {
        String string = this.persistenceProvider.getString(Constants.BEX_API_TESTS, "");
        if (string.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject(string);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.m123812g(next);
            abacusOverrides.add(createAbTestOverride(next, Integer.parseInt(jSONObject.get(next).toString())));
        }
    }

    @Override // com.expedia.bookings.utils.BexApiExposureInputs
    @NotNull
    public ExposureInput createAbTestOverride(@NotNull ABTest aBTest, @NotNull ABTestEvaluator aBTestEvaluator) {
        return BexApiExposureInputs.DefaultImpls.createAbTestOverride(this, aBTest, aBTestEvaluator);
    }

    @Override // com.expedia.bookings.utils.BexApiExposureInputs
    @NotNull
    public List<ExposureInput> getExposureInputs() {
        ArrayList arrayList = new ArrayList();
        addForceBucketedAbTests(arrayList);
        return arrayList;
    }

    @NotNull
    public final PersistenceProvider getPersistenceProvider() {
        return this.persistenceProvider;
    }

    public final void setForceBucketedAbTestMap(@NotNull Map<String, Integer> abTestMap) {
        Intrinsics.checkNotNullParameter(abTestMap, "abTestMap");
        this.persistenceProvider.clear();
        String string = new JSONObject(abTestMap).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.persistenceProvider.putString(Constants.BEX_API_TESTS, string);
    }

    @Override // com.expedia.bookings.utils.BexApiExposureInputs
    @NotNull
    public ExposureInput createAbTestOverride(@NotNull String str, int i14) {
        return BexApiExposureInputs.DefaultImpls.createAbTestOverride(this, str, i14);
    }

    @Override // com.expedia.bookings.utils.BexApiExposureInputs
    @NotNull
    public ExposureInput createAbTestOverride(@NotNull String str, boolean z14) {
        return BexApiExposureInputs.DefaultImpls.createAbTestOverride(this, str, z14);
    }
}
