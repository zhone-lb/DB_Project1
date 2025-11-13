create table users (
                       AuthorId int,
                       AuthorName varchar not null,
                       Gender varchar check ( Gender = 'Male' or Gender = 'Female' ),
                       Age int,
                       constraint pk_users primary key (AuthorId)
);

create table recipes (
                         RecipeId int,
                         Name varchar not null,
                         AuthorId int,
                         CookTime interval,
                         PrepTime interval,
                         DatePublished timestamp,
                         Description varchar,
                         RecipeCategory varchar,
                         Calories varchar,
                         FatContent float,
                         SaturatedFatContent float,
                         CholesterolContent float,
                         SodiumContent float,
                         CarbohydrateContent float,
                         FiberContent float,
                         SugarContent float,
                         ProteinContent float,
                         RecipeServings varchar,
                         RecipeYield varchar,
                         RecipeInstructions varchar,
                         constraint pk_recipes primary key (RecipeId),
                         constraint fk1_recipes_users foreign key (AuthorId) references users(AuthorId)
);

create table reviews (
                         ReviewId int,
                         RecipeId int,
                         AuthorId int,
                         Rating float,
                         Review varchar,
                         DateSubmitted timestamp,
                         DateModified timestamp,
                         constraint pk_reviews primary key (ReviewId),
                         constraint fk1_reviews foreign key (RecipeId) references recipes,
                         constraint fk2_reviews foreign key (AuthorId) references users
);

create table follow (
                        FollowerId int,
                        FolloweeId int,
                        constraint pk_follow primary key (FollowerId, FolloweeId),
                        constraint fk1_follow_users foreign key (FollowerId) references users(AuthorId),
                        constraint fk2_follow_users foreign key (FolloweeId) references users(AuthorId)
);

create table keyword (
                         RecipeId int,
                         Keyword varchar,
                         constraint pk_keyword primary key (RecipeId, Keyword),
                         constraint fk_keyword_recipe foreign key (RecipeId) references recipes(RecipeId)
);

create table ingredient (
                            RecipeId int,
                            Ingredient varchar,
                            constraint pk_ingredient primary key (RecipeId, Ingredient),
                            constraint fk_ingredient_recipe foreign key (RecipeId) references recipes(RecipeId)
);

create table like_recipe (
                             AuthorId int,
                             LikeRecipeId int,
                             constraint pk_like_recipe primary key (AuthorId, LikeRecipeId),
                             constraint fk1_like_recipe foreign key (AuthorId) references users(AuthorId),
                             constraint fk2_like_recipe foreign key (LikeRecipeId) references recipes(RecipeId)
);

create table like_review (
                             AuthorId int,
                             LikeReviewId int,
                             constraint pk_like_review primary key (AuthorId, LikeReviewId),
                             constraint fk1_like_review foreign key (AuthorId) references users(AuthorId),
                             constraint fk2_like_review foreign key (LikeReviewId) references reviews(ReviewId)
);

