package com.expedia.analytics.legacy.marketing.model;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushProviderAttributeMap.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0007¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006J\u001d\u0010!\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0014J:\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0018j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00192\u0006\u0010\u001d\u001a\u00020\u00062\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0018j\b\u0012\u0004\u0012\u00020\u0006`\u0019R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000bR*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0018j\b\u0012\u0004\u0012\u00020\u0006`\u00190\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0018j\b\u0012\u0004\u0012\u00020\u0006`\u00190\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000b¨\u0006%"}, m122960d2 = {"Lcom/expedia/analytics/legacy/marketing/model/PushProviderAttributeMap;", "", "<init>", "()V", "_intMap", "", "", "", "intMap", "", "getIntMap", "()Ljava/util/Map;", "_stringMap", "stringMap", "getStringMap", "_booleanMap", "", "booleanMap", "getBooleanMap", "_dateMap", "Ljava/util/Date;", "dateMap", "getDateMap", "_stringArrayMap", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "stringArrayMap", "getStringArrayMap", "putInt", Element.JSON_PROPERTY_KEY, "value", "(Ljava/lang/String;I)Ljava/lang/Integer;", "putString", "putBoolean", "(Ljava/lang/String;Z)Ljava/lang/Boolean;", "putDate", "putStringArray", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushProviderAttributeMap {

    @NotNull
    private final Map<String, Boolean> _booleanMap;

    @NotNull
    private final Map<String, Date> _dateMap;

    @NotNull
    private final Map<String, Integer> _intMap;

    @NotNull
    private final Map<String, ArrayList<String>> _stringArrayMap;

    @NotNull
    private final Map<String, String> _stringMap;

    @NotNull
    private final Map<String, Boolean> booleanMap;

    @NotNull
    private final Map<String, Date> dateMap;

    @NotNull
    private final Map<String, Integer> intMap;

    @NotNull
    private final Map<String, ArrayList<String>> stringArrayMap;

    @NotNull
    private final Map<String, String> stringMap;

    public PushProviderAttributeMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this._intMap = linkedHashMap;
        this.intMap = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this._stringMap = linkedHashMap2;
        this.stringMap = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        this._booleanMap = linkedHashMap3;
        this.booleanMap = linkedHashMap3;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        this._dateMap = linkedHashMap4;
        this.dateMap = linkedHashMap4;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        this._stringArrayMap = linkedHashMap5;
        this.stringArrayMap = linkedHashMap5;
    }

    @NotNull
    public final Map<String, Boolean> getBooleanMap() {
        return this.booleanMap;
    }

    @NotNull
    public final Map<String, Date> getDateMap() {
        return this.dateMap;
    }

    @NotNull
    public final Map<String, Integer> getIntMap() {
        return this.intMap;
    }

    @NotNull
    public final Map<String, ArrayList<String>> getStringArrayMap() {
        return this.stringArrayMap;
    }

    @NotNull
    public final Map<String, String> getStringMap() {
        return this.stringMap;
    }

    public final Boolean putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._booleanMap.put(key, Boolean.valueOf(value));
    }

    public final Date putDate(@NotNull String key, @NotNull Date value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this._dateMap.put(key, value);
    }

    public final Integer putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._intMap.put(key, Integer.valueOf(value));
    }

    public final String putString(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this._stringMap.put(key, value);
    }

    public final ArrayList<String> putStringArray(@NotNull String key, @NotNull ArrayList<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this._stringArrayMap.put(key, value);
    }
}
