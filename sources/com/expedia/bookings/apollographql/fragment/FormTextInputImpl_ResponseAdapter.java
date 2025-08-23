package com.expedia.bookings.apollographql.fragment;

import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FormTextInputImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormTextInputImpl_ResponseAdapter;", "", "<init>", "()V", "FormTextInput", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FormTextInputImpl_ResponseAdapter {

    @NotNull
    public static final FormTextInputImpl_ResponseAdapter INSTANCE = new FormTextInputImpl_ResponseAdapter();

    /* compiled from: FormTextInputImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormTextInputImpl_ResponseAdapter$FormTextInput;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/FormTextInput;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/FormTextInput;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/FormTextInput;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FormTextInput implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.FormTextInput> {

        @NotNull
        public static final FormTextInput INSTANCE = new FormTextInput();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("textLabel", "value", "placeholder", "egdsElementId", "inputRequired", "errorMessage", "readOnly");

        private FormTextInput() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.FormTextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Boolean bool;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Boolean boolFromJson = null;
            Boolean boolFromJson2 = null;
            String strFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            String strFromJson4 = null;
            String strFromJson5 = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        bool = boolFromJson2;
                        strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        bool = boolFromJson2;
                        strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        bool = boolFromJson2;
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        bool = boolFromJson2;
                        strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                        continue;
                    case 5:
                        bool = boolFromJson2;
                        strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                        continue;
                    default:
                        Boolean bool2 = boolFromJson2;
                        if (boolFromJson == null) {
                            C46471f.m146418a(reader, "inputRequired");
                            throw new KotlinNothingValueException();
                        }
                        boolean zBooleanValue = boolFromJson.booleanValue();
                        if (bool2 != null) {
                            return new com.expedia.bookings.apollographql.fragment.FormTextInput(strFromJson, strFromJson2, strFromJson3, strFromJson4, zBooleanValue, strFromJson5, bool2.booleanValue());
                        }
                        C46471f.m146418a(reader, "readOnly");
                        throw new KotlinNothingValueException();
                }
                boolFromJson2 = bool;
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.FormTextInput value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("textLabel");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getTextLabel());
            writer.mo193593r0("value");
            c46496r0.toJson(writer, customScalarAdapters, value.getValue());
            writer.mo193593r0("placeholder");
            c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
            writer.mo193593r0("egdsElementId");
            c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
            writer.mo193593r0("inputRequired");
            InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
            interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getInputRequired()));
            writer.mo193593r0("errorMessage");
            c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
            writer.mo193593r0("readOnly");
            interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
        }
    }

    private FormTextInputImpl_ResponseAdapter() {
    }
}
