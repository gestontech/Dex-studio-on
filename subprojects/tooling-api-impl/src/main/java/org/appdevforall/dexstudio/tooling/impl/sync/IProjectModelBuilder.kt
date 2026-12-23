package org.appdevforall.dexstudio.tooling.impl.sync

import org.appdevforall.dexstudio.project.GradleModels

/**
 * A [model builder][IModelBuilder] used specifically building project models.
 *
 * @author Akash Yadav
 */
interface IProjectModelBuilder<P> : IModelBuilder<P, GradleModels.GradleProject>
