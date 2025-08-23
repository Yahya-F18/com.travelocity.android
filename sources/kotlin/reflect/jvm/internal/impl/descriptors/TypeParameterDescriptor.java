package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface TypeParameterDescriptor extends ClassifierDescriptor, TypeParameterMarker {
    /* renamed from: F */
    boolean mo124971F();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    TypeParameterDescriptor mo124810a();

    @NotNull
    /* renamed from: f0 */
    StorageManager mo124972f0();

    int getIndex();

    @NotNull
    List<KotlinType> getUpperBounds();

    @NotNull
    /* renamed from: k */
    Variance mo124973k();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    TypeConstructor mo124665o();

    /* renamed from: x */
    boolean mo124974x();
}
