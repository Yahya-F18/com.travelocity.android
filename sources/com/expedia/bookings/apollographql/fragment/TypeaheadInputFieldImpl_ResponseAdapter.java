package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.IconImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.TypeaheadInfoImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.TypeaheadInputField;
import com.expedia.bookings.apollographql.type.EGDSTypeaheadRenderType;
import com.expedia.bookings.apollographql.type.adapter.EGDSTypeaheadRenderType_ResponseAdapter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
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

/* compiled from: TypeaheadInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputFieldImpl_ResponseAdapter;", "", "<init>", "()V", "TypeaheadInputField", "LeftIcon", "RightIcon", "TypeaheadInfo", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TypeaheadInputFieldImpl_ResponseAdapter {

    @NotNull
    public static final TypeaheadInputFieldImpl_ResponseAdapter INSTANCE = new TypeaheadInputFieldImpl_ResponseAdapter();

    /* compiled from: TypeaheadInputFieldImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputFieldImpl_ResponseAdapter$LeftIcon;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LeftIcon implements InterfaceC46460a<TypeaheadInputField.LeftIcon> {

        @NotNull
        public static final LeftIcon INSTANCE = new LeftIcon();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private LeftIcon() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public TypeaheadInputField.LeftIcon fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            Icon iconFromJson = IconImpl_ResponseAdapter.Icon.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new TypeaheadInputField.LeftIcon(strFromJson, iconFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TypeaheadInputField.LeftIcon value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            IconImpl_ResponseAdapter.Icon.INSTANCE.toJson(writer, customScalarAdapters, value.getIcon());
        }
    }

    /* compiled from: TypeaheadInputFieldImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputFieldImpl_ResponseAdapter$RightIcon;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RightIcon implements InterfaceC46460a<TypeaheadInputField.RightIcon> {

        @NotNull
        public static final RightIcon INSTANCE = new RightIcon();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private RightIcon() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public TypeaheadInputField.RightIcon fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            Icon iconFromJson = IconImpl_ResponseAdapter.Icon.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new TypeaheadInputField.RightIcon(strFromJson, iconFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TypeaheadInputField.RightIcon value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            IconImpl_ResponseAdapter.Icon.INSTANCE.toJson(writer, customScalarAdapters, value.getIcon());
        }
    }

    /* compiled from: TypeaheadInputFieldImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputFieldImpl_ResponseAdapter$TypeaheadInfo;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TypeaheadInfo implements InterfaceC46460a<TypeaheadInputField.TypeaheadInfo> {

        @NotNull
        public static final TypeaheadInfo INSTANCE = new TypeaheadInfo();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private TypeaheadInfo() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public TypeaheadInputField.TypeaheadInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            com.expedia.bookings.apollographql.fragment.TypeaheadInfo typeaheadInfoFromJson = TypeaheadInfoImpl_ResponseAdapter.TypeaheadInfo.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new TypeaheadInputField.TypeaheadInfo(strFromJson, typeaheadInfoFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TypeaheadInputField.TypeaheadInfo value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            TypeaheadInfoImpl_ResponseAdapter.TypeaheadInfo.INSTANCE.toJson(writer, customScalarAdapters, value.getTypeaheadInfo());
        }
    }

    /* compiled from: TypeaheadInputFieldImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputFieldImpl_ResponseAdapter$TypeaheadInputField;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TypeaheadInputField implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.TypeaheadInputField> {

        @NotNull
        public static final TypeaheadInputField INSTANCE = new TypeaheadInputField();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "leftIcon", "placeholder", "typeaheadPlaceholder", "renderType", "required", "rightIcon", "typeaheadInfo", "value");

        private TypeaheadInputField() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.TypeaheadInputField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            String strFromJson4 = null;
            TypeaheadInputField.LeftIcon leftIcon = null;
            String strFromJson5 = null;
            String strFromJson6 = null;
            EGDSTypeaheadRenderType eGDSTypeaheadRenderType = null;
            Boolean boolFromJson = null;
            TypeaheadInputField.RightIcon rightIcon = null;
            TypeaheadInputField.TypeaheadInfo typeaheadInfo = null;
            String strFromJson7 = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        leftIcon = (TypeaheadInputField.LeftIcon) C46463b.m146338b(C46463b.m146339c(LeftIcon.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 7:
                        eGDSTypeaheadRenderType = (EGDSTypeaheadRenderType) C46463b.m146338b(EGDSTypeaheadRenderType_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                        break;
                    case 8:
                        boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                        break;
                    case 9:
                        rightIcon = (TypeaheadInputField.RightIcon) C46463b.m146338b(C46463b.m146339c(RightIcon.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    case 10:
                        typeaheadInfo = (TypeaheadInputField.TypeaheadInfo) C46463b.m146339c(TypeaheadInfo.INSTANCE, true).fromJson(reader, customScalarAdapters);
                        break;
                    case 11:
                        strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        if (strFromJson4 == null) {
                            C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                            throw new KotlinNothingValueException();
                        }
                        if (typeaheadInfo != null) {
                            return new com.expedia.bookings.apollographql.fragment.TypeaheadInputField(strFromJson, strFromJson2, strFromJson3, strFromJson4, leftIcon, strFromJson5, strFromJson6, eGDSTypeaheadRenderType, boolFromJson, rightIcon, typeaheadInfo, strFromJson7);
                        }
                        C46471f.m146418a(reader, "typeaheadInfo");
                        throw new KotlinNothingValueException();
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.TypeaheadInputField value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("egdsElementId");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
            writer.mo193593r0("errorMessage");
            c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
            writer.mo193593r0("instructions");
            c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
            writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabel());
            writer.mo193593r0("leftIcon");
            C46463b.m146338b(C46463b.m146339c(LeftIcon.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
            writer.mo193593r0("placeholder");
            c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
            writer.mo193593r0("typeaheadPlaceholder");
            c46496r0.toJson(writer, customScalarAdapters, value.getTypeaheadPlaceholder());
            writer.mo193593r0("renderType");
            C46463b.m146338b(EGDSTypeaheadRenderType_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getRenderType());
            writer.mo193593r0("required");
            C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
            writer.mo193593r0("rightIcon");
            C46463b.m146338b(C46463b.m146339c(RightIcon.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
            writer.mo193593r0("typeaheadInfo");
            C46463b.m146339c(TypeaheadInfo.INSTANCE, true).toJson(writer, customScalarAdapters, value.getTypeaheadInfo());
            writer.mo193593r0("value");
            c46496r0.toJson(writer, customScalarAdapters, value.getValue());
        }
    }

    private TypeaheadInputFieldImpl_ResponseAdapter() {
    }
}
