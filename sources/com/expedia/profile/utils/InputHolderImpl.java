package com.expedia.profile.utils;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/utils/InputHolderImpl;", "Lcom/expedia/profile/utils/InputHolder;", "<init>", "()V", "inputs", "", "", "addInput", "", Element.JSON_PROPERTY_KEY, "value", "getInput", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class InputHolderImpl implements InputHolder {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, String> inputs = new LinkedHashMap();

    @Override // com.expedia.profile.utils.InputHolder
    public void addInput(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.inputs.put(key, value);
    }

    @Override // com.expedia.profile.utils.InputHolder
    public String getInput(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.inputs.get(key);
    }
}
