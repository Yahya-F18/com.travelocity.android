package com.expedia.bookings.template;

import com.expedia.bookings.data.template.Template;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import sw3.AbstractC70099b;

/* compiled from: TemplateConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/template/TemplateConverter;", "", "<init>", "()V", "fromJson", "Lcom/expedia/bookings/data/template/Template;", TypeaheadConstants.RESPONSE_FORMAT, "", "toJson", "template", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TemplateConverter {
    public static final int $stable = 0;

    @NotNull
    public static final TemplateConverter INSTANCE = new TemplateConverter();

    private TemplateConverter() {
    }

    @JvmStatic
    public static final Template fromJson(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            return (Template) companion.mo175548b(C58471a.m182808u(Template.INSTANCE.serializer()), json);
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final String toJson(@NotNull Template template) {
        Intrinsics.checkNotNullParameter(template, "template");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        return companion.mo175549c(Template.INSTANCE.serializer(), template);
    }
}
