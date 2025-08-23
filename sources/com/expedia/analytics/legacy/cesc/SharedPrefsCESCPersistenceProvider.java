package com.expedia.analytics.legacy.cesc;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.C19427e;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;

/* compiled from: SharedPrefsCESCPersistenceProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\n0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u0012\u001a>\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\u0010j\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n`\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/analytics/legacy/cesc/SharedPrefsCESCPersistenceProvider;", "Lcom/expedia/analytics/legacy/cesc/CESCPersistenceProvider;", "Landroid/content/Context;", "context", "Lcom/google/gson/e;", "gson", "<init>", "(Landroid/content/Context;Lcom/google/gson/e;)V", "", "", "Lkotlin/Pair;", "", "keyValues", "", "put", "(Ljava/util/Map;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getAllStoredData", "()Ljava/util/HashMap;", "Landroid/content/Context;", "Lcom/google/gson/e;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SharedPrefsCESCPersistenceProvider implements CESCPersistenceProvider {

    @NotNull
    public static final String sharedPrefAndHashMapName = "cesc";

    @NotNull
    private final Context context;

    @NotNull
    private final C19427e gson;

    public SharedPrefsCESCPersistenceProvider(@NotNull Context context, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.context = context;
        this.gson = gson;
    }

    @Override // com.expedia.analytics.legacy.cesc.CESCPersistenceProvider
    @NotNull
    public HashMap<String, Pair<String, Long>> getAllStoredData() {
        try {
            return (HashMap) this.gson.m53907m(this.context.getSharedPreferences(sharedPrefAndHashMapName, 0).getString(sharedPrefAndHashMapName, this.gson.m53917x(new HashMap())), new C73923a<HashMap<String, Pair<? extends String, ? extends Long>>>() { // from class: com.expedia.analytics.legacy.cesc.SharedPrefsCESCPersistenceProvider$getAllStoredData$type$1
            }.getType());
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    @Override // com.expedia.analytics.legacy.cesc.CESCPersistenceProvider
    public void put(@NotNull Map<String, Pair<String, Long>> keyValues) {
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        if (keyValues.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(sharedPrefAndHashMapName, 0).edit();
        HashMap<String, Pair<String, Long>> allStoredData = getAllStoredData();
        for (Map.Entry<String, Pair<String, Long>> entry : keyValues.entrySet()) {
            allStoredData.put(entry.getKey(), entry.getValue());
        }
        editorEdit.putString(sharedPrefAndHashMapName, this.gson.m53918y(allStoredData, new C73923a<HashMap<String, Pair<? extends String, ? extends Long>>>() { // from class: com.expedia.analytics.legacy.cesc.SharedPrefsCESCPersistenceProvider$put$type$1
        }.getType()));
        editorEdit.apply();
    }
}
